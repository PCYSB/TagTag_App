package com.example.tagtag.data.db.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

// subPhotoEntity -> 서브 사진 엔티티
@Entity(
    "sub_photo_table",
    foreignKeys = [ForeignKey(
        entity = MainPhotoEntity::class,
        parentColumns = ["id"],
        childColumns = ["mainPhotoId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class SubPhotoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val mainPhotoId: Int,
    val subPhotoUrl: String
)