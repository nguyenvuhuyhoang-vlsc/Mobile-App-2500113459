package com.nguyenvuhuyhoang.lab1_helloworld_2500113459.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "medicines")
data class Medicine(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val dosage: String,
    val time: String,
    val note: String? = null,
    val aiExplanation: String? = null,
    val isTaken: Boolean = false
)
