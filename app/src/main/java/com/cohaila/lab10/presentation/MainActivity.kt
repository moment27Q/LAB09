package com.cohaila.lab10.presentation
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cohaila.lab10.presentation.screens.InstructorFormScreen
import com.cohaila.lab10.presentation.screens.InstructorListScreen
import com.cohaila.lab10.viewmodel.InstructorViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: InstructorViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        InstructorFormScreen(viewModel = viewModel)
                        InstructorListScreen(viewModel = viewModel)
                    }
                }
            }
        }
    }
}