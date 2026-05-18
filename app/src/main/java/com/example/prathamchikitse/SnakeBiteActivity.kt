package com.example.prathamchikitse

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class SnakeBiteActivity : AppCompatActivity() {

    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_snakebite)

        tts = TextToSpeech(this) {
            if (it == TextToSpeech.SUCCESS) {
                tts.language = Locale.ENGLISH
            }
        }

        val speakBtn = findViewById<Button>(R.id.speakBtn)

        speakBtn.setOnClickListener {

            val text =
                "Snake bite first aid. Keep the person calm. Keep the affected limb still. Do not cut the wound or suck venom. Seek medical help immediately."

            tts.speak(
                text,
                TextToSpeech.QUEUE_FLUSH,
                null,
                null
            )
        }
    }

    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }
}