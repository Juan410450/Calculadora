package com.example.calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var txtResultado: TextView
    private var numeroActual = ""
    private var numeroAnterior = ""
    private var operacion = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtResultado = findViewById(R.id.txtResultado)

        val botonesNumeros = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6,
            R.id.btn7, R.id.btn8, R.id.btn9
        )

        for (id in botonesNumeros) {
            findViewById<Button>(id).setOnClickListener {
                val boton = it as Button
                numeroActual += boton.text
                txtResultado.text = numeroActual
            }
        }

        findViewById<Button>(R.id.btnDot).setOnClickListener {
            // Solo agrega el punto si el número actual no tiene uno
            if (!numeroActual.contains(".")) {
                if (numeroActual.isEmpty()) {
                    numeroActual = "0."
                } else {
                    numeroActual += "."
                }
                txtResultado.text = numeroActual
            }
        }

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            numeroActual = ""
            numeroAnterior = ""
            operacion = ""
            txtResultado.text = "0"
        }

        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            seleccionarOperacion("+")
        }

        findViewById<Button>(R.id.btnSubtract).setOnClickListener {
            seleccionarOperacion("-")
        }

        findViewById<Button>(R.id.btnMultiply).setOnClickListener {
            seleccionarOperacion("*")
        }

        findViewById<Button>(R.id.btnDivide).setOnClickListener {
            seleccionarOperacion("/")
        }

        findViewById<Button>(R.id.btnEquals).setOnClickListener {
            calcularResultado()
        }
    }

    private fun seleccionarOperacion(op: String) {
        numeroAnterior = numeroActual
        numeroActual = ""
        operacion = op
    }

    private fun calcularResultado() {
        val num1 = numeroAnterior.toDouble()
        val num2 = numeroActual.toDouble()
        var resultado = 0.0

        when (operacion) {
            "+" -> resultado = num1 + num2
            "-" -> resultado = num1 - num2
            "*" -> resultado = num1 * num2
            "/" -> resultado = num1 / num2
        }

        txtResultado.text = resultado.toString()
        numeroActual = resultado.toString()
    }
}