package com.example.tagtag.data.db.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

// SubPhotoTagEntity -> subPhoto의 id와 tag id를 저장 하는 엔티티
@Entity(
    tableName = "sub_photo_tag_table",
    primaryKeys = ["subPhotoId", "tagId"],
    foreignKeys = [
        ForeignKey(
            entity = SubPhotoEntity::class,
            parentColumns = ["id"],
            childColumns = ["subPhotoId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = TagEntity::class,
            parentColumns = ["id"],
            childColumns = ["tagId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["subPhotoId"]),
        Index(value = ["tagId"])
    ]
)
data class SubPhotoTagEntity(
    val subPhotoId: Int,
    val tagId: Int
)