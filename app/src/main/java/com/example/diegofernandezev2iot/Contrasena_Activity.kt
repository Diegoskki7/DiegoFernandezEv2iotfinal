package com.example.diegofernandezev2iot

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
class Contrasena_Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contrasena)

        val etEmail = findViewById<EditText>(R.id.etRecoverEmail)
        val btnSendLink = findViewById<Button>(R.id.btnSendLink)
        val btnBackToLogin = findViewById<Button>(R.id.btnBackToLogin)

        btnSendLink.setOnClickListener {
            val email = etEmail.text.toString().trim()

            val titulo: String
            val mensaje: String

            if (email.isNotBlank()) {
                titulo = "Correo Enviado"
                mensaje = "Por favor, revise su correo electrónico."
            } else {
                titulo = "Error"
                mensaje = "Debe ingresar un correo."
            }

            AlertDialog.Builder(this)
                .setTitle(titulo)
                .setMessage(mensaje)
                .setPositiveButton("OK", null)
                .show()
        }

        btnBackToLogin.setOnClickListener {
            finish()
        }
    }
}
