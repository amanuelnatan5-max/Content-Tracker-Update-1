package com.projectcypher.contenttracker.data

/**
 * Core domain model for Project Cypher.
 * Account, transformation project and content are deliberately separate concepts.
 */

enum class PublishingAccount(val displayName: String, val platform: String, val language: String) {
    INTERNATIONAL_TIKTOK("International TikTok", "TikTok", "English"),
    ETHIOPIAN_TIKTOK("Ethiopian TikTok", "TikTok", "Amharic"),
    YOUTUBE("YouTube", "YouTube", "English")
}

enum class TransformationProject(val displayName: String, val durationDays: Int) {
    ENGLISH_365("PROJECT 01: ENGLISH — 365 DAYS", 365),
    PHYSICAL_365("PHYSICAL TRANSFORMATION — 365 DAYS", 365)
}

enum class ContentStatus {
    IDEA, PLANNING, RECORDING, EDITING, SCHEDULED, PUBLISHED
}

enum class ContentFormat {
    YOUTUBE_DOCUMENTARY, TIKTOK_VIDEO, SHORT, MONTHLY_RECAP, UPDATE, OTHER
}

enum class ContentRelationType {
    ADAPTED_FROM, COMPANION, TEASER, FOLLOW_UP, INDEPENDENT
}

data class ContentItem(
    val id: String,
    val title: String,
    val account: PublishingAccount,
    val projectIds: Set<TransformationProject> = emptySet(),
    val status: ContentStatus = ContentStatus.IDEA,
    val format: ContentFormat = ContentFormat.OTHER,
    val summary: String = "",
    val brief: String = "",
    val script: String = "",
    val caption: String = "",
    val hashtags: List<String> = emptyList(),
    val referenceUrls: List<String> = emptyList(),
    val productionDeadlineEpochMillis: Long? = null,
    val publishAtEpochMillis: Long? = null,
    val publishedUrl: String = "",
    val challengeDay: Int? = null,
    val episodeNumber: Int? = null,
    val createdAtEpochMillis: Long,
    val updatedAtEpochMillis: Long
)

data class ContentRelation(
    val id: String,
    val sourceContentId: String,
    val relatedContentId: String,
    val relationType: ContentRelationType
)

data class ProductionTask(
    val id: String,
    val contentId: String?,
    val title: String,
    val notes: String = "",
    val dueAtEpochMillis: Long? = null,
    val isComplete: Boolean = false
)

data class ChallengeDay(
    val id: String,
    val project: TransformationProject,
    val dayNumber: Int,
    val dateEpochMillis: Long,
    val completed: Boolean = false,
    val reflection: String = "",
    val linkedContentIds: Set<String> = emptySet()
)

data class ProjectMilestone(
    val id: String,
    val project: TransformationProject,
    val title: String,
    val targetDateEpochMillis: Long? = null,
    val notes: String = "",
    val completed: Boolean = false
)

data class PerformanceRecord(
    val id: String,
    val contentId: String,
    val recordedAtEpochMillis: Long,
    val views: Long = 0,
    val likes: Long = 0,
    val comments: Long = 0,
    val shares: Long = 0,
    val watchTimeSeconds: Long? = null
)

data class ContentReference(
    val id: String,
    val contentId: String,
    val title: String,
    val url: String,
    val note: String = ""
)

data class ContentAsset(
    val id: String,
    val contentId: String,
    val displayName: String,
    val localUri: String,
    val mimeType: String = ""
)
