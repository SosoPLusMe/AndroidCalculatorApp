package com.example.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.calculator.ui.theme.CalculatorTheme
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.calculator.ui.theme.CalculatorTheme
import androidx.compose.foundation.background

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.material3.TextField

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            CalculatorTheme {
                var currentPage by remember { mutableStateOf("calculator") }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    when (currentPage) {
                        "calculator" -> CalculatorScreen(
                            modifier = Modifier.padding(innerPadding),
                            onNavigateToBill = { currentPage = "bill" }
                        )

                        "bill" -> BillCalculator(
                            modifier = Modifier.padding(innerPadding),
                            onNavigateBack = { currentPage = "calculator" }
                        )
                    }
                }

            }
        }
    }
}



@Composable
fun CalculatorScreen(modifier: Modifier = Modifier , onNavigateToBill: () -> Unit) {
    var display by remember { mutableStateOf("") }
    var expression by remember{ mutableStateOf("")}


    Column(modifier) {

        Button(onClick = onNavigateToBill) {
            Text("Go to Bill Calculator")
        }

        Row{
            Button(onClick = { display += "1" }) {
                Text("1")
            }
            Button(onClick = { display += "2" }) {
                Text("2")
            }
            Button(onClick = { display += "3" }) {
                Text("3")
            }
            Button(onClick = { display = "" }) {
                Text("C")
            }

        }
        Row{
            Button(onClick = { display += "4" }) {
                Text("4")
            }
            Button(onClick = { display += "5" }) {
                Text("5")
            }
            Button(onClick = { display += "6" }) {
                Text("6")
            }
            Button(onClick = { display += "-" }) {
                Text("-")
            }
        }
        Row {
            Button(onClick = { display += "7" }) {
                Text("7")
            }
            Button(onClick = { display += "8" }) {
                Text("8")
            }
            Button(onClick = { display += "9" }) {
                Text("9")
            }
            Button(onClick = { display += "/" }) {
                Text("/")
            }
        }

        Row{
            Button(onClick = { display += "X" }) {
                Text("X")
            }
            Button(onClick = { display += "0" }) {
                Text("0")
            }
            Button(onClick = { display += "+" }) {
                Text("+")
            }
            Button(onClick = { display += "." }) {
                Text(".")
            }
            Button(onClick = {
                expression = display
                val result = MathDLL().evaluate(expression).toString()
                display = result
            }) {
                Text("=")
            }
        }
        Text(display)



    }
}

@Composable
fun BillCalculator(modifier: Modifier = Modifier, onNavigateBack: () -> Unit) {
    var current by remember { mutableStateOf("") }
    var previous by remember { mutableStateOf("") }
    var output by remember { mutableStateOf("") }


    Column(modifier) {

        Button(onClick = onNavigateBack) {
            Text("Go to Bill Calculator")
        }
        TextField(
            value = current,
            onValueChange = { current = it },
            label = { Text("Current Reading") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),

        )

        TextField(
            value = previous,
            onValueChange = { previous = it },
            label = { Text("Previous Reading") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),

        )

        Row {
            Button(onClick = {
                output += ((current.toDouble() - previous.toDouble()) * 2.5)
            }) {
                Text("Calculate")
            }
        }
        Text(output)
    }
}