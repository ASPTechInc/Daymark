package com.asptechinc.daymark.data

import com.asptechinc.daymark.models.Activity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime

class ActivityDaoTest {
    /** Keeps the activities in memory, to test the methods that are written in Kotlin. */
    private class FakeActivityDao : ActivityDao {
        val items = mutableListOf<Activity>()

        override fun getAllActivities(): Flow<List<Activity>> = flowOf(items)

        override suspend fun getAll() = items.sortedBy { it.position }

        override suspend fun insert(activity: Activity): Long {
            val id = if (activity.id == 0) (items.maxOfOrNull { it.id } ?: 0) + 1 else activity.id
            items.add(activity.copy(id = id))
            return id.toLong()
        }

        override suspend fun insertAll(activities: List<Activity>) = activities.map { insert(it) }

        override suspend fun update(activity: Activity) {
            items.replaceAll { if (it.id == activity.id) activity else it }
        }

        override suspend fun updateAll(activities: List<Activity>) = activities.forEach { update(it) }

        override suspend fun getNextPosition() = (items.maxOfOrNull { it.position } ?: -1) + 1

        override suspend fun delete(activity: Activity) {
            items.removeAll { it.id == activity.id }
        }

        override suspend fun deleteAll() = items.clear()

        override suspend fun getCount() = items.size
    }

    private fun activity(
        id: Int,
        position: Int,
    ) = Activity("Activity $id", "", LocalDateTime.MIN, position = position, id = id)

    @Test
    fun `insertBefore places the copy directly before the original`() =
        runTest {
            val dao = FakeActivityDao()
            // Two activities share a position, which happens after adding one to a filtered list
            dao.insertAll(listOf(activity(1, 0), activity(2, 4), activity(3, 4), activity(4, 9)))

            val newId = dao.insertBefore(activity(0, 4), beforeId = 3).toInt()

            assertEquals(listOf(1, 2, newId, 3, 4), dao.getAll().map { it.id })
            assertEquals(listOf(0, 1, 2, 3, 4), dao.getAll().map { it.position })
        }

    @Test
    fun `reorder leaves the activities that are not listed in their places`() =
        runTest {
            val dao = FakeActivityDao()
            dao.insertAll((1..5).map { activity(it, it - 1) })

            // Only 2, 4 and 5 are visible. 5 was dragged to the top and 9 no longer exists
            dao.reorder(listOf(5, 9, 2, 4))

            assertEquals(listOf(1, 5, 3, 2, 4), dao.getAll().map { it.id })
            assertEquals(listOf(0, 1, 2, 3, 4), dao.getAll().map { it.position })
        }
}
