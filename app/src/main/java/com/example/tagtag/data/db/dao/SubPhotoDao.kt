package com.example.tagtag.data.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.tagtag.data.db.entity.SubPhotoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SubPhotoDao {
    // 사진 추가, 사진, 수정, 서브 포토 사진 불러 오기, 사진 삭제, 메인 포토 아이디 변경

    // 사진 추가
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubPhoto(subPhoto: SubPhotoEntity)

    // 사진 삭제
    @Query("DELETE FROM sub_photo_table WHERE id = :subPhotoId")
    suspend fun deleteSubPhoto(subPhotoId: Int)

    // 서브 포토의 URL 변경
    @Query("UPDATE sub_photo_table SET subPhotoUrl = :newUrl WHERE id = :subPhotoId")
    suspend fun updateSubPhotoUrl(subPhotoId: Int, newUrl: String)

    // 메인 포토 ID 변경
    @Query("UPDATE sub_photo_table SET mainPhotoId = :newMainPhotoId WHERE id = :subPhotoId")
    suspend fun updateMainPhotoId(subPhotoId: Int, newMainPhotoId: Int)

    // 사진 조회
    @Query("SELECT * FROM sub_photo_table ORDER BY id DESC LIMIT :pageSize OFFSET :offset")
    suspend fun getAllSubPhotos(pageSize: Int, offset: Int): Flow<List<SubPhotoEntity>>

    // 특정 메인 포토 ID에 연결된 서브 포토 불러 오기
    @Query("SELECT * FROM sub_photo_table WHERE mainPhotoId = :mainPhotoId ORDER BY id DESC LIMIT :pageSize OFFSET :offset")
    suspend fun getSubPhotosByMainPhotoId(
        mainPhotoId: Int,
        pageSize: Int,
        offset: Int
    ): Flow<List<SubPhotoEntity>>
}