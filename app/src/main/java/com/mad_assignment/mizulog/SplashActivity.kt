package com.mad_assignment.mizulog

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        setUpEdgeToEdge(findViewById(R.id.main), hasAppBar = false)

        findViewById<View>(R.id.ivDrops).bob()
        findViewById<View>(R.id.ivWaves).fadeUp()
        findViewById<View>(R.id.main).fadeUp(100)

        val btnGetStarted: Button = findViewById(R.id.btnGetStarted)
        btnGetStarted.setOnClickListener {
            startActivity(Intent(this, PersonalInfoActivity::class.java))
        }
    }
}
