package com.example.voroshilov_v_11

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val tvOutMinutes = findViewById<TextView>(R.id.tvOutMinutes)
        val ivSettings = findViewById<ImageView>(R.id.ivSettings)
        val ivLogout = findViewById<ImageView>(R.id.ivLogout)
        val btnCall = findViewById<Button>(R.id.btnCall)

        val dbHelper = DatabaseHelper(this)

        // Загрузка сохранённого профиля
        val userData = dbHelper.getUserData()
        if (userData != null) {
            val (username, minutes) = userData
            tvWelcome.text = "Добрый день, $username!"
            tvOutMinutes.text = "$minutes мин."
        }

        // Переход в Настройки
        ivSettings.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }

        // Выход назад на экран авторизации
        ivLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Интент вызова (ACTION_DIAL)
        btnCall.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:+79016714574")
            }
            startActivity(intent)
        }
    }
}