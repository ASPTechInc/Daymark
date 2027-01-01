package com.asptechinc.daymark

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.IntentCompat
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.asptechinc.daymark.data.AppDatabase
import com.asptechinc.daymark.models.Tag
import com.asptechinc.daymark.ui.TagSelectionAdapter
import com.asptechinc.daymark.utils.ThemeManager
import com.asptechinc.daymark.utils.datePicked
import com.asptechinc.daymark.utils.formatDate
import com.asptechinc.daymark.utils.styleDialogue
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.checkbox.MaterialCheckBox
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch
import java.time.LocalDateTime

class NewActivity : AppCompatActivity() {
    lateinit var startDateButton: Button
    lateinit var startDateTime: LocalDateTime

    lateinit var endDateButton: Button
    private lateinit var clearEndDateButton: Button
    private var endDateTime: LocalDateTime? = null

    private lateinit var archivedCheckBox: MaterialCheckBox
    private lateinit var categoryDropdown: AutoCompleteTextView
    private lateinit var tagChipGroup: ChipGroup
    private lateinit var activityNameEditText: EditText
    private lateinit var notesEditText: EditText

    private var availableCategoryNames = ArrayList<String>()
    private var availableCategoryIds = ArrayList<Int>()
    private var availableTags = mutableListOf<Tag>()

    private var selectedCategoryId: Int? = null
    private var selectedTagIds = mutableListOf<Int>()

    override fun onResume() {
        super.onResume()
        // Refresh categories and tags in case they were modified in Settings
        loadInitialDataFromDb(selectedCategoryId, selectedTagIds)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        ThemeManager.applySavedTheme(this)
        super.onCreate(savedInstanceState)

        val isEditing = intent.getBooleanExtra("isEditing", false)
        Log.i("NewActivity", "Creating activity screen (isEditing: $isEditing)")

        activityInit(isEditing)

        // Activity name
        activityNameEditText = findViewById(R.id.activityName)
        activityNameEditText.setText(intent.getStringExtra("activityName") ?: "")
        activityNameEditText.addTextChangedListener(TextChangedListener())

        // Notes
        notesEditText = findViewById(R.id.notes)
        notesEditText.setText(intent.getStringExtra("notes") ?: "")
        notesEditText.addTextChangedListener(TextChangedListener())

        // Start date
        startDateTime =
            IntentCompat.getSerializableExtra(
                intent,
                "startDateTime",
                LocalDateTime::class.java,
            ) ?: LocalDateTime.now()

        val startDateDialog =
            DatePickerDialog(
                this,
                { _, year, month, day ->
                    startDateTime = datePicked(year, month + 1, day)
                    startDateButton.text = formatDate(startDateTime)
                },
                startDateTime.year,
                startDateTime.monthValue - 1,
                startDateTime.dayOfMonth,
            )

        startDateButton =
            findViewById<Button>(R.id.startDateButton).apply {
                setOnClickListener {
                    startDateDialog.show()
                }

                text = formatDate(startDateTime)
            }

        // End date (optional)
        endDateTime =
            IntentCompat.getSerializableExtra(intent, "endDateTime", LocalDateTime::class.java)

        endDateButton = findViewById(R.id.endDateButton)
        endDateButton.setOnClickListener { showEndDateDialogue() }

        clearEndDateButton = findViewById(R.id.clearEndDateButton)
        clearEndDateButton.setOnClickListener {
            endDateTime = null
            updateEndDateButtons()
        }
        updateEndDateButtons()

        archivedCheckBox = findViewById(R.id.archived_checkbox)
        archivedCheckBox.isChecked = intent.getBooleanExtra("archived", false)

        categoryDropdown = findViewById(R.id.category_dropdown)
        tagChipGroup = findViewById(R.id.tag_chip_group)

        selectedCategoryId = intent.getIntExtra("categoryId", -1).takeIf { it != -1 }
        selectedTagIds = intent.getIntegerArrayListExtra("tagIds") ?: mutableListOf()

        findViewById<View>(R.id.btn_manage_categories).setOnClickListener {
            val intent =
                Intent(this, SettingsActivity::class.java).apply {
                    putExtra("action", "manage_categories")
                }
            startActivity(intent)
        }

        findViewById<View>(R.id.btn_manage_tags).setOnClickListener {
            val intent =
                Intent(this, SettingsActivity::class.java).apply {
                    putExtra("action", "manage_tags")
                }
            startActivity(intent)
        }

        // Save button
        val saveButton = findViewById<Button>(R.id.saveButton)
        saveButton.setOnClickListener {
            // Only the days count, because a picked date has no time but a new activity starts now
            if (endDateTime?.toLocalDate()?.isBefore(startDateTime.toLocalDate()) == true) {
                Toast
                    .makeText(
                        this,
                        R.string.calculator_error_end_before_start,
                        Toast.LENGTH_SHORT,
                    ).show()
                return@setOnClickListener
            }

            val selectedCategoryIdValue =
                categoryDropdown.text?.toString()?.let { categoryName ->
                    val index = availableCategoryNames.indexOf(categoryName)
                    if (index >= 0) availableCategoryIds[index] else null
                } ?: -1

            val intent = Intent()
            intent.putExtra("isEditing", true)
            intent.putExtra("activityName", activityNameEditText.text.toString())
            intent.putExtra("notes", notesEditText.text.toString())
            intent.putExtra("startDateTime", startDateTime)
            intent.putExtra("endDateTime", endDateTime)
            intent.putExtra("archived", archivedCheckBox.isChecked)
            intent.putExtra("categoryId", selectedCategoryIdValue)
            intent.putExtra("tagIds", ArrayList(selectedTagIds))

            setResult(RESULT_OK, intent)
            finish()
        }

        // Cancel button
        val cancelButton = findViewById<Button>(R.id.cancel)
        cancelButton.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }

