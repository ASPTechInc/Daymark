package com.asptechinc.daymark.repository

import android.util.Log
import com.asptechinc.daymark.data.ActivityDao
import com.asptechinc.daymark.models.Activity
import kotlinx.coroutines.flow.Flow

class ActivityRepository(
    private val activityDao: ActivityDao,
) {
    val allActivities: Flow<List<Activity>> = activityDao.getAllActivities()

    /** Adds [activity] to the end of the list. */
    suspend fun add(activity: Activity): Int {
        Log.i("ActivityRepository", "Adding new activity")
        return activityDao.insert(activity.copy(position = activityDao.getNextPosition())).toInt()
    }

    /** Adds a copy of [activity] directly before it. */
    suspend fun duplicate(activity: Activity): Int {
        Log.i("ActivityRepository", "Duplicating activity (ID: ${activity.id})")
        return activityDao.insertBefore(activity.copy(id = 0), activity.id).toInt()
    }

    suspend fun addAll(activities: List<Activity>): List<Int> {
        Log.i("ActivityRepository", "Adding ${activities.size} activities")
        return activityDao.insertAll(activities).map { it.toInt() }
    }

    /** Saves the order of [activities], which can be a part of the list. */
    suspend fun reorder(activities: List<Activity>) {
        Log.i("ActivityRepository", "Reordering ${activities.size} activities")
        activityDao.reorder(activities.map { it.id })
    }

    suspend fun update(activity: Activity) {
        Log.i("ActivityRepository", "Updating activity (ID: ${activity.id})")
        activityDao.update(activity)
    }

    suspend fun remove(activity: Activity) {
        Log.i("ActivityRepository", "Removing activity (ID: ${activity.id})")
        activityDao.delete(activity)
    }

    suspend fun archive(activity: Activity) {
        Log.i("ActivityRepository", "Archiving activity (ID: ${activity.id})")
        val updated = activity.copy(archived = true)
        activityDao.update(updated)
    }

    suspend fun clear() {
        Log.i("ActivityRepository", "Clearing all activities")
        activityDao.deleteAll()
    }

    suspend fun isEmpty(): Boolean = activityDao.getCount() == 0
}
