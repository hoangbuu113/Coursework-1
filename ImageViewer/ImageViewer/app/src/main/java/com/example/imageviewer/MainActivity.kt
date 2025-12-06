package com.example.imageviewer

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private val imageList = arrayOf(
        R.drawable.car1,
        R.drawable.car2,
        R.drawable.car3
    )
    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imageView = findViewById(R.id.imageView)
        val btnPrev = findViewById<Button>(R.id.btnPrev)
        val btnNext = findViewById<Button>(R.id.btnNext)

        imageView.setImageResource(imageList[currentIndex])

        btnPrev.setOnClickListener {
            currentIndex = if (currentIndex - 1 < 0) imageList.size - 1 else currentIndex - 1
            imageView.setImageResource(imageList[currentIndex])
        }

        btnNext.setOnClickListener {
            currentIndex = (currentIndex + 1) % imageList.size
            imageView.setImageResource(imageList[currentIndex])
        }
    }
}
