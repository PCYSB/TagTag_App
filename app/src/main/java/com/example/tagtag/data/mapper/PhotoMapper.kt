package com.example.tagtag.data.mapper

import com.example.tagtag.data.db.dao.SubPhotoTagDao
import com.example.tagtag.data.db.entity.MainPhotoEntity
import com.example.tagtag.data.db.entity.SubPhotoEntity
import com.example.tagtag.data.db.entity.SubPhotoTagEntity
import com.example.tagtag.domain.model.MainPhoto
import com.example.tagtag.domain.model.SubPhoto
import com.example.tagtag.domain.model.SubPhotoTag
import com.example.tagtag.domain.model.TagInfo

fun MainPhoto.toEntity(): MainPhotoEntity {
    return MainPhotoEntity(
        id = this.id,
        title = this.title,
        mainPhotoUrl = this.mainPhotoUrl
    )
}

fun MainPhotoEntity.toDomain(): MainPhoto {
    return MainPhoto(
        id = this.id,
        title = this.title,
        mainPhotoUrl = this.mainPhotoUrl
    )
}

fun SubPhoto.toEntity(): SubPhotoEntity {
    return SubPhotoEntity(
        id = this.id,
        mainPhotoId = this.mainPhotoId,
        subPhotoUrl = this.subPhotoUrl
    )
}

fun SubPhotoEntity.toDomain(): SubPhoto {
    return SubPhoto(
        id = this.id,
        mainPhotoId = this.mainPhotoId,
        subPhotoUrl = this.subPhotoUrl
    )
}

fun SubPhotoTag.toEntity(): SubPhotoTagEntity {
    return SubPhotoTagEntity(
        subPhotoId = this.subPhotoId,
        tagId = this.tagId
    )
}

fun SubPhotoTagEntity.toDomain(): SubPhotoTag {
    return SubPhotoTag(
        subPhotoId = this.subPhotoId,
        tagId = this.tagId
    )
}

fun TagInfo.toEntity(): SubPhotoTagDao.TagInfo {
    return SubPhotoTagDao.TagInfo(
        tagId = this.tagId,
        tagName = this.tagName
    )
}

fun SubPhotoTagDao.TagInfo.toDomain(): TagInfo {
    return TagInfo(
        tagId = this.tagId,
        tagName = this.tagName
    )
}

