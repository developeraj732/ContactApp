package com.example.contactapp.data.dataSource

import androidx.room.Database
import androidx.room.DatabaseConfiguration
import androidx.room.InvalidationTracker
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteOpenHelper
import com.example.contactapp.data.dao.ContactDao
import com.example.contactapp.data.tables.Contact

@Database(entities = arrayOf(Contact::class), version = 1)
abstract class ContactDatabase : RoomDatabase(){

    abstract fun dao() : ContactDao

}