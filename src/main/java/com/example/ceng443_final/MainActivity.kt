package com.example.ceng443_final

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1 saniye sonra RegistrationActivity'e geç
        window.decorView.postDelayed({
            startActivity(
                Intent(this, RegistrationActivity::class.java)
            )
            finish()
        }, 1000)
    }
}
