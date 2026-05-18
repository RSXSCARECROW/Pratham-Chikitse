package com.example.prathamchikitse

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class BleedingActivity : AppCompatActivity() {

    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bleeding)

        tts = TextToSpeech(this) {
            if (it == TextToSpeech.SUCCESS) {
                tts.language = Locale.ENGLISH
            }
        }

        val speakBtn = findViewById<Button>(R.id.speakBtn)

        speakBtn.setOnClickListener {

            val text =
                "Bleeding first aid. Apply direct pressure using a clean cloth. Raise the injured area if possible. Keep pressure constant. Seek emergency help if bleeding is severe."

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