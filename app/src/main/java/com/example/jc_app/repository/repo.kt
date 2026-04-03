package com.example.jc_app.repository

import com.example.jc_app.model.TodoItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class TodoRepository(private val dataStore: TodoDataStore) {

    val items: Flow<List<TodoItem>> = dataStore.getItems()

    private suspend fun currentList(): MutableList<TodoItem> {
        return dataStore.getItems().first().toMutableList()
    }

    suspend fun add(text: String) {
        val list = currentList()
        val newId = (list.maxOfOrNull { it.id } ?: 0L) + 1

        list.add(
            TodoItem(
                id = newId,
                text = text
            )
        )
        dataStore.saveItems(list)
    }

    suspend fun delete(item: TodoItem) {
        val list = currentList()
        list.removeAll { it.id == item.id }
        dataStore.saveItems(list)
    }

    suspend fun update(updated: TodoItem) {
        val list = currentList()
        val index = list.indexOfFirst { it.id == updated.id }
        if (index != -1) {
            list[index] = updated
            dataStore.saveItems(list)
        }
    }
}
