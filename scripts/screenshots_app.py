"""Opens every screen of Daymark in turn, for scripts/take_screenshots.sh.

It shows the example activities that Daymark adds the first time it opens.
"""

from screen_driver import (
    APP,
    back,
    dark_mode,
    hide_keyboard,
    run,
    scroll,
    scroll_to,
    shell,
    start,
    take_picture,
    tap,
    type_text,
    wait_for,
)

ADD = 'Floating button used to add details for a new activity.'
# The settings that open a dialogue, in the order of the screen
SETTINGS = {
    'set-theme-dialogue': 'Theme',
    'app-layout-dialogue': 'Layout mode',
    'time-unit-dialogue': 'Time unit',
    'days-calculator-dialogue': 'Days between two dates',
    'date-calculator-dialogue': 'Add to or subtract from a date',
    'clear-all-activities-dialogue': 'Clear all',
    'manage-categories-dialogue': 'Manage categories',
    'manage-tags-dialogue': 'Manage tags',
    'storage-dialogue': 'Storage',
    'reset-app-dialogue': 'Reset',
    'set-pin-dialogue': 'Set application PIN',
    'open-source-licence-dialogue': 'Open source licences',
    'app-updater-dialogue': 'Updater',
    'app-version-dialogue': 'Application version',
    'changelog-dialogue': 'Changelog',
}
# The README uses another name for these in one of the themes
NAMES = {
    ('time-unit-dialogue', 'dark'): 'time-unit-notification-dialogue',
    ('set-pin-dialogue', 'light'): 'set-app-pin-dialogue',
}
SECTIONS = ['General', 'Data management', 'Backup', 'About', 'Support']


def take_pictures():
    # Shown until it is read: what Google's plans mean for free software
    start(pause=4)
    tap('OK')
    wait_for('Purchased a fridge')

    for theme in ('light', 'dark'):
        dark_mode(theme == 'dark')

        def picture(name):
            take_picture(f'{theme}-theme/{NAMES.get((name, theme), name)}-{theme}')

        start()
        wait_for('Purchased a fridge')
        picture('landing-screen')
        tap('More details')
        picture('activity-dialogue-menu-actions')
        tap('Edit')
        hide_keyboard()
        picture('edit-activity-screen1')
        scroll(0.6)
        picture('edit-activity-screen2')

        start()
        tap(ADD)
        hide_keyboard()
        picture('new-activity-screen1')
        scroll(0.6)
        picture('new-activity-screen2')

        for name, button in (('search', 'Search'), ('filter', 'Filter'), ('sort-by', 'Sort')):
            start()
            tap(button)
            hide_keyboard()
            picture(f'{name}-dialogue')

        start()
        tap('Settings')
        for number, section in enumerate(SECTIONS, 1):
            scroll_to(section)
            picture(f'settings-screen{number}')

        # In the order of the screen, so it only ever has to scroll down
        start()
        tap('Settings')
        for name, setting in SETTINGS.items():
            tap(setting)
            hide_keyboard()
            picture(name)
            back()

        # The lock screen, and taking the PIN away again
        start()
        tap('Settings')
        tap('Set application PIN')
        tap('Enter a PIN (4–16 digits)')
        type_text('1234')
        tap('Confirm PIN')
        type_text('1234')
        # The message that confirms it stays for a moment
        tap('Okay', pause=4)
        start()
        wait_for('Enter PIN')
        picture('lock-screen')
        for digit in '1234':
            tap(digit, pause=0.3)
        tap('✓')
        tap('Settings')
        tap('Change application PIN')

        shell(
            f'am broadcast -n {APP}/.receivers.ActivityEndReceiver '
            "--ei ACTIVITY_ID 1 --es ACTIVITY_NAME 'Wardrobe delivery arrived'"
        )
        shell('input keyevent HOME')
        shell('cmd statusbar expand-notifications')
        wait_for('Activity Ended')
        picture('device-notification')
        shell('cmd statusbar collapse')


if __name__ == '__main__':
    run(take_pictures)
