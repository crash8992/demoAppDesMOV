package com.example.demoapp02

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class SoporteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_soporte)

        val etEmail = findViewById<EditText>(R.id.etSoporteEmail)
        val etCodigo = findViewById<EditText>(R.id.etSoporteCodigo)
        val btnEnviar = findViewById<Button>(R.id.btnSoporteEnviar)
        val btnVerificar = findViewById<Button>(R.id.btnSoporteVerificar)
        val btnSalir = findViewById<Button>(R.id.btnSoporteSalir)

        // Al presionar enviar correo
        btnEnviar.setOnClickListener {
            val email = etEmail.text.toString().trim()
            if (email.isNotEmpty()) {
                Toast.makeText(this, "Se envió un código de verificación a: $email", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "Ingresa tu correo institucional", Toast.LENGTH_SHORT).show()
            }
        }

        // Al presionar verificar código
        btnVerificar.setOnClickListener {
            val codigo = etCodigo.text.toString().trim()
            if (codigo == "1234") { // Código de prueba
                Toast.makeText(this, "Código correcto. Acceso concedido.", Toast.LENGTH_LONG).show()
                finish() // Regresa al Login
            } else {
                Toast.makeText(this, "Código incorrecto", Toast.LENGTH_SHORT).show()
            }
        }

        // Botón salir/cancelar
        btnSalir.setOnClickListener {
            finish()
        }
    }
}