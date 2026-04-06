package com.example.androidcopydy

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.viewpager2.widget.ViewPager2

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val viewPager = findViewById<ViewPager2>(R.id.viewPager)
        // 设置滑动方向为竖直
        viewPager.orientation = ViewPager2.ORIENTATION_VERTICAL
        // 设置适配器
        viewPager.adapter = VideoPagerAdapter(this)
    }
}