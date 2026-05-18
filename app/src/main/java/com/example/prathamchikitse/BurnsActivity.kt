package com.example.prathamchikitse

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class BurnsActivity : AppCompatActivity() {

    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_burns)

        tts = TextToSpeech(this) {
            if (it == TextToSpeech.SUCCESS) {
                tts.language = Locale.ENGLISH
            }
        }

        val speakBtn = findViewById<Button>(R.id.speakBtn)

        speakBtn.setOnClickListener {

            val text =
                "Burn First Aid. Move away from source of burn. Cool the burn with running water for ten to twenty minutes. Remove rings or tight items. Cover with clean cloth. Do not apply butter, toothpaste or ice."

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