package com.example.voroshilov_v_11

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etLogin = findViewById<EditText>(R.id.etLogin)
        val btnAuthorize = findViewById<Button>(R.id.btnAuthorize)
        val dbHelper = DatabaseHelper(this)

        btnAuthorize.setOnClickListener {
            val username = etLogin.text.toString().trim()

            if (username.isNotEmpty()) {
                // Запись пользователя и лимита минут в БД
                dbHelper.saveUserData(username, 282)

                // Переход на главный экран
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Пожалуйста, введите логин", Toast.LENGTH_SHORT).show()
            }
        }
    }
}