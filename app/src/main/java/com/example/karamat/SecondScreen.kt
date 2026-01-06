package com.example.karamat

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class SecondScreen : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.secondscreen)


        val loginText: TextView = findViewById(R.id.text)

        loginText.setOnClickListener {
            val intent = Intent(this, FirstScreen::class.java)
            startActivity(intent)
        }
        val name = findViewById<TextInputEditText>(R.id.name)
        val email = findViewById<TextInputEditText>(R.id.email)
        val password = findViewById<TextInputEditText>(R.id.password)
        val confirmpassword = findViewById<TextInputEditText>(R.id.confirmpassword)
        val signupButton = findViewById<Button>(R.id.button)

        signupButton.setOnClickListener {
            val nameText = name.text.toString().trim()
            val emailText = email.text.toString().trim()
            val passwordText = password.text.toString().trim()
            val confirmpasswordText = confirmpassword.text.toString().trim()

            if (nameText .isEmpty() || emailText.isEmpty() || passwordText.isEmpty() || confirmpasswordText.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please fill all details",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val intent = Intent(this, ThirdScreen::class.java)
                startActivity(intent)
            }
        }
    }
}
