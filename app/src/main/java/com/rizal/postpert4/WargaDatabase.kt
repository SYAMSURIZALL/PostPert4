package com.rizal.postpert4


import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Warga::class], version = 1, exportSchema = false)
abstract class WargaDatabase : RoomDatabase() {
    abstract fun wargaDao(): WargaDao

    companion object {
        @Volatile
        private var INSTANCE: WargaDatabase? = null

        fun getDatabase(context: Context): WargaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    WargaDatabase::class.java,
                    "db_warga"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
