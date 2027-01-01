# SPDX-FileCopyrightText: 2026-2027 ASPTechnologies Incorporation
# SPDX-License-Identifier: MIT
"""Uses an application on an emulator like a person would, for screenshots_app.py.

scripts/take_screenshots.sh starts it. Android's accessibility service says what
is on the screen, so nothing in the application has to change. This file is the
same in all our projects that are not made with Flutter.
"""

import os
import re
import subprocess
import sys
import time
import xml.etree.ElementTree as ElementTree
from pathlib import Path

ADB = [os.environ['ADB'], '-s', os.environ['SERIAL']]
APP = os.environ['APP']
NEW = Path(os.environ['NEW'])


class NotFound(Exception):
    """Something that should be on the screen is not there."""


def adb(*args, **options):
    result = subprocess.run([*ADB, *args], capture_output=True, timeout=60, **options)
    return result.stdout


def shell(command):
    return adb('shell', command).decode(errors='replace').strip()


def nodes():
    """Everything on the screen: its text or label and where it is."""
    for _ in range(5):
        text = adb('exec-out', 'uiautomator dump /dev/tty').decode(errors='replace')
        end = text.rfind('</hierarchy>')
        if end > 0:
            root = ElementTree.fromstring(text[text.index('<?xml') : end + 12])
            return list(root.iter('node'))
        time.sleep(0.5)  # it gives up while something on the screen is moving
    raise NotFound('the screen could not be read')


def centre(node):
    left, top, right, bottom = map(int, re.findall(r'\d+', node.get('bounds')))
    return (left + right) // 2, (top + bottom) // 2


def find(name, index=0):
    """The place of the text or label called name, or None."""
    found = [node for node in nodes() if name in (node.get('text'), node.get('content-desc'))]
    return centre(found[index]) if len(found) > index else None


def wait_for(name):
    """Waits until the text or label called name is there, for a slow start."""
    for _ in range(10):
        if find(name):
            time.sleep(0.5)
            return
        time.sleep(1)
    raise NotFound(f'"{name}" did not appear')


def size():
    width, height = re.findall(r'\d+', shell('wm size'))[-2:]
    return int(width), int(height)


def tap_at(x, y, pause=1.0):
    shell(f'input tap {x} {y}')
    time.sleep(pause)


def scroll(part=0.4):
    """Scrolls down by this part of the screen, slowly enough not to coast."""
    width, height = size()
    start, end = int(height * 0.75), int(height * (0.75 - part))
    shell(f'input swipe {width // 2} {start} {width // 2} {end} 900')
    time.sleep(0.8)


def tap(name, index=0, pause=1.0):
    """Taps a text or label, scrolling down to it if needed."""
    for _ in range(12):
        place = find(name, index)
        if place:
            tap_at(*place, pause)
            return
        scroll()
    raise NotFound(f'"{name}" is not on the screen')


def scroll_to(name, top=0.16):
    """Scrolls until the text called name is near the top of the screen."""
    width, height = size()
    for _ in range(14):
        place = find(name)
        if place is None:
            scroll()
            continue
        distance = place[1] - int(height * top)
        if distance < height * 0.03:
            return
        # A long list takes several swipes, and the end of it stops them
        step = min(distance, int(height * 0.5))
        start = int(height * 0.8)
        shell(f'input swipe {width // 2} {start} {width // 2} {start - step} 1200')
        time.sleep(0.8)
        if find(name) == place:
            return
    raise NotFound(f'"{name}" is not on the screen')


def type_text(text):
    shell("input text '" + text.replace(' ', '%s') + "'")
    time.sleep(0.5)


def back(pause=0.8):
    shell('input keyevent BACK')
    time.sleep(pause)


def hide_keyboard():
    if 'mInputShown=true' in shell('dumpsys input_method | grep mInputShown'):
        back()


def dark_mode(is_on):
    shell(f'cmd uimode night {"yes" if is_on else "no"}')
    time.sleep(1)


def start(activity='.MainActivity', pause=2.5):
    """Opens the application from the beginning."""
    shell(f'am force-stop {APP}')
    shell(f'am start -n {APP}/{activity}')
    time.sleep(pause)


def take_picture(name):
    """Saves the screen under a name such as light-theme/home."""
    target = NEW / f'{name}.png'
    target.parent.mkdir(parents=True, exist_ok=True)
    # Android's notices can come back at any time
    shell('am broadcast -a com.android.systemui.demo -e command notifications -e visible false')
    target.write_bytes(adb('exec-out', 'screencap', '-p'))
    print(name, flush=True)


def run(take_pictures):
    """Runs take_pictures and says what went wrong, if anything did."""
    try:
        take_pictures()
    except (NotFound, subprocess.SubprocessError, ElementTree.ParseError) as error:
        sys.exit(f'Stopped: {error}')
