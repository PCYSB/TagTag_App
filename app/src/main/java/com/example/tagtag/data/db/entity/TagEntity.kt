package com.example.tagtag.data.db.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

// TagEntity -> 사진에 달릴 태그, Tag 종류 저장
@Entity(
    "tag_table",
    indices = [Index(value = ["name"], unique = true)]
)
data class TagEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val name: String
)