package com.rizal.postpert4


import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface WargaDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(warga: Warga)

    @Update
    fun update(warga: Warga)

    @Delete
    fun delete(warga: Warga)

    @Query("SELECT * FROM warga ORDER BY id ASC")
    fun getAllWarga(): LiveData<List<Warga>>
}
