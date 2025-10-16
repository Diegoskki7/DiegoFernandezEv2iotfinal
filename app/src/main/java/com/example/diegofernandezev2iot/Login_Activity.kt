package com.example.diegofernandezev2iot

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
class Login_Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRecover = findViewById<Button>(R.id.btnRecover)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val pass = etPassword.text.toString().trim()

            val titulo: String
            val mensaje: String


            if (email.isNotBlank() && pass.isNotBlank()) {
                titulo = "Perfecto"
                mensaje = "Correcto inicio de sesion."

            } else {
                titulo = "faltan datos"
                mensaje = "Por favor, complete el correo y la contraseña."
            }

            AlertDialog.Builder(this)
                .setTitle(titulo)
                .setMessage(mensaje)
                .setPositiveButton("OK", null)
                .show()
        }

        btnRecover.setOnClickListener {
            startActivity(Intent(this, Contrasena_Activity::class.java))
        }

        btnRegister.setOnClickListener {
            startActivity(Intent(this, Registro_Activity::class.java))
        }
    }
}
