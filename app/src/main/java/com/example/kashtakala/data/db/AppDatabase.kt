package com.example.kashtakala.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.kashtakala.data.dao.QuotationDao
import com.example.kashtakala.data.entities.Quotation

@Database(entities = [Quotation::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun quotationDao(): QuotationDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kashtakala_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}