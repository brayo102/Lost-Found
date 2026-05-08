package com.brayo.lostfound.data

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

data class LostFoundItem(
    val title: String,
    val description: String,
    val location: String,
    val phone: String,
    val type: String
)

class LostFoundViewModel : ViewModel() {

    val items = mutableStateListOf<LostFoundItem>()

    fun addItem(item: LostFoundItem) {
        items.add(item)
    }
}