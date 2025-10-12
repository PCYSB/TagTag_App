package com.example.tagtag.data.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.tagtag.data.db.entity.TagEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TagDao {
    // 태그 추가 - 같은 값일 시 무시
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTag(tag: TagEntity)

    // 태그 이름 반환
    @Query("SELECT id FROM tag_table WHERE name = :tagName LIMIT 1")
    suspend fun getTagIdByName(tagName: String): Int?

    // 모든 태그 반환
    @Query("SELECT * FROM tag_table ORDER BY name ASC")
    suspend fun getAllTags(): Flow<List<TagEntity>>

    // 모든 태그, 해당 태그가 달린 서브 포토 개수 반환
    @Query(
        """
        SELECT T.id AS tagId, T.name AS tagName, COUNT(S.subPhotoId) AS subPhotoCount
        FROM tag_table AS T
        LEFT JOIN sub_photo_tag_table AS S ON T.id = S.tagId
        GROUP BY T.id
        ORDER BY T.name ASC
    """
    )
    suspend fun getTagsWithSubPhotoCount(): Flow<List<TagWithSubPhotoCount>>

    //  태그 삭제
    @Query("DELETE FROM tag_table WHERE id = :tagId")
    suspend fun deleteTag(tagId: Int)

    data class TagWithSubPhotoCount(
        val tagId: Int,
        val tagName: String,
        val subPhotoCount: Int
    )
}

