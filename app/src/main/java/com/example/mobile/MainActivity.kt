package com.example.mobile

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var editText: EditText
    private lateinit var button: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Инициализация view элементов
        button = findViewById(R.id.button)
        editText = findViewById(R.id.user_data)

        // Обработка полученного текста из второго экрана (если есть)
        if (intent.hasExtra("returned_text")) {
            val returnedText = intent.getStringExtra("returned_text")
            //userData.text = returnedText
            //userData.visibility = TextView.VISIBLE
        }

        // Обработка нажатия на кнопку
        button.setOnClickListener {
            val text = editText.text.toString()

            // Создаем Intent для открытия второго экрана
            val intent = Intent(this, MainActivity2::class.java)
            intent.putExtra("input_text", text)
            startActivity(intent)
        }
    }
}