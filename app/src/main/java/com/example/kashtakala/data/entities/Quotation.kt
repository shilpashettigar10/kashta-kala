package com.example.kashtakala.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quotations")
data class Quotation(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val woodCost: Double,
    val laborCost: Double,
    val extraCharges: Double,
    val totalAmount: Double,
    val date: Long = System.currentTimeMillis()
)