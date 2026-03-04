package com.example.myapplication.composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.database.CounterDataStore
import kotlinx.coroutines.launch

@Composable
fun CounterScreen() {
    val context = LocalContext.current
    val counterDataStore = remember { CounterDataStore(context) }
    val coroutineScope = rememberCoroutineScope()
    var counter by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        counterDataStore.counterFlow.collect { value ->
            counter = value
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = counter.toString(),
            fontSize = 64.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = {
                    coroutineScope.launch {
                        counterDataStore.decrementCounter()
                    }
                }
            ) {
                Text("−")
            }

            Button(
                onClick = {
                    coroutineScope.launch {
                        counterDataStore.incrementCounter()
                    }
                }
            ) {
                Text("+")
            }
        }
    }
}
