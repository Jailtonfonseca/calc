package com.calculadorasimples.app

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CalculatorViewModel : ViewModel() {

    private val _state = MutableStateFlow(CalculatorState())
    val state: StateFlow<CalculatorState> = _state.asStateFlow()

    fun onAction(action: CalculatorAction) {
        when (action) {
            is CalculatorAction.Number -> enterNumber(action.number)
            is CalculatorAction.Decimal -> enterDecimal()
            is CalculatorAction.Clear -> performClear()
            is CalculatorAction.Delete -> performDeletion()
            is CalculatorAction.Operation -> enterOperation(action.operation)
            is CalculatorAction.Calculate -> performCalculation()
        }
    }

    private fun enterNumber(number: Int) {
        _state.update {
            if (it.operation == null) {
                val newNumber1 = if (it.number1 == "0") number.toString() else it.number1 + number
                it.copy(
                    number1 = newNumber1,
                    result = newNumber1
                )
            } else {
                val newNumber2 = if (it.number2 == "0") number.toString() else it.number2 + number
                it.copy(
                    number2 = newNumber2,
                    result = newNumber2
                )
            }
        }
    }

    private fun enterDecimal() {
        _state.update {
            if (it.operation == null) {
                if (!it.number1.contains(".")) {
                    val newNumber1 = if (it.number1.isEmpty()) "0." else it.number1 + "."
                    it.copy(number1 = newNumber1, result = newNumber1)
                } else it
            } else {
                if (!it.number2.contains(".")) {
                    val newNumber2 = if (it.number2.isEmpty()) "0." else it.number2 + "."
                    it.copy(number2 = newNumber2, result = newNumber2)
                } else it
            }
        }
    }

    private fun performClear() {
        _state.value = CalculatorState()
    }

    private fun performDeletion() {
        _state.update {
            when {
                it.number2.isNotEmpty() -> {
                    val newNumber2 = it.number2.dropLast(1)
                    it.copy(number2 = newNumber2, result = if (newNumber2.isEmpty()) "0" else newNumber2)
                }
                it.operation != null -> {
                    it.copy(operation = null, ongoingExpression = it.number1)
                }
                it.number1.isNotEmpty() -> {
                    val newNumber1 = it.number1.dropLast(1)
                    it.copy(number1 = newNumber1, result = if (newNumber1.isEmpty()) "0" else newNumber1)
                }
                else -> it
            }
        }
    }

    private fun enterOperation(operation: CalculatorOperation) {
        _state.update {
            if (it.number1.isNotEmpty()) {
                // Chained operation support: if we already have num1, op, and num2, calculate first
                if (it.number2.isNotEmpty()) {
                    val result = calculateResult(it.number1, it.number2, it.operation)
                    // If result is Error, reset or handle gracefully? Let's reset to error state
                    if (result == "Erro") {
                         CalculatorState(result = "Erro")
                    } else {
                         it.copy(
                            number1 = result,
                            number2 = "",
                            operation = operation,
                            result = result,
                            ongoingExpression = "$result ${operation.symbol}"
                        )
                    }
                } else {
                     it.copy(
                        operation = operation,
                        ongoingExpression = "${it.number1} ${operation.symbol}"
                    )
                }
            } else {
                // If number1 is empty but we have a previous result (handled by starting with number1 populated?)
                // If number1 is empty, maybe user wants to start with negative? or ignore.
                // For simplicity, ignore if no number started, unless handling negative numbers (not strictly requested).
                it
            }
        }
    }

    private fun performCalculation() {
        _state.update {
            if (it.number1.isNotEmpty() && it.number2.isNotEmpty() && it.operation != null) {
                val result = calculateResult(it.number1, it.number2, it.operation)
                it.copy(
                    number1 = result,
                    number2 = "",
                    operation = null,
                    result = result,
                    ongoingExpression = ""
                )
            } else it
        }
    }

    private fun calculateResult(n1: String, n2: String, op: CalculatorOperation?): String {
        val num1 = n1.toDoubleOrNull()
        val num2 = n2.toDoubleOrNull()

        if (num1 == null || num2 == null || op == null) return "Erro"

        val result = when (op) {
            CalculatorOperation.ADD -> num1 + num2
            CalculatorOperation.SUBTRACT -> num1 - num2
            CalculatorOperation.MULTIPLY -> num1 * num2
            CalculatorOperation.DIVIDE -> {
                if (num2 == 0.0) return "Erro"
                num1 / num2
            }
        }

        // Format: Int/Long if no decimal, otherwise Double
        return if (result % 1.0 == 0.0) {
            // Use toLong to avoid Integer overflow for large numbers
            result.toLong().toString()
        } else {
            result.toString()
        }
    }
}

sealed class CalculatorAction {
    data class Number(val number: Int) : CalculatorAction()
    object Clear : CalculatorAction()
    object Delete : CalculatorAction()
    object Decimal : CalculatorAction()
    object Calculate : CalculatorAction()
    data class Operation(val operation: CalculatorOperation) : CalculatorAction()
}