    private fun showEndDateDialogue() {
        val initialDate = endDateTime ?: maxOf(startDateTime, LocalDateTime.now())
        DatePickerDialog(
            this,
            { _, year, month, day ->
                endDateTime = datePicked(year, month + 1, day)
                updateEndDateButtons()
            },
            initialDate.year,
            initialDate.monthValue - 1,
            initialDate.dayOfMonth,
        ).show()
    }

    private fun updateEndDateButtons() {
        endDateButton.text = endDateTime?.let(::formatDate) ?: getString(R.string.btn_no_end_date)
        clearEndDateButton.visibility = if (endDateTime == null) View.GONE else View.VISIBLE
    }

    private fun loadInitialDataFromDb(
        selectedCategoryId: Int?,
        selectedTagIds: List<Int>,
    ) {
        lifecycleScope.launch {
            val db = AppDatabase.getDatabase(this@NewActivity)
            val categories = db.categoryDao().getAll()
            val tags = db.tagDao().getAll()

            populateSpinners(
                ArrayList(categories.map { it.name }),
                ArrayList(categories.map { it.id }),
                tags,
                selectedCategoryId,
                selectedTagIds,
            )
        }
    }

    private fun populateSpinners(
        categoryNames: ArrayList<String>,
        categoryIds: ArrayList<Int>,
        tags: List<Tag>,
        selectedCategoryId: Int?,
        selectedTagIds: List<Int>,
    ) {
        this.availableCategoryNames = categoryNames
        this.availableCategoryIds = categoryIds
        this.availableTags = tags.toMutableList()
        this.selectedTagIds = selectedTagIds.toMutableList()

        val categoryAdapter =
            ArrayAdapter(
                this,
                android.R.layout.simple_dropdown_item_1line,
                categoryNames,
            )
        categoryDropdown.setAdapter(categoryAdapter)

        val selectedIndex =
            categoryIds.indexOfFirst { it == selectedCategoryId }
        if (selectedIndex >= 0) {
            categoryDropdown.setText(categoryNames[selectedIndex], false)
        }

        tagChipGroup.removeAllViews()

        // Selected tags
        for (tag in tags) {
            if (this.selectedTagIds.contains(tag.id)) {
                val chip =
                    Chip(this).apply {
                        text = tag.name
                        isCheckable = false
                        isCloseIconVisible = true
                        setOnCloseIconClickListener {
                            this@NewActivity.selectedTagIds.remove(tag.id)
                            populateSpinners(
                                categoryNames,
                                categoryIds,
                                tags,
                                selectedCategoryId,
                                this@NewActivity.selectedTagIds,
                            )
                        }
                    }
                tagChipGroup.addView(chip)
            }
        }

        // Add tag chip
        val addChip =
            Chip(this).apply {
                text = getString(R.string.tag_selection_add_tag)
                chipIcon = ContextCompat.getDrawable(this@NewActivity, R.drawable.ic_plus)
                setOnClickListener {
                    showTagSelectionDialogue()
                }
            }
        tagChipGroup.addView(addChip)
    }

    private fun showTagSelectionDialogue() {
        val dialogueView = LayoutInflater.from(this).inflate(R.layout.dialogue_tag_selection, null)
        val searchInput = dialogueView.findViewById<EditText>(R.id.tag_search_input)
        val recyclerView = dialogueView.findViewById<RecyclerView>(R.id.tag_list_recycler_view)

        val adapter = TagSelectionAdapter(availableTags, selectedTagIds.toSet())
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        searchInput.addTextChangedListener { text ->
            adapter.filter(text.toString())
        }

        val dialogue =
            MaterialAlertDialogBuilder(this)
                .setTitle(R.string.tag_selection_title)
                .setView(dialogueView)
                .setPositiveButton(R.string.dialogue_action_apply) { _, _ ->
                    selectedTagIds = adapter.getSelectedIds().toMutableList()
                    populateSpinners(
                        availableCategoryNames,
                        availableCategoryIds,
                        availableTags,
                        selectedCategoryId,
                        selectedTagIds,
                    )
                }.setNegativeButton(R.string.btn_cancel, null)
                .create()

        dialogue.setOnShowListener {
            styleDialogue(dialogue)
        }
        dialogue.show()
    }

    inner class TextChangedListener : TextWatcher {
        override fun afterTextChanged(s: Editable?) {
            val saveButton = this@NewActivity.findViewById<Button>(R.id.saveButton)
            saveButton.isEnabled = !s.isNullOrEmpty()
        }

        override fun beforeTextChanged(
            s: CharSequence?,
            start: Int,
            count: Int,
            after: Int,
        ) = Unit

        override fun onTextChanged(
            s: CharSequence?,
            start: Int,
            before: Int,
            count: Int,
        ) = Unit
    }

    private fun activityInit(isEditing: Boolean) {
        setContentView(R.layout.activity_new)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)

        setSupportActionBar(toolbar)

        toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.settingsButton -> {
                    startActivity(Intent(this, SettingsActivity::class.java))
                    true
                }

                else -> false
            }
        }
        toolbar.inflateMenu(R.menu.activity_new_menu)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Set title displayed in toolbar
        supportActionBar?.title =
            if (isEditing) {
                getString(R.string.screen_edit_activity)
            } else {
                getString(R.string.screen_new_activity)
            }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
