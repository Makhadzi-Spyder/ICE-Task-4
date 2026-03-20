package com.example.inputoutput

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat.enableEdgeToEdge
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId", "UseSwitchCompatOrMaterialCode", "SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //get the button using the id we set on the user interface
         val btnClick = findViewById<Button>(R.id.btnClick)
         val nameTxt = findViewById<EditText>(R.id.nameTxt)
         val displayTxt = findViewById<TextView>(R.id.displayTxt)
         val zuluSwitch = findViewById<Switch>(R.id.zuluSwitch)

        var greeting: String
        var zulu: Boolean = zuluSwitch.isChecked
        var age: Int = 20

        //add code to the button that happens when it is clicked
        btnClick?.setOnClickListener {
            Toast.makeText(this@MainActivity,
                "Button clicked", Toast.LENGTH_LONG).show()

            displayTxt.text = "Welcome, ${nameTxt.text}!"

            if (zuluSwitch.isChecked) {
                greeting = "Sawubona, ${nameTxt.text}!"
            }else {
                //Easter egg for Sam
                if (nameTxt.text.toString() == "Sam") {
                    greeting = "Yo, ${nameTxt.text}!"

                } else {
                    greeting = "Greetings, ${nameTxt.text}!"
                }
                displayTxt.text = greeting
            }
        }

            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}