package com.example.tagtag.domain.repository

import com.example.tagtag.domain.model.SubPhotoTag
import com.example.tagtag.domain.model.Tag
import com.example.tagtag.domain.model.TagInfo
import com.example.tagtag.domain.model.TagWithSubPhotoCount
import kotlinx.coroutines.flow.Flow


interface TagRepository {
    /*   ==========               태그 추가              ======*/
    // 태그 추가
    suspend fun insertTag(tag: Tag)

    // 태그 찾기(태그 이름을 통해 id 반환)
    suspend fun getTagIdByName(tagName: String): Int?

    // 모든 태그 불러 오기
    suspend fun getAllTags(): Flow<List<Tag>>

    // 모든 태그, 태그에 종속된 서브 포토 개수 반환
    suspend fun getTagsWithSubPhotoCount(): Flow<List<TagWithSubPhotoCount>>

    // 태그 삭제
    suspend fun deleteTag(tagId: Int)
}