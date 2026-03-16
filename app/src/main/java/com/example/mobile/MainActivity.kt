package com.example.mobile

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var editTextName: EditText
    private lateinit var editTextSurname: EditText
    private lateinit var buttonNext: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextName = findViewById(R.id.edit_text_name)
        editTextSurname = findViewById(R.id.edit_text_surname)
        buttonNext = findViewById(R.id.button_next)

        buttonNext.setOnClickListener {
            val name = editTextName.text.toString()
            val surname = editTextSurname.text.toString()

            if (name.isNotEmpty() && surname.isNotEmpty()) {
                val intent = Intent(this, MainActivity2::class.java)
                intent.putExtra("user_name", name)
                intent.putExtra("user_surname", surname)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Введите имя и фамилию", Toast.LENGTH_SHORT).show()
            }
        }
    }
}