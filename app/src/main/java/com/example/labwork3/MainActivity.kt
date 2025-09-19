package com.example.labwork3

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import net.objecthunter.exp4j.ExpressionBuilder

class MainActivity : AppCompatActivity() {

    private lateinit var tvOne: TextView
    private lateinit var tvTwo: TextView
    private lateinit var tvThree: TextView
    private lateinit var tvFour: TextView
    private lateinit var tvFive: TextView
    private lateinit var tvSix: TextView
    private lateinit var tvSeven: TextView
    private lateinit var tvEight: TextView
    private lateinit var tvNine: TextView
    private lateinit var tvZero: TextView
    private lateinit var tvClearAll: TextView
    private lateinit var tvOpenBrackets: TextView
    private lateinit var tvCloseBrackets: TextView
    private lateinit var tvDivide: TextView
    private lateinit var tvMultiple: TextView
    private lateinit var tvPlus: TextView
    private lateinit var tvMinus: TextView
    private lateinit var tvDot: TextView
    private lateinit var tvClearLast: TextView
    private lateinit var tvEquals: TextView
    private lateinit var tvResults: TextView
    private lateinit var tvInput: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        initViews()
        setListeners()
    }

    private fun initViews() {
        tvOne = findViewById(R.id.btn_one)
        tvTwo = findViewById(R.id.btn_two)
        tvThree = findViewById(R.id.btn_three)
        tvFour = findViewById(R.id.btn_four)
        tvFive = findViewById(R.id.btn_five)
        tvSix = findViewById(R.id.btn_six)
        tvSeven = findViewById(R.id.btn_seven)
        tvEight = findViewById(R.id.btn_eight)
        tvNine = findViewById(R.id.btn_nine)
        tvZero = findViewById(R.id.btn_zero)
        tvClearAll = findViewById(R.id.btn_ac)
        tvOpenBrackets = findViewById(R.id.btn_open_brackets)
        tvCloseBrackets = findViewById(R.id.btn_close_brackets)
        tvDivide = findViewById(R.id.btn_divide)
        tvMultiple = findViewById(R.id.btn_multiple)
        tvPlus = findViewById(R.id.btn_plus)
        tvMinus = findViewById(R.id.btn_minus)
        tvDot = findViewById(R.id.btn_dot)
        tvClearLast = findViewById(R.id.btn_delete_last)
        tvEquals = findViewById(R.id.btn_equals)
        tvResults = findViewById(R.id.tv_result)
        tvInput = findViewById(R.id.tv_input_view)
    }

    private fun setListeners() {
        tvOne.setOnClickListener { appendInput("1") }
        tvTwo.setOnClickListener { appendInput("2") }
        tvThree.setOnClickListener { appendInput("3") }
        tvFour.setOnClickListener { appendInput("4") }
        tvFive.setOnClickListener { appendInput("5") }
        tvSix.setOnClickListener { appendInput("6") }
        tvSeven.setOnClickListener { appendInput("7") }
        tvEight.setOnClickListener { appendInput("8") }
        tvNine.setOnClickListener { appendInput("9") }
        tvZero.setOnClickListener { appendInput("0") }
        tvDot.setOnClickListener { appendInput(".") }
        tvOpenBrackets.setOnClickListener { appendInput("(") }
        tvCloseBrackets.setOnClickListener { appendInput(")") }
        tvDivide.setOnClickListener { appendInput("/") }
        tvMultiple.setOnClickListener { appendInput("*") }
        tvPlus.setOnClickListener { appendInput("+") }
        tvMinus.setOnClickListener { appendInput("-") }

        tvClearAll.setOnClickListener {
            tvInput.text = ""
            tvResults.text = ""
        }

        tvClearLast.setOnClickListener {
            val currentText = tvInput.text.toString()
            if (currentText.isNotEmpty()) {
                tvInput.text = currentText.substring(0, currentText.length - 1)
            }
        }

        tvEquals.setOnClickListener {
            evaluateExpression()
        }
    }

    private fun appendInput(string: String) {
        tvInput.append(string)
    }

    private fun evaluateExpression() {
        try {
            val expression = ExpressionBuilder(tvInput.text.toString()).build()
            val result = expression.evaluate()

            val longResult = result.toLong()
            if (result == longResult.toDouble()) {
                tvResults.text = longResult.toString()
            } else {
                tvResults.text = result.toString()
            }

        } catch (e: Exception) {
            Log.d("CalculatorError", "Invalid Expression: ${e.message}")
            tvResults.text = "Error"
        }
    }
}