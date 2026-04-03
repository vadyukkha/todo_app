package com.example.jc_app.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.jc_app.model.TodoItem
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "todo_prefs")

class TodoDataStore(private val context: Context) {

    private val gson = Gson()

    private val ITEMS_KEY = stringPreferencesKey("items_json")

    fun getItems(): Flow<List<TodoItem>> {
        return context.dataStore.data.map { prefs ->
            val json = prefs[ITEMS_KEY] ?: "[]"
            val type = object : TypeToken<List<TodoItem>>() {}.type
            gson.fromJson(json, type)
        }
    }

    suspend fun saveItems(items: List<TodoItem>) {
        val json = gson.toJson(items)
        context.dataStore.edit { prefs ->
            prefs[ITEMS_KEY] = json
        }
    }
}