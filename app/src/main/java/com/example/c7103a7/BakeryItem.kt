package com.example.c7103a7
//Challenge 1
data class BakeryItem(
    val name: String,
    val sold: Double,
    val price: Double
){
    //Challenge 2
    fun revenue(): Double {
        return sold * price
    }
}