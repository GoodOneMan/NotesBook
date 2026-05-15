package com.notebook.data.dao

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [RecordEntity::class], version = 1)
abstract class RecordDb : RoomDatabase(){
    abstract fun recordDao() : RecordDao
}