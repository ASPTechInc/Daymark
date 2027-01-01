package com.asptechinc.daymark.models

import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient

/**
 * How the activity list is searched, filtered and sorted. All of it except the search text is
 * remembered between launches and included in backups.
 */
@Serializable
data class ListOptions(
    @Transient val searchText: String = "",
    val categoryId: Int? = null,
    val tagId: Int? = null,
    val month: Int? = null,
    val year: Int? = null,
    val showArchived: Boolean? = null,
    val showCompleted: Boolean? = null,
    val sortOrder: SortOrder = SortOrder.POSITION,
)
