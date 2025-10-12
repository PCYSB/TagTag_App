package com.example.tagtag.data.repository

import com.example.tagtag.data.db.dao.MainPhotoDao
import com.example.tagtag.data.db.dao.SubPhotoDao
import com.example.tagtag.data.db.dao.SubPhotoTagDao
import com.example.tagtag.data.mapper.toDomain
import com.example.tagtag.data.mapper.toEntity
import com.example.tagtag.domain.model.MainPhoto
import com.example.tagtag.domain.model.SubPhoto
import com.example.tagtag.domain.model.SubPhotoTag
import com.example.tagtag.domain.model.TagInfo
import com.example.tagtag.domain.repository.PhotoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PhotoRepositoryImpl(
    private val mainPhotoDao: MainPhotoDao,
    private val subPhotoDao: SubPhotoDao,
    private val subPhotoTagDao: SubPhotoTagDao
) : PhotoRepository {

    // MainPhotoDao 구현
    // MainPhoto 추가
    override suspend fun insertMainPhoto(mainPhoto: MainPhoto) {
        mainPhotoDao.insertMainPhoto(mainPhoto.toEntity()) // MainPhotoEntity 받을 때는  id 안 받게
    }

    override suspend fun deleteMainPhoto(mainPhotoId: Int) {
        mainPhotoDao.deleteMainPhoto(mainPhotoId)
    }

    override suspend fun updateMainPhotoTitle(mainPhotoId: Int, newTitle: String) {
        mainPhotoDao.updateMainPhotoTitle(mainPhotoId, newTitle)
    }

    override suspend fun updateMainPhotoUrl(mainPhotoId: Int, newUrl: String) {
        mainPhotoDao.updateMainPhotoUrl(mainPhotoId, newUrl)
    }

    override suspend fun getAllMainPhotos(pageSize: Int, offset: Int): Flow<List<MainPhoto>> {
        return mainPhotoDao.getAllMainPhotos(pageSize, offset).map { mainPhotoEntities ->
            mainPhotoEntities.map { it.toDomain() }
        }
    }

    // SubPhotoDao 구현
    override suspend fun insertSubPhoto(subPhoto: SubPhoto) {
        subPhotoDao.insertSubPhoto(subPhoto.toEntity())
    }

    override suspend fun deleteSubPhoto(subPhotoId: Int) {
        subPhotoDao.deleteSubPhoto(subPhotoId)
    }

    override suspend fun updateSubPhotoUrl(subPhotoId: Int, newUrl: String) {
        subPhotoDao.updateSubPhotoUrl(subPhotoId, newUrl)
    }

    override suspend fun updateMainPhotoId(subPhotoId: Int, newMainPhotoId: Int) {
        subPhotoDao.updateMainPhotoId(subPhotoId, newMainPhotoId)
    }

    override suspend fun getAllSubPhotos(pageSize: Int, offset: Int): Flow<List<SubPhoto>> {
        return subPhotoDao.getAllSubPhotos(pageSize, offset).map { subPhotoEntities ->
            subPhotoEntities.map { it.toDomain() }
        }
    }

    override suspend fun getSubPhotosByMainPhotoId(
        mainPhotoId: Int,
        pageSize: Int,
        offset: Int
    ): Flow<List<SubPhoto>> {
        return subPhotoDao.getSubPhotosByMainPhotoId(mainPhotoId, pageSize, offset)
            .map { subPhotoEntities ->
                subPhotoEntities.map { it.toDomain() }
            }
    }

    // SubPhotoTagDao 구현
    override suspend fun insertSubPhotoTag(subPhotoTag: SubPhotoTag) {
        subPhotoTagDao.insertSubPhotoTag(subPhotoTag.toEntity())
    }

    override suspend fun deleteSubPhotoTag(subPhotoId: Int, tagId: Int) {
        subPhotoTagDao.deleteSubPhotoTag(subPhotoId, tagId)
    }

    override suspend fun getTagsForSubPhoto(subPhotoId: Int): Flow<List<TagInfo>> {
        return subPhotoTagDao.getTagsForSubPhoto(subPhotoId).map { tagEntities ->
            tagEntities.map { it.toDomain() }
        }
    }
}