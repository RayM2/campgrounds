package com.example.campgroundexplorer

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {
    private lateinit var campgroundNameTV: TextView
    private lateinit var campgroundDescriptionTV: TextView
    private lateinit var campgroundLatLongTV: TextView
    private lateinit var campgroundImageIV: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Find the Views for the screen
        campgroundNameTV = findViewById(R.id.campgroundName)
        campgroundDescriptionTV = findViewById(R.id.campgroundDescription)
        campgroundLatLongTV = findViewById(R.id.campgroundLocation)
        campgroundImageIV = findViewById(R.id.campgroundImage)

        // Get the extra from the Intent
        val campground = intent.getSerializableExtra(CAMPGROUND_EXTRA) as? Campground

        // Set the name, description, and location information from the campground
        campground?.let {
            campgroundNameTV.text = it.name
            campgroundDescriptionTV.text = it.description
            campgroundLatLongTV.text = it.latLong

            // Load the image using Glide
            Glide.with(this)
                .load(it.imageUrl)
                .into(campgroundImageIV)
        }
    }
}
