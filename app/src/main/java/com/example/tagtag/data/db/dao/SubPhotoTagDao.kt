package com.example.tagtag.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.tagtag.data.db.entity.SubPhotoTagEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SubPhotoTagDao {
    // 서브 포토 태그 추가
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertSubPhotoTag(subPhotoTagEntity: SubPhotoTagEntity)

    // 서브 포토 테이블 삭제
    @Query("DELETE FROM sub_photo_tag_table WHERE subPhotoId = :subPhotoId AND tagId = :tagId")
    suspend fun deleteSubPhotoTag(subPhotoId: Int, tagId: Int)

    // 서브 포토 태그 id, 태그 이름 반환
    @Query(
        """
        SELECT T.id AS tagId, T.name AS tagName
        FROM sub_photo_tag_table AS S
        JOIN tag_table AS T ON S.tagId = T.id
        WHERE S.subPhotoId = :subPhotoId
    """
    )
    suspend fun getTagsForSubPhoto(subPhotoId: Int): Flow<List<TagInfo>>
    data class TagInfo(
        val tagId: Int,
        val tagName: String
    )
}
