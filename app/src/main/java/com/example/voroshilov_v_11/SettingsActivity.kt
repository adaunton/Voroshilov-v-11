package com.example.voroshilov_v_11

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val ivBack = findViewById<ImageView>(R.id.ivBack)
        val switchIncoming = findViewById<SwitchCompat>(R.id.switchIncoming)
        val switchDnd = findViewById<SwitchCompat>(R.id.switchDnd)
        val switchAutoRenew = findViewById<SwitchCompat>(R.id.switchAutoRenew)
        val btnReset = findViewById<Button>(R.id.btnReset)

        // Возврат на предыдущий экран
        ivBack.setOnClickListener {
            finish()
        }

        // Логика переключателей
        switchIncoming.setOnCheckedChangeListener { _, isChecked ->
            val msg = if (isChecked) "Входящие звонки разрешены" else "Входящие звонки заблокированы"
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }

        switchDnd.setOnCheckedChangeListener { _, isChecked ->
            val msg = if (isChecked) "Режим 'Не беспокоить' включен" else "Режим 'Не беспокоить' выключен"
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }

        switchAutoRenew.setOnCheckedChangeListener { _, isChecked ->
            val msg = if (isChecked) "Автопродление включено" else "Автопродление выключено"
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }

        // Сброс всех свитчей
        btnReset.setOnClickListener {
            switchIncoming.isChecked = false
            switchDnd.isChecked = false
            switchAutoRenew.isChecked = false
            Toast.makeText(this, "Настройки сброшены", Toast.LENGTH_SHORT).show()
        }
    }
}