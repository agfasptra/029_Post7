package com.example.a029_post7


import Book
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.a029_post7.databinding.ItemBookBinding


class BookAdapter(private val list: List<Book>) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {


    inner class ViewHolder(val binding: ItemBookBinding) : RecyclerView.ViewHolder(binding.root)


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }


    override fun getItemCount() = list.size


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]


        holder.binding.tvTitle.text = item.title
        holder.binding.tvRelease.text = item.releaseDate


        Glide.with(holder.itemView.context)
            .load(item.cover)
            .into(holder.binding.imgCover)


        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailActivity::class.java)
            intent.putExtra("BOOK_DATA", item)
            holder.itemView.context.startActivity(intent)
        }
    }
}