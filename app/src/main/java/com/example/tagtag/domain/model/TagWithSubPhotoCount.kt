package com.example.tagtag.domain.model

/*          각 태그별 포함된 서브 포토 개수 반환      */
data class TagWithSubPhotoCount(
    val tagId: Int,
    val tagName: String,
    val subPhotoCount: Int
)