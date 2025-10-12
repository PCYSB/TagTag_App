package com.example.tagtag.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

// MainPhotoEntity -> 메인 사진 엔티티
@Entity("main_photo_table")
data class MainPhotoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val title: String,
    val mainPhotoUrl: String,
)

