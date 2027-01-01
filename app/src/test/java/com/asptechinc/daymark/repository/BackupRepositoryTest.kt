package com.asptechinc.daymark.repository

import com.asptechinc.daymark.data.ActivityDao
import com.asptechinc.daymark.data.CategoryDao
import com.asptechinc.daymark.data.TagDao
import com.asptechinc.daymark.models.Category
import com.asptechinc.daymark.models.ListOptions
import com.asptechinc.daymark.models.SortOrder
import com.asptechinc.daymark.models.Tag
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify

class BackupRepositoryTest {
    private val options =
        ListOptions(categoryId = 1, tagId = 2, showCompleted = false, sortOrder = SortOrder.NAME_DESC)
    private val listOptionsRepository = mock<ListOptionsRepository> { on { load() } doReturn options }
    private val repository =
        BackupRepository(
            mock<ActivityDao> { on { getAll() } doReturn emptyList() },
            mock<CategoryDao> { on { getAll() } doReturn emptyList() },
            mock<TagDao> { on { getAll() } doReturn emptyList() },
            listOptionsRepository,
        )

    @Test
    fun `exported backup contains the filter and sort order`() =
        runTest {
            val state = repository.parseStateFromJson(repository.exportStateToJson())

            assertEquals(options, state?.listOptions)
        }

    @Test
    fun `backup without list options can still be read`() {
        val state = repository.parseStateFromJson("""{"formatVersion":1,"activities":[]}""")

        assertEquals(ListOptions(), state?.listOptions)
    }

    @Test
    fun `unknown sort order becomes the manual one`() {
        val state = repository.parseStateFromJson("""{"listOptions":{"year":2026,"sortOrder":"NEW"}}""")

        assertEquals(ListOptions(year = 2026), state?.listOptions)
    }

    @Test
    fun `restoring saves the filter without categories and tags that do not exist`() =
        runTest {
            val state =
                BackupState(
                    activities = mutableListOf(),
                    categories = mutableListOf(Category(1, "Health")),
                    tags = mutableListOf(Tag(3, "urgent")),
                    listOptions = options,
                )

            repository.saveBackupState(state)

            verify(listOptionsRepository).save(options.copy(tagId = null))
        }
}
