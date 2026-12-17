package com.jhon.tatasurya

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.jhon.tatasurya.databinding.ActivityAboutBinding

/** Halaman about: foto, nama, dan email diatur di activity_about.xml. */
class AboutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityAboutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }
}
