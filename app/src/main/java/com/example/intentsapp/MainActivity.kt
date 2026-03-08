package com.example.intentsapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextInput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextInput = findViewById(R.id.editTextInput)

        // Явный Intent → вторая Activity
        findViewById<Button>(R.id.buttonOpenSecond).setOnClickListener {
            val input = editTextInput.text.toString().trim()
            if (input.isEmpty()) {
                Toast.makeText(this, "Введите текст", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("EXTRA_TEXT", input)
            startActivity(intent)
        }

        // Неявный Intent → позвонить (ACTION_DIAL)
        findViewById<Button>(R.id.buttonCallFriend).setOnClickListener {
            val input = editTextInput.text.toString().trim()
            if (input.isEmpty()) {
                Toast.makeText(this, "Введите номер телефона", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            // Простая валидация: только цифры, +, пробелы, скобки, дефисы
            val phoneRegex = Regex("^[0-9+()\\-\\s]+$")
            if (!phoneRegex.matches(input)) {
                Toast.makeText(this, "Некорректный номер телефона", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:$input")
            startActivity(intent)
        }

        // Системный Intent → поделиться (ACTION_SEND)
        findViewById<Button>(R.id.buttonShareText).setOnClickListener {
            val input = editTextInput.text.toString().trim()
            if (input.isEmpty()) {
                Toast.makeText(this, "Введите текст для поделиться", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, input)
            }
            startActivity(Intent.createChooser(intent, "Поделиться через..."))
        }
    }
}