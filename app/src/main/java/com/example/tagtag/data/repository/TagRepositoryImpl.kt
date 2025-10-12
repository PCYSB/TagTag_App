package com.example.tagtag.data.repository

import com.example.tagtag.data.db.dao.TagDao
import com.example.tagtag.data.mapper.toDomain
import com.example.tagtag.data.mapper.toEntity
import com.example.tagtag.domain.model.Tag
import com.example.tagtag.domain.model.TagWithSubPhotoCount
import com.example.tagtag.domain.repository.TagRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Tag 레포 구현체
class TagRepositoryImpl(private val tagDao: TagDao) : TagRepository {
    override suspend fun insertTag(tag: Tag) {
        tagDao.insertTag(tag.toEntity())
    }

    override suspend fun getTagIdByName(tagName: String): Int? {
        return tagDao.getTagIdByName(tagName)
    }

    override suspend fun getAllTags(): Flow<List<Tag>> {
        return tagDao.getAllTags().map { tagEntity -> tagEntity.map { it.toDomain() } }
    }

    override suspend fun getTagsWithSubPhotoCount(): Flow<List<TagWithSubPhotoCount>> {
        return tagDao.getTagsWithSubPhotoCount().map { tagWithSubPhotoCount ->
            tagWithSubPhotoCount.map { it.toDomain() }
        }
    }

    override suspend fun deleteTag(tagId: Int) {
        tagDao.deleteTag(tagId)
    }
}