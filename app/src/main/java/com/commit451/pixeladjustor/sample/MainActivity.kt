package com.commit451.pixeladjustor.sample

import android.graphics.BitmapFactory
import android.graphics.Color
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView

import com.commit451.pixeladjuster.PixelAdjuster

import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textKotlin = findViewById<TextView>(R.id.textKotlin)
        val imageKotlin = findViewById<ImageView>(R.id.imageKotlin)
        val textNdk = findViewById<TextView>(R.id.textNdk)
        val imageNdk = findViewById<ImageView>(R.id.imageNdk)

        val opts = BitmapFactory.Options()
        opts.inMutable = true
        val image = BitmapFactory.decodeResource(resources, R.drawable.horizon, opts)

        var startTime = System.currentTimeMillis()
        KotlinPixelAdjuster.adjustColor(image, Color.WHITE, Color.MAGENTA)

        textKotlin.text = "Kotlin Time taken: ${(System.currentTimeMillis() - startTime)} ms"
        imageKotlin.setImageBitmap(image)

        val image2 = BitmapFactory.decodeResource(resources, R.drawable.horizon, opts)

        startTime = System.currentTimeMillis()
        PixelAdjuster.adjustColor(image2, Color.WHITE, Color.MAGENTA)
        textNdk.text = "NDK Time taken: ${(System.currentTimeMillis() - startTime)} ms"
        imageNdk.setImageBitmap(image2)
    }


}
