package com.org.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.org.data.local.db_model.ImageDbModel

@Dao
interface ImageDAO {
    @Query("SELECT * FROM images WHERE url = :url")
    suspend fun getImageByUrl(url: String): ImageDbModel?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertImage(image: ImageDbModel)
}