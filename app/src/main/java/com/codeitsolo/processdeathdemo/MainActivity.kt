package com.codeitsolo.processdeathdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.codeitsolo.processdeathdemo.ui.theme.ProcessDeathDemoTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProcessDeathDemoTheme {
                App()
            }
        }
    }
}

class MainViewModel(
    private val savedStateHandle: SavedStateHandle
): ViewModel() {

    companion object {
        private const val TEXT_KEY = "text"
    }

//    private val _text = MutableStateFlow("")
//    val text = _text.asStateFlow()

    val text = savedStateHandle.getStateFlow(TEXT_KEY, "")

//    fun updateText(newText: String) {
//        _text.update { newText }
//    }

    fun updateText(newText: String) {
        savedStateHandle[TEXT_KEY] = newText
    }
}

@Composable
fun App(
    modifier: Modifier = Modifier,
    viewModel: MainViewModel = viewModel()
) {
    // State
//    var text by rememberSaveable { mutableStateOf("") }
    val text by viewModel.text.collectAsStateWithLifecycle()

    // Event
    val onTextChange = { newText: String ->
//        text = newText
        viewModel.updateText(newText)
    }

    // UI
    Scaffold(
        modifier = modifier.fillMaxSize(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            Text("Process Death Example")
            TextField(
                value = text,
                onValueChange = onTextChange
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    ProcessDeathDemoTheme {
        App()
    }
}