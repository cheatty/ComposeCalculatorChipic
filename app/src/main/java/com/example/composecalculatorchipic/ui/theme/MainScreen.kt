//Тихонов Леонид
package com.example.composecalculatorchipic.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composecalculatorchipic.logic.CalculatorLogic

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
            CalculatorButton(symbol = "7", modifier = Modifier.weight(1f)) { handleDigit("7") }
            CalculatorButton(symbol = "8", modifier = Modifier.weight(1f)) { handleDigit("8") }
            CalculatorButton(symbol = "9", modifier = Modifier.weight(1f)) { handleDigit("9") }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CalculatorButton(symbol = "4", modifier = Modifier.weight(1f)) { handleDigit("4") }
            CalculatorButton(symbol = "5", modifier = Modifier.weight(1f)) { handleDigit("5") }
            CalculatorButton(symbol = "6", modifier = Modifier.weight(1f)) { handleDigit("6") }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CalculatorButton(symbol = "1", modifier = Modifier.weight(1f)) { handleDigit("1") }
            CalculatorButton(symbol = "2", modifier = Modifier.weight(1f)) { handleDigit("2") }
            CalculatorButton(symbol = "3", modifier = Modifier.weight(1f)) { handleDigit("3") }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CalculatorButton(symbol = "0", modifier = Modifier.weight(1f)) { handleDigit("0") }
            CalculatorButton(symbol = ".", modifier = Modifier.weight(1f)) {
                if (!displayValue.contains(".")) {
                    displayValue += "."
                }
            }
            CalculatorButton(symbol = "C", modifier = Modifier.weight(1f)) { clear() }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CalculatorButton(symbol = "+", modifier = Modifier.weight(1f)) { handleOperation("+") }
            CalculatorButton(symbol = "-", modifier = Modifier.weight(1f)) { handleOperation("-") }
            CalculatorButton(symbol = "*", modifier = Modifier.weight(1f)) { handleOperation("*") }
            CalculatorButton(symbol = "/", modifier = Modifier.weight(1f)) { handleOperation("/") }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            CalculatorButton(symbol = "=", modifier = Modifier.weight(1f)) { calculateResult() }
        }
    }
}
