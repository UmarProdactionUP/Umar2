package com.example.umar2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView = findViewById<TextView>(R.id.textView)
        val btnRandom = findViewById<Button>(R.id.btnRandom)
        val phrases = resources.getStringArray(R.array.phrases_array)

        btnRandom.setOnClickListener {
            val randomPhrase = phrases.random()
            textView.text = randomPhrase
        }
    }
}
