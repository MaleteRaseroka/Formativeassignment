package com.example.formativeassignment

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var txtTime: EditText
    lateinit var txtResult : TextView
    lateinit var btnSubmit: Button
    lateinit var btnReset: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        txtTime = findViewById(R.id.txtTime)
        btnSubmit = findViewById(R.id.btnSubmit)
        btnReset = findViewById(R.id.btnReset)
        txtResult = findViewById(R.id.txtResult)

        btnSubmit.setOnClickListener {
            val EnterTime = txtTime.text.toString().trim().lowercase()
            var result = ""

            //Check all fields present
            if (EnterTime == "morning") {
                result = "Send a 'Good morning' text to a family member"
            } else if (EnterTime == "mid morning") {
                result = "Reach out to colleague with a quick 'Thank you'"
            } else if (EnterTime == "aftermoon") {
                result = "Share a funny meme or interesting link ith a friend"
            } else if (EnterTime == "Afternoon snack time") {
                result = "send a quick thinking of you message"
            } else if (EnterTime == "dinner") {
                result = "CAll a friend or relative for a 5 minute catch up"
            } else if (EnterTime == "after dinner" || EnterTime == "night") {
                result = "Leave a thoughtful comment on a friends post"
            } else {
                result = "Try entering : morning,afternoon,dinner,etc"
            }
            txtResult.text = result
        }
        btnSubmit.setOnClickListener {
            txtTime.text.clear()
            txtResult.text = " "

        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}