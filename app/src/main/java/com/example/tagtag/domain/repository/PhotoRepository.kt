package com.example.tagtag.domain.repository

import com.example.tagtag.domain.model.MainPhoto
import com.example.tagtag.domain.model.SubPhoto
import com.example.tagtag.domain.model.SubPhotoTag
import com.example.tagtag.domain.model.TagInfo
import kotlinx.coroutines.flow.Flow

interface PhotoRepository {
    /*   MainPhoto  */
    // 메인 사진 추가
    suspend fun insertMainPhoto(mainPhoto: MainPhoto)

    // 메인 사진 삭제
    suspend fun deleteMainPhoto(mainPhotoId: Int)

    // 메인 사진 제목 변경
    suspend fun updateMainPhotoTitle(mainPhotoId: Int, newTitle: String)

    // 메인 사진 URL 변경
    suspend fun updateMainPhotoUrl(mainPhotoId: Int, newUrl: String)

    // 메인 사진 조회
    suspend fun getAllMainPhotos(pageSize: Int, offset: Int): Flow<List<MainPhoto>>

    /*  -----------     SubPhoto        -------*/
    // 서브 사진 추가
    suspend fun insertSubPhoto(subPhoto: SubPhoto)

    // 서브 사진 삭제
    suspend fun deleteSubPhoto(subPhotoId: Int)

    // 서브 사진 URL 변경
    suspend fun updateSubPhotoUrl(subPhotoId: Int, newUrl: String)

    // 메인 사진 ID 변경
    suspend fun updateMainPhotoId(subPhotoId: Int, newMainPhotoId: Int)

    // 서브 사진 조회
    suspend fun getAllSubPhotos(pageSize: Int, offset: Int): Flow<List<SubPhoto>>

    // 특정 메인 사진 ID에 연결된 서브 사진 불러 오기
    suspend fun getSubPhotosByMainPhotoId(mainPhotoId: Int, pageSize: Int, offset: Int): Flow<List<SubPhoto>>

    /*                 서브 포토 태그 관리               */
    // 서브 포토 태그 추가
    suspend fun insertSubPhotoTag(subPhotoTag: SubPhotoTag)

    // 서브 포토 태그 삭제
    suspend fun deleteSubPhotoTag(subPhotoId: Int, tagId: Int)

    // 서브 포토 태그 id, 태그 이름 반환
    suspend fun getTagsForSubPhoto(subPhotoId: Int): Flow<List<TagInfo>>
}