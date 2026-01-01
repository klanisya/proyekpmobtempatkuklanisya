// File: LoginActivity.kt
package com.klanisya.proyekpmobtempatku

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.klanisya.proyekpmobtempatku.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ketika tombol login ditekan
        binding.btnLogin.setOnClickListener {
            login()
        }
    }

    private fun login() {
        val email = binding.etemail.text.toString()
        val password = binding.etpassword.text.toString()

        // Kata kunci khusus
        val validEmail = "tempatku@gmail.com"
        val validPassword = "nindaklanisya"

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Email dan password tidak boleh kosong!", Toast.LENGTH_SHORT).show()
        }
        else if (email == validEmail && password == validPassword) {

            // Login berhasil
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()

        }
        else {
            Toast.makeText(this, "Email atau password salah!", Toast.LENGTH_SHORT).show()
        }
    }
}
