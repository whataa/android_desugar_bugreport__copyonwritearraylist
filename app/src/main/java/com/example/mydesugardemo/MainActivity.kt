package com.example.mydesugardemo

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val text = TextView(this).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT,
            )
            text = "Hello, world"
            textSize = 16f
        }
        setContentView(text)
        MyDemo.test()
    }
}