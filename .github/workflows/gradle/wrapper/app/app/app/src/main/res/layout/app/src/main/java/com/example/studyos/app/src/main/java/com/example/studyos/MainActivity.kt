package com.example.studyos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    StudyHomeScreen()
                }
            }
        }
    }
}

@Composable
fun StudyHomeScreen() {
    val context = LocalContext.current
    var goal by remember { mutableStateOf(StudyStore.getGoal(context)) }
    var streak by remember { mutableIntStateOf(StudyStore.getStreak(context)) }
    var statusMessage by remember { mutableStateOf("Ready") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Study OS",
            style = MaterialTheme.typography.headlineMedium
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Current Streak",
                    style = MaterialTheme.typography.labelMedium
                )
                Text(
                    text = "$streak Days",
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }

        OutlinedTextField(
            value = goal,
            onValueChange = { goal = it },
            label = { Text("Today's Target") },
            singleLine = false,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                streak = StudyStore.saveAndRefresh(context, goal, markDone = false)
                statusMessage = "Target saved & widget refreshed."
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Target & Update Widget")
        }

        OutlinedButton(
            onClick = {
                streak = StudyStore.saveAndRefresh(context, goal, markDone = true)
                statusMessage = "Completed! Streak updated to $streak days."
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Complete Target (+1 Streak)")
        }

        Text(
            text = statusMessage,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
