package com.asptechinc.daymark.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.asptechinc.daymark.models.Activity
import kotlinx.coroutines.flow.Flow

@Dao
interface ActivityDao {
    @Query("SELECT * FROM activities ORDER BY position ASC")
    fun getAllActivities(): Flow<List<Activity>>

    @Query("SELECT * FROM activities ORDER BY position ASC")
    suspend fun getAll(): List<Activity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(activity: Activity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(activities: List<Activity>): List<Long>

    /**
     * Inserts [activity] directly before the activity with the ID [beforeId] and renumbers the
     * positions. It goes to the end if there is no such activity.
     */
    @Transaction
    suspend fun insertBefore(
        activity: Activity,
        beforeId: Int,
    ): Long {
        val existing = getAll()
        val index = existing.indexOfFirst { it.id == beforeId }.takeIf { it >= 0 } ?: existing.size

        updateAll(
            existing.mapIndexed { i, item -> item.copy(position = if (i < index) i else i + 1) },
        )
        return insert(activity.copy(position = index))
    }

    /**
     * Puts the activities with these IDs in this order. They share the places they already had, so
     * all other activities stay where they are.
     */
    @Transaction
    suspend fun reorder(ids: List<Int>) {
        val existing = getAll()
        val byId = existing.associateBy { it.id }
        val moved = ids.distinct().mapNotNull { byId[it] }
        val movedIds = moved.map { it.id }.toSet()
        val next = moved.iterator()

        updateAll(
            existing.mapIndexed { i, item ->
                (if (item.id in movedIds) next.next() else item).copy(position = i)
            },
        )
    }

    @Query("SELECT COALESCE(MAX(position), -1) + 1 FROM activities")
    suspend fun getNextPosition(): Int

    @Update
    suspend fun update(activity: Activity)

    @Update
    suspend fun updateAll(activities: List<Activity>)

    @Delete
    suspend fun delete(activity: Activity)

    @Query("DELETE FROM activities")
    suspend fun deleteAll()

    @Query("SELECT COUNT(*) FROM activities")
    suspend fun getCount(): Int
}
