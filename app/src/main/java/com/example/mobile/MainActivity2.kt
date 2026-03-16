package com.example.mobile

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity2 : AppCompatActivity() {

    private lateinit var tvName: TextView
    private lateinit var tvSurname: TextView
    private lateinit var tvSubject: TextView
    private lateinit var btnEnterInfo: Button
    private lateinit var btnGoToThird: Button

    companion object {
        private const val REQUEST_CODE_THIRD_ACTIVITY = 1
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        tvName = findViewById(R.id.tv_name)
        tvSurname = findViewById(R.id.tv_surname)
        tvSubject = findViewById(R.id.tv_subject)
        btnEnterInfo = findViewById(R.id.btn_enter_info)
        btnGoToThird = findViewById(R.id.btn_go_to_third)

        // Получаем данные из первой активности
        val name = intent.getStringExtra("user_name") ?: ""
        val surname = intent.getStringExtra("user_surname") ?: ""

        tvName.text = "Имя: $name"
        tvSurname.text = "Фамилия: $surname"

        // Кнопка для перехода в третью активность
        btnEnterInfo.setOnClickListener {
            val intent = Intent(this, MainActivity3::class.java)
            startActivityForResult(intent, REQUEST_CODE_THIRD_ACTIVITY)
        }

        // Дополнительная кнопка (можно оставить или удалить)
        btnGoToThird.setOnClickListener {
            Toast.makeText(this, "Используйте кнопку 'Ввести информацию'", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == REQUEST_CODE_THIRD_ACTIVITY && resultCode == RESULT_OK) {
            val day = data?.getStringExtra("day") ?: ""
            val time = data?.getStringExtra("time") ?: ""
            val comment = data?.getStringExtra("comment") ?: ""

            tvSubject.text = "Доп. занятие: $day в $time\nКомментарий: $comment"
            Toast.makeText(this, "Время занятия успешно передано", Toast.LENGTH_LONG).show()
        }
    }
}