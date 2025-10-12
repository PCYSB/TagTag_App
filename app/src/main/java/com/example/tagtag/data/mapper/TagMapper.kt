package com.example.tagtag.data.mapper

import com.example.tagtag.data.db.dao.TagDao
import com.example.tagtag.data.db.entity.TagEntity
import com.example.tagtag.domain.model.Tag
import com.example.tagtag.domain.model.TagWithSubPhotoCount

// toDomain -> entity
fun Tag.toEntity(): TagEntity {
    return TagEntity(
        id = this.id,
        name = this.name
    )
}

// entity -> toDomain
fun TagEntity.toDomain(): Tag {
    return Tag(
        id = this.id,
        name = this.name
    )
}

// toDomain -> entity
fun TagWithSubPhotoCount.toEntity(): TagDao.TagWithSubPhotoCount {
    return TagDao.TagWithSubPhotoCount(
        tagId = this.tagId,
        tagName = this.tagName,
        subPhotoCount = this.subPhotoCount
    )
}

// entity -> toDomain
fun TagDao.TagWithSubPhotoCount.toDomain(): TagWithSubPhotoCount {
    return TagWithSubPhotoCount(
        tagId = this.tagId,
        tagName = this.tagName,
        subPhotoCount = this.subPhotoCount
    )
}

