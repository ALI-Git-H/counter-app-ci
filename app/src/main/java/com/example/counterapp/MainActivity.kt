package com.example.counterapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val counter = Counter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val countText = findViewById<TextView>(R.id.countText)

        fun render() {
            countText.text = counter.value.toString()
        }

        findViewById<Button>(R.id.incrementButton).setOnClickListener {
            counter.increment()
            render()
        }
        findViewById<Button>(R.id.decrementButton).setOnClickListener {
            counter.decrement()
            render()
        }
        findViewById<Button>(R.id.resetButton).setOnClickListener {
            counter.reset()
            render()
        }

        render()
    }
}
