package com.example.a029_post7


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.a029_post7.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val adapter = BookAdapter(BookData.books)
        binding.recyclerView.adapter = adapter
    }
}