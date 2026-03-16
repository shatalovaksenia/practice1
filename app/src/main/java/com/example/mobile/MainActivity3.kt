package com.example.mobile

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity3 : AppCompatActivity() {

    private lateinit var editTextDay: EditText
    private lateinit var editTextTime: EditText
    private lateinit var editTextComment: EditText
    private lateinit var btnOk: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main3)

        editTextDay = findViewById(R.id.edit_text_day)
        editTextTime = findViewById(R.id.edit_text_time)
        editTextComment = findViewById(R.id.edit_text_comment)
        btnOk = findViewById(R.id.btn_ok)

        btnOk.setOnClickListener {
            val day = editTextDay.text.toString().trim()
            val time = editTextTime.text.toString().trim()
            val comment = editTextComment.text.toString().trim()

            if (day.isNotEmpty() && time.isNotEmpty()) {
                val resultIntent = Intent()
                resultIntent.putExtra("day", day)
                resultIntent.putExtra("time", time)
                resultIntent.putExtra("comment", if (comment.isEmpty()) "Без комментария" else comment)

                setResult(RESULT_OK, resultIntent)
                Toast.makeText(this, "Время занятия успешно передано", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Заполните день и время", Toast.LENGTH_SHORT).show()
            }
        }
    }
}