package com.example.jc_app.model

data class TodoItem(
    val id: Long = 0,
    val text: String,
    val isDone: Boolean = false
)