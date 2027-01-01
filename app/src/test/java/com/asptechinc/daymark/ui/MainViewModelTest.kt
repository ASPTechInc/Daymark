package com.asptechinc.daymark.ui

import android.app.Application
import com.asptechinc.daymark.models.ListOptions
import com.asptechinc.daymark.models.SortOrder
import com.asptechinc.daymark.repository.ActivityRepository
import com.asptechinc.daymark.repository.ListOptionsRepository
import com.asptechinc.daymark.repository.MetadataRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.ArgumentMatchers.anyInt
import org.mockito.Mock
import org.mockito.Mockito.never
import org.mockito.Mockito.verify
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.any

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModelTest {
    private val testDispatcher = StandardTestDispatcher()

    @Mock
    private lateinit var application: Application

    @Mock
    private lateinit var activityRepository: ActivityRepository

    @Mock
    private lateinit var metadataRepository: MetadataRepository

    @Mock
    private lateinit var listOptionsRepository: ListOptionsRepository

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)

        // Mock strings for initialActivities
        `when`(application.getString(anyInt())).thenReturn("mock_string")

        `when`(listOptionsRepository.load()).thenReturn(ListOptions())

        // Mock flows to avoid null pointer exceptions when ViewModel initialises StateFlows
        `when`(activityRepository.allActivities).thenReturn(flowOf(emptyList()))
        `when`(metadataRepository.allCategories).thenReturn(flowOf(emptyList()))
        `when`(metadataRepository.allTags).thenReturn(flowOf(emptyList()))
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `init populates initial data when database is empty`() =
        runTest {
            // Given the database is empty
            `when`(activityRepository.isEmpty()).thenReturn(true)

            // When ViewModel is initialised
            MainViewModel(application, activityRepository, metadataRepository, listOptionsRepository)

            // Then initial data should be added
            advanceUntilIdle()
            verify(activityRepository).addAll(any())
            verify(metadataRepository).addAllCategories(any())
            verify(metadataRepository).addAllTags(any())
        }

    @Test
    fun `init does not populate data when database is not empty`() =
        runTest {
            // Given the database is not empty
            `when`(activityRepository.isEmpty()).thenReturn(false)

            // When ViewModel is initialised
            MainViewModel(application, activityRepository, metadataRepository, listOptionsRepository)

            // Then no data should be added
            advanceUntilIdle()
            // verify no addAll calls
            verify(activityRepository, never()).addAll(any())
        }

    @Test
    fun `saved filter and sort order are applied on launch`() =
        runTest {
            `when`(activityRepository.isEmpty()).thenReturn(false)
            `when`(listOptionsRepository.load()).thenReturn(ListOptions(categoryId = 2, sortOrder = SortOrder.NAME_ASC))

            val viewModel =
                MainViewModel(application, activityRepository, metadataRepository, listOptionsRepository)

            assertEquals(2, viewModel.listOptions.value.categoryId)
            assertEquals(SortOrder.NAME_ASC, viewModel.listOptions.value.sortOrder)
        }

    @Test
    fun `changing and clearing the filter saves it`() =
        runTest {
            `when`(activityRepository.isEmpty()).thenReturn(false)
            val viewModel =
                MainViewModel(application, activityRepository, metadataRepository, listOptionsRepository)

            viewModel.updateFilters(1, null, 5, null, false, null)
            verify(listOptionsRepository).save(ListOptions(categoryId = 1, month = 5, showArchived = false))

            viewModel.clearFilters()
            verify(listOptionsRepository).save(ListOptions())
        }

    @Test
    fun `changing the sort order saves it and keeps the filter`() =
        runTest {
            `when`(activityRepository.isEmpty()).thenReturn(false)
            `when`(listOptionsRepository.load()).thenReturn(ListOptions(year = 2026))
            val viewModel =
                MainViewModel(application, activityRepository, metadataRepository, listOptionsRepository)

            viewModel.setSortOrder(SortOrder.END_DATE_DESC)

            verify(listOptionsRepository).save(ListOptions(year = 2026, sortOrder = SortOrder.END_DATE_DESC))
        }
}
