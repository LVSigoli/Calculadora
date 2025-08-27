package com.pdm.lucas.sigoli.sc3020428.calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var display: TextView

    private var firstOperand: Int? = null
    private var pendingOperand: Int?  = null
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
    }

    private fun onDigitClick(digit:String){
        val current = display.text.toString()

        if(!isUserTypingRef || current == "0" ){
            display.text = digit
            isUserTypingRef= true
        } else display.append(digit)
    }
}