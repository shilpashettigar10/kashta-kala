package com.example.kashtakala.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.kashtakala.data.entities.Quotation

@Dao
interface QuotationDao {
    @Insert
    suspend fun insert(quotation: Quotation)

    @Query("SELECT * FROM quotations ORDER BY date DESC")
    suspend fun getAllQuotations(): List<Quotation>
}