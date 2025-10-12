package com.example.tagtag.data.db.dao

import androidx.room.Insert
import androidx.room.Query
import com.example.tagtag.data.db.entity.MainPhotoEntity
import kotlinx.coroutines.flow.Flow

interface MainPhotoDao {
    // 사진 추가
    @Insert
    suspend fun insertMainPhoto(mainPhoto: MainPhotoEntity)

    // 사진 조회
    @Query("SELECT * FROM main_photo_table ORDER BY id DESC LIMIT :pageSize OFFSET :offset")
    suspend fun getAllMainPhotos(pageSize: Int, offset: Int): Flow<List<MainPhotoEntity>>

    // 메인 사진 삭제
    @Query("DELETE FROM main_photo_table WHERE id = :mainPhotoId")
    suspend fun deleteMainPhoto(mainPhotoId: Int)

    // 메인 사진 제목 변경
    @Query("UPDATE main_photo_table SET title = :newTitle WHERE id = :mainPhotoId")
    suspend fun updateMainPhotoTitle(mainPhotoId: Int, newTitle: String)

    // 메인 사진 URL 변경
    @Query("UPDATE main_photo_table SET mainPhotoUrl = :newUrl WHERE id = :mainPhotoId")
    suspend fun updateMainPhotoUrl(mainPhotoId: Int, newUrl: String)
}