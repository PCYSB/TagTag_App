package com.example.tagtag.data.db.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.tagtag.data.db.dao.MainPhotoDao
import com.example.tagtag.data.db.dao.SubPhotoDao
import com.example.tagtag.data.db.dao.SubPhotoTagDao
import com.example.tagtag.data.db.dao.TagDao
import com.example.tagtag.data.db.entity.MainPhotoEntity
import com.example.tagtag.data.db.entity.SubPhotoEntity
import com.example.tagtag.data.db.entity.SubPhotoTagEntity
import com.example.tagtag.data.db.entity.TagEntity

@Database(
    entities = [MainPhotoEntity::class, SubPhotoEntity::class, TagEntity::class, SubPhotoTagEntity::class],
    version = 1,
    exportSchema = false
)
abstract class PhotoManagerDatabase : RoomDatabase() {
    abstract fun mainPhotoDao(): MainPhotoDao
    abstract fun subPhotoDao(): SubPhotoDao
    abstract fun subPhotoTagDao(): SubPhotoTagDao
    abstract fun tagDao(): TagDao

    /*    abstract fun anotherDao(): AnotherDao
        abstract fun yetAnotherDao(): YetAnotherDao*/

    companion object {
        @Volatile
        private var INSTANCE: PhotoManagerDatabase? = null

        fun getDatabase(context: Context): PhotoManagerDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PhotoManagerDatabase::class.java,
                    "photo_manager_database"
                ).fallbackToDestructiveMigration().build() // build 앞 부분 컴파일 후 삭제
                INSTANCE = instance
                instance
            }
        }
    }
}