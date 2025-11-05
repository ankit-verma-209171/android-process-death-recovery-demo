package com.codeitsolo.processdeathdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.codeitsolo.processdeathdemo.ui.theme.ProcessDeathDemoTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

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
) : ViewModel() {

    companion object {
        private const val SAVED_STATE_HANDLE_KEY = "savedStateHandleText"
    }

    // Approach 3: ViewModel with MutableStateFlow
    // This state will NOT survive process death.
    private val _mutableStateFlowText = MutableStateFlow("")
    val mutableStateFlowText = _mutableStateFlowText.asStateFlow()

    fun onMutableStateFlowTextChange(newText: String) {
        _mutableStateFlowText.value = newText
    }

    // Approach 4: ViewModel with SavedStateHandle
    // This state WILL survive process death.
    val savedStateHandleText = savedStateHandle.getStateFlow(SAVED_STATE_HANDLE_KEY, "")

    fun onSavedStateHandleTextChange(newText: String) {
        savedStateHandle[SAVED_STATE_HANDLE_KEY] = newText
    }
}

@Composable
fun App(
    modifier: Modifier = Modifier,
    viewModel: MainViewModel = viewModel()
) {
    // Approach 1: remember { mutableStateOf("") }
    // This state will NOT survive process death or configuration changes.
    var rememberText by remember { mutableStateOf("") }

    // Approach 2: rememberSaveable { mutableStateOf("") }
    // This state WILL survive process death and configuration changes.
    var rememberSaveableText by rememberSaveable { mutableStateOf("") }

    // Approach 3: From ViewModel
    // This state will NOT survive process death but will survive configuration changes.
    val mutableStateFlowText by viewModel.mutableStateFlowText.collectAsStateWithLifecycle()

    // Approach 4: From ViewModel
    // This state WILL survive process death and configuration changes.
    val savedStateHandleText by viewModel.savedStateHandleText.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier.fillMaxSize(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .padding(top = 16.dp, start = 16.dp, end = 16.dp)
                .imePadding()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Process Death Demo",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // 1. remember
            Text(
                text = "1. remember { mutableStateOf('') }",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Survives recomposition. Lost on configuration change or process death.",
                style = MaterialTheme.typography.bodySmall
            )
            TextField(
                value = rememberText,
                onValueChange = { rememberText = it },
                modifier = Modifier.fillMaxWidth()
            )

            // 2. rememberSaveable
            Text(
                text = "2. rememberSaveable { mutableStateOf('') }",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 16.dp)
            )
            Text(
                text = "Survives recomposition, configuration change, and process death.",
                style = MaterialTheme.typography.bodySmall
            )
            TextField(
                value = rememberSaveableText,
                onValueChange = { rememberSaveableText = it },
                modifier = Modifier.fillMaxWidth()
            )

            // 3. MutableStateFlow in ViewModel
            Text(
                text = "3. ViewModel with MutableStateFlow",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 16.dp)
            )
            Text(
                text = "Survives recomposition and configuration change. Lost on process death.",
                style = MaterialTheme.typography.bodySmall
            )
            TextField(
                value = mutableStateFlowText,
                onValueChange = viewModel::onMutableStateFlowTextChange,
                modifier = Modifier.fillMaxWidth()
            )

            // 4. SavedStateHandle in ViewModel
            Text(
                text = "4. ViewModel with SavedStateHandle",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 16.dp)
            )
            Text(
                text = "Survives recomposition, configuration change, and process death.",
                style = MaterialTheme.typography.bodySmall
            )
            TextField(
                value = savedStateHandleText,
                onValueChange = viewModel::onSavedStateHandleTextChange,
                modifier = Modifier.fillMaxWidth()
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