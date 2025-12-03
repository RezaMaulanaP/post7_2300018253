package com.example.post7_253

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.post7_253.databinding.ItemBookBinding

class ListBookAdapter(private val listBook: List<Book>) : RecyclerView.Adapter<ListBookAdapter.ListViewHolder>() {

    private lateinit var onItemClickCallback: OnItemClickCallback

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    class ListViewHolder(var binding: ItemBookBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val binding = ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ListViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val (title, _, releaseDate, _, _, coverUrl) = listBook[position]

        holder.binding.tvItemTitle.text = title
        holder.binding.tvItemDate.text = releaseDate

        Glide.with(holder.itemView.context)
            .load(coverUrl)
            .into(holder.binding.imgItemCover)

        holder.itemView.setOnClickListener {
            onItemClickCallback.onItemClicked(listBook[holder.adapterPosition])
        }
    }

    override fun getItemCount(): Int = listBook.size

    interface OnItemClickCallback {
        fun onItemClicked(data: Book)
    }
}