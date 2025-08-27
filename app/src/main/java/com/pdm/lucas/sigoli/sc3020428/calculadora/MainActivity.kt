package com.pdm.lucas.sigoli.sc3020428.calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var display: TextView

    private var firstOperand: Double? = null
    private var pendingOperand: Char?  = null
    private var isUserTypingRef: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.tvDisplay)

        val digitButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        digitButtons.forEach{id -> findViewById<Button>(id).setOnClickListener{ onDigitClick((it as Button).text.toString()) } }


        findViewById<Button>(R.id.btnAdd).setOnClickListener { onOperationClick('+') }
        findViewById<Button>(R.id.btnSub).setOnClickListener { onOperationClick('−') }
        findViewById<Button>(R.id.btnMul).setOnClickListener { onOperationClick('×') }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { onOperationClick('÷') }

        findViewById<Button>(R.id.btnEquals).setOnClickListener{onEqualsClick()}
        findViewById<Button>(R.id.btnClear).setOnClickListener{clearAll()}
    }

    private fun onDigitClick(digit:String){
        val current = display.text.toString()

        if(!isUserTypingRef || current == "0" ){
            display.text = digit
            isUserTypingRef= true
        } else display.append(digit)
    }

    private fun onOperationClick(operand: Char) {
        val currentValue = display.text.toString().toDoubleOrNull() ?: 0.0

        if (firstOperand == null)  firstOperand = currentValue

        else if (pendingOperand != null && isUserTypingRef)  {
            val result = compute(firstOperand!!, currentValue, pendingOperand!!) ?: return clearAll()
            firstOperand = result
            display.text = formatResult(result)
        }

        pendingOperand = operand
        isUserTypingRef = false
    }

    private fun compute(a: Double, b: Double, op: Char): Double? = when (op) {
        '+', '＋' -> a + b
        '−', '-' -> a - b
        '×', '*' -> a * b
        '÷', '/' -> if (b == 0.0) {
            Toast.makeText(this, getString(R.string.msg_div_zero), Toast.LENGTH_SHORT).show()
            null
        } else a / b
        else -> b
    }

    private fun clearAll() {
        display.text = "0"
        firstOperand = null
        pendingOperand = null
        isUserTypingRef = false
    }


    private fun formatResult(value: Double): String {
        val asLong = value.toLong()
        return if (value == asLong.toDouble()) asLong.toString() else value.toString()
    }

    private fun onEqualsClick(){
        val second = display.text.toString().toDoubleOrNull() ?: 0.0

        if (firstOperand == null || pendingOperand == null) return

        val result = compute(firstOperand!!, second, pendingOperand!!) ?: return clearAll()

        display.text = formatResult(result)

        firstOperand = null
        pendingOperand = null
        isUserTypingRef = false}
}