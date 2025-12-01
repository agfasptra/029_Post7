package com.example.a029_post7


import Book
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.bumptech.glide.Glide
import com.example.a029_post7.databinding.ActivityDetailBinding


class DetailActivity : AppCompatActivity() {


    private lateinit var binding: ActivityDetailBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val data = intent.getParcelableExtra<Book>("BOOK_DATA")


        if (data != null) {
            binding.tvTitle.text = data.title
            binding.tvOriginal.text = data.originalTitle
            binding.tvDescription.text = data.description
            binding.tvPages.text = "Pages: ${data.pages}"
            binding.tvRelease.text = data.releaseDate



        }
    }
}