package com.example.diegofernandezev2iot

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Registro_Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val etEmail = findViewById<EditText>(R.id.etRegisterEmail)
        val etPass = findViewById<EditText>(R.id.etRegisterPassword)
        val etConfirmPass = findViewById<EditText>(R.id.etConfirmPassword)
        val btnCreate = findViewById<Button>(R.id.btnCreateAccount)
        val btnGoToLogin = findViewById<Button>(R.id.btnGoToLogin)

        btnCreate.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val pass = etPass.text.toString().trim()
            val confirmPass = etConfirmPass.text.toString().trim()

            val titulo: String
            val mensaje: String

            if (email.isBlank() || pass.isBlank() || confirmPass.isBlank()) {
                titulo = "Error"
                mensaje = "Rellene todos los campos."
            } else if (pass != confirmPass) {
                titulo = "Error"
                mensaje = "Las contraseñas no coinciden."
            } else {
                titulo = "Perfecto"
                mensaje = "Usuario creado"
            }

            AlertDialog.Builder(this)
                .setTitle(titulo)
                .setMessage(mensaje)
                .setPositiveButton("OK", null)
                .show()
        }

        btnGoToLogin.setOnClickListener {
            finish()
        }
    }
}