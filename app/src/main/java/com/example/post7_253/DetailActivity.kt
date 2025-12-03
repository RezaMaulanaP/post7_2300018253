package com.example.post7_253

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.post7_253.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_BOOK = "extra_book"
    }

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Book Detail"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val book = intent.getParcelableExtra<Book>(EXTRA_BOOK)

        if (book != null) {
            binding.apply {
                tvDetailTitle.text = book.title
                tvDetailOriginalTitle.text = book.originalTitle
                tvDetailDate.text = book.releaseDate
                tvDetailDesc.text = book.description
                tvDetailPages.text = "Pages: ${book.pages}"

                Glide.with(this@DetailActivity)
                    .load(book.coverUrl)
                    .into(imgDetailCover)
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}