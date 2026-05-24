package com.example.demoapp02

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)


        val cardCliente = findViewById<LinearLayout>(R.id.cardClienteNuevo)
        val cardPagos = findViewById<LinearLayout>(R.id.cardPagos)
        val cardRecibos = findViewById<LinearLayout>(R.id.cardRecibos)
        val cardReportes = findViewById<LinearLayout>(R.id.cardReportes)


        cardCliente.setOnClickListener {
            Toast.makeText(this, "Abriendo registro de Cliente Nuevo", Toast.LENGTH_SHORT).show()
        }

        cardPagos.setOnClickListener {
            Toast.makeText(this, "Abriendo botón de Pagos", Toast.LENGTH_SHORT).show()
        }

        cardRecibos.setOnClickListener {
            Toast.makeText(this, "Consultando recibos históricos", Toast.LENGTH_SHORT).show()
        }

        cardReportes.setOnClickListener {
            Toast.makeText(this, "Generando reporte de ventas del día", Toast.LENGTH_SHORT).show()
        }
        val btnExit = findViewById<Button>(R.id.btnExit)


        btnExit.setOnClickListener {
            Toast.makeText(this, "Sesión cerrada correctamente", Toast.LENGTH_SHORT).show()


            val intent = android.content.Intent(this, MainActivity::class.java)
            startActivity(intent)


            finish()
        }
    }

}
