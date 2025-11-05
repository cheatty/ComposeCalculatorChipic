//Чипизубов Данил
package com.example.composecalculatorchipic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composecalculatorchipic.logic.CalculatorLogic
import com.example.composecalculatorchipic.ui.theme.ComposeCalculatorChipicTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeCalculatorChipicTheme {
                CalculatorApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorApp() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.app_name)) },
                colors = TopAppBarDefaults.largeTopAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            MainScreen()
        }
    }
}

@Composable
fun CalculatorDisplay(value: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.DarkGray, RoundedCornerShape(10.dp))
            .padding(16.dp),
        contentAlignment = Alignment.CenterEnd
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White
        )
    }
}

@Composable
fun CalculatorButton(
    symbol: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(containerColor = Color.Gray),
        contentPadding = PaddingValues(20.dp)
    ) {
        Text(
            text = symbol,
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White
        )
    }
}

@Composable
fun MainScreen() {
    var displayValue by remember { mutableStateOf("0") }
    var currentOperation by remember { mutableStateOf<String?>(null) }
    var firstOperand by remember { mutableStateOf<Double?>(null) }

    val logic = remember { CalculatorLogic() }

    fun handleDigit(digit: String) {
        displayValue = if (displayValue == "0") digit else displayValue + digit
    }

    fun handleOperation(operation: String) {
        firstOperand = displayValue.toDouble()
        displayValue = "0"
        currentOperation = operation
    }

    fun calculateResult() {
        if (firstOperand == null || currentOperation == null) {
            return
        }

        val secondOperand = displayValue.toDouble()
        val result = when (currentOperation) {
            "+" -> logic.add(firstOperand!!, secondOperand)
            "-" -> logic.subtract(firstOperand!!, secondOperand)
            "*" -> logic.multiply(firstOperand!!, secondOperand)
            "/" -> logic.divide(firstOperand!!, secondOperand)
            else -> secondOperand
        }
        displayValue = result.toString()
        currentOperation = null
    }

    fun clear() {
        displayValue = "0"
        currentOperation = null
        firstOperand = null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CalculatorDisplay(value = displayValue)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CalculatorButton(symbol = stringResource(id = R.string.button_7), modifier = Modifier.weight(1f)) { handleDigit("7") }
            CalculatorButton(symbol = stringResource(id = R.string.button_8), modifier = Modifier.weight(1f)) { handleDigit("8") }
            CalculatorButton(symbol = stringResource(id = R.string.button_9), modifier = Modifier.weight(1f)) { handleDigit("9") }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CalculatorButton(symbol = stringResource(id = R.string.button_4), modifier = Modifier.weight(1f)) { handleDigit("4") }
            CalculatorButton(symbol = stringResource(id = R.string.button_5), modifier = Modifier.weight(1f)) { handleDigit("5") }
            CalculatorButton(symbol = stringResource(id = R.string.button_6), modifier = Modifier.weight(1f)) { handleDigit("6") }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CalculatorButton(symbol = stringResource(id = R.string.button_1), modifier = Modifier.weight(1f)) { handleDigit("1") }
            CalculatorButton(symbol = stringResource(id = R.string.button_2), modifier = Modifier.weight(1f)) { handleDigit("2") }
            CalculatorButton(symbol = stringResource(id = R.string.button_3), modifier = Modifier.weight(1f)) { handleDigit("3") }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CalculatorButton(symbol = stringResource(id = R.string.button_0), modifier = Modifier.weight(1f)) { handleDigit("0") }
            CalculatorButton(symbol = stringResource(id = R.string.button_dot), modifier = Modifier.weight(1f)) {
                if (!displayValue.contains(".")) {
                    displayValue += "."
                }
            }
            CalculatorButton(symbol = stringResource(id = R.string.button_clear), modifier = Modifier.weight(1f)) { clear() }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CalculatorButton(symbol = stringResource(id = R.string.button_plus), modifier = Modifier.weight(1f)) { handleOperation("+") }
            CalculatorButton(symbol = stringResource(id = R.string.button_minus), modifier = Modifier.weight(1f)) { handleOperation("-") }
            CalculatorButton(symbol = stringResource(id = R.string.button_multiply), modifier = Modifier.weight(1f)) { handleOperation("*") }
            CalculatorButton(symbol = stringResource(id = R.string.button_divide), modifier = Modifier.weight(1f)) { handleOperation("/") }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            CalculatorButton(symbol = stringResource(id = R.string.button_equals), modifier = Modifier.weight(1f)) { calculateResult() }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCalculatorApp() {
    ComposeCalculatorChipicTheme {
        CalculatorApp()
    }
}