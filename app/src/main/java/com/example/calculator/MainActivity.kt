package com.example.calculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView
    private var currentNumber: String = "0"
    private var previousNumber: String = ""
    private var operation: String = ""
    private var shouldResetDisplay: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.display)

        // Number buttons
        setupNumberButton(R.id.btn0, "0")
        setupNumberButton(R.id.btn1, "1")
        setupNumberButton(R.id.btn2, "2")
        setupNumberButton(R.id.btn3, "3")
        setupNumberButton(R.id.btn4, "4")
        setupNumberButton(R.id.btn5, "5")
        setupNumberButton(R.id.btn6, "6")
        setupNumberButton(R.id.btn7, "7")
        setupNumberButton(R.id.btn8, "8")
        setupNumberButton(R.id.btn9, "9")

        // Operation buttons
        findViewById<Button>(R.id.btnAdd).setOnClickListener { setOperation("+") }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener { setOperation("−") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { setOperation("×") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { setOperation("÷") }

        // Special buttons
        findViewById<Button>(R.id.btnEquals).setOnClickListener { calculate() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { clear() }
        findViewById<Button>(R.id.btnDelete).setOnClickListener { delete() }
        findViewById<Button>(R.id.btnDecimal).setOnClickListener { addDecimal() }
    }

    private fun setupNumberButton(buttonId: Int, number: String) {
        findViewById<Button>(buttonId).setOnClickListener {
            appendNumber(number)
        }
    }

    private fun appendNumber(number: String) {
        if (shouldResetDisplay) {
            currentNumber = "0"
            shouldResetDisplay = false
        }

        if (currentNumber == "0") {
            currentNumber = number
        } else {
            currentNumber += number
        }
        updateDisplay()
    }

    private fun addDecimal() {
        if (shouldResetDisplay) {
            currentNumber = "0"
            shouldResetDisplay = false
        }

        if (!currentNumber.contains(".")) {
            currentNumber += "."
            updateDisplay()
        }
    }

    private fun setOperation(op: String) {
        if (previousNumber.isNotEmpty() && !shouldResetDisplay) {
            calculate()
        } else {
            previousNumber = currentNumber
        }

        operation = op
        shouldResetDisplay = true
    }

    private fun calculate() {
        if (previousNumber.isEmpty() || operation.isEmpty()) {
            return
        }

        val prev = previousNumber.toDoubleOrNull() ?: return
        val curr = currentNumber.toDoubleOrNull() ?: return

        val result = when (operation) {
            "+" -> prev + curr
            "−" -> prev - curr
            "×" -> prev * curr
            "÷" -> {
                if (curr == 0.0) {
                    display.text = "Error"
                    clear()
                    return
                }
                prev / curr
            }
            else -> return
        }

        // Format result to remove unnecessary decimals
        currentNumber = if (result % 1 == 0.0) {
            result.toInt().toString()
        } else {
            result.toString()
        }

        previousNumber = ""
        operation = ""
        shouldResetDisplay = true
        updateDisplay()
    }

    private fun clear() {
        currentNumber = "0"
        previousNumber = ""
        operation = ""
        shouldResetDisplay = false
        updateDisplay()
    }

    private fun delete() {
        if (shouldResetDisplay) {
            return
        }

        if (currentNumber.length > 1) {
            currentNumber = currentNumber.dropLast(1)
        } else {
            currentNumber = "0"
        }
        updateDisplay()
    }

    private fun updateDisplay() {
        display.text = currentNumber
    }
}

