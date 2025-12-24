package com.example.byod2

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.byod2.ui.theme.BYOD2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BYOD2Theme {
                MainScreen()
            }
        }
    }
}
@Composable
fun MainScreen() {

    val context = LocalContext.current
    var subject by remember { mutableStateOf("") }
    var timing by remember { mutableStateOf("0") }
    var isChecked by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TextField(value = subject, onValueChange = { subject = it },
            label = { Text("Subject Name") },
            modifier = Modifier.fillMaxWidth()
        )

        TextField(value = timing, onValueChange = { timing = it },
            label = { Text("Timing") },
            modifier = Modifier.fillMaxWidth()
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = isChecked, onCheckedChange = { isChecked = it }
            )
            Text(text = "I agree")
        }

        Button(
            modifier = Modifier.fillMaxWidth(), onClick = {
                if (timing > "0" && isChecked) {
                    val intent = Intent(context, MainActivityBYOD::class.java)
                    intent.putExtra("SUBJECT_NAME", subject)
                    context.startActivity(intent)
                } else {
                    Toast.makeText(context, "Timing must be greater than 0 and checkbox must be selected", Toast.LENGTH_LONG).show()
                }
            }
        ) {
            Text("Submit")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BYOD2Theme {
    }
}