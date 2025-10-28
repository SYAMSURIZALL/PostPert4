package com.rizal.postpert4

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "warga")
data class Warga(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "nama")
    val nama: String,

    @ColumnInfo(name = "nik")
    val nik: String,

    @ColumnInfo(name = "alamat")
    val alamat: String,

    @ColumnInfo(name = "kabupaten")
    val kabupaten: String
)
