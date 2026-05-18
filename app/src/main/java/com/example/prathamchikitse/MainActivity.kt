package com.example.prathamchikitse

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val cprBtn = findViewById<Button>(R.id.cprBtn)
        val burnsBtn = findViewById<Button>(R.id.burnsBtn)
        val bleedingBtn = findViewById<Button>(R.id.bleedingBtn)
        val poisoningBtn = findViewById<Button>(R.id.poisoningBtn)
        val contactsBtn = findViewById<Button>(R.id.contactsBtn)
        val sosBtn = findViewById<Button>(R.id.sosBtn)

        // New buttons
        val snakeBtn = findViewById<Button>(R.id.btnSnake)
        val heartBtn = findViewById<Button>(R.id.btnHeart)
        val fractureBtn = findViewById<Button>(R.id.btnFracture)

        cprBtn.setOnClickListener {
            startActivity(Intent(this, CPRActivity::class.java))
        }

        burnsBtn.setOnClickListener {
            startActivity(Intent(this, BurnsActivity::class.java))
        }

        bleedingBtn.setOnClickListener {
            startActivity(Intent(this, BleedingActivity::class.java))
        }

        poisoningBtn.setOnClickListener {
            startActivity(Intent(this, PoisoningActivity::class.java))
        }

        contactsBtn.setOnClickListener {
            startActivity(Intent(this, ContactsActivity::class.java))
        }

        snakeBtn.setOnClickListener {
            startActivity(Intent(this, SnakeBiteActivity::class.java))
        }

        heartBtn.setOnClickListener {
            startActivity(Intent(this, HeartAttackActivity::class.java))
        }

        fractureBtn.setOnClickListener {
            startActivity(Intent(this, FractureActivity::class.java))
        }

        sosBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:108")
            startActivity(intent)
        }
    }
}