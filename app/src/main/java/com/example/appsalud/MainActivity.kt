package com.example.appsalud

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.appsalud.navigation.NavManager
import com.example.appsalud.ui.theme.AppSaludTheme
import kotlin.getValue
import com.example.appsalud.viewModel.AppSaludViewModel
import com.example.appsalud.viewModel.SaludViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val SaludVM : SaludViewModel by viewModels()
        val AppSaludVM : AppSaludViewModel by viewModels()
        enableEdgeToEdge()
        setContent {
            AppSaludTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavManager(SaludVM, AppSaludVM)
                }
            }
        }
    }
}
