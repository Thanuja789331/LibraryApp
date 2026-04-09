package com.example.mypicturesproject.data

import android.content.Context
import com.example.mypicturesproject.model.Picture
import com.example.mypicturesproject.R
import com.google.gson.Gson

class Datasource {
    fun loadPictures(context: Context, filename: String): List<Picture> {
        val jsonString =
            context.assets.open(filename).bufferedReader().use { it.readText() }
        val gson = Gson()

        val bookListResponse = gson.fromJson(jsonString, BookListJson::class.java)

        return bookListResponse.books.map { bookJson ->
            val imageName = bookJson.cover.substringBeforeLast('.')
            val imageResId = context.resources.getIdentifier(imageName,
                "drawable", context.packageName)
            
            Picture(
                title = bookJson.title,
                author = bookJson.author,
                isbn = bookJson.isbn,
                description = bookJson.description,
                image = imageResId
            )
        }
    }

    private data class BookListJson(
        val books: List<BookJson>
    )

    private data class BookJson(
        val title: String,
        val author: String,
        val isbn: String,
        val description: String,
        val cover: String
    )
}
