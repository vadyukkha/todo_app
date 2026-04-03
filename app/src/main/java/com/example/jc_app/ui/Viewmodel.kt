package com.example.jc_app.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.jc_app.repository.TodoDataStore
import com.example.jc_app.model.TodoItem
import com.example.jc_app.repository.TodoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TodoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = TodoRepository(
        TodoDataStore(application)
    )

    val items = repository.items.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    fun add(text: String) {
        if (text.isBlank()) return
        viewModelScope.launch {
            repository.add(text)
        }
    }

    fun delete(item: TodoItem) {
        viewModelScope.launch {
            repository.delete(item)
        }
    }

    fun toggleDone(item: TodoItem) {
        viewModelScope.launch {
            repository.update(item.copy(isDone = !item.isDone))
        }
    }

    fun updateText(item: TodoItem, text: String) {
        if (text.isBlank()) return
        viewModelScope.launch {
            repository.update(item.copy(text = text))
        }
    }
}