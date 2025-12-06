package com.example.calculatorapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etInput: EditText
    private var expression = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etInput = findViewById(R.id.etInput)

        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
            R.id.btn8, R.id.btn9
        )

        for (id in numberButtons) {
            findViewById<Button>(id).setOnClickListener {
                val text = (it as Button).text.toString()
                expression += text
                etInput.setText(expression)
            }
        }

        val operatorButtons = listOf(
            R.id.btnPlus, R.id.btnMinus, R.id.btnMultiply, R.id.btnDivide
        )

        for (id in operatorButtons) {
            findViewById<Button>(id).setOnClickListener {
                val text = (it as Button).text.toString()
                expression += text
                etInput.setText(expression)
            }
        }

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            expression = ""
            etInput.setText("")
        }

        findViewById<Button>(R.id.btnEqual).setOnClickListener {
            try {
                val result = simpleCalculate(expression)
                etInput.setText(result.toString())
                expression = result.toString()
            } catch (e: Exception) {
                etInput.setText("Error")
                expression = ""
            }
        }
    }

    private fun simpleCalculate(expr: String): Double {
        // Regex tách toán hạng và toán tử
        val regex = Regex("([+\\-*/])")
        val parts = expr.split(regex)
        val operators = regex.findAll(expr).map { it.value }.toList()

        if (parts.size < 2) return parts.firstOrNull()?.toDoubleOrNull() ?: 0.0

        var result = parts[0].toDouble()
        for (i in operators.indices) {
            val next = parts[i + 1].toDouble()
            when (operators[i]) {
                "+" -> result += next
                "-" -> result -= next
                "*" -> result *= next
                "/" -> result /= next
            }
        }
        return result
    }
}
