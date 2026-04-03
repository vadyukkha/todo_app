package com.example.jc_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.jc_app.theme.AppTheme
import com.example.jc_app.ui.TodoScreen
import com.example.jc_app.ui.TodoViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: TodoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {
                TodoScreen(viewModel = viewModel)
            }
        }
    }
}