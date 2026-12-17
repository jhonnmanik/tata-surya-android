package com.jhon.tatasurya

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import com.jhon.tatasurya.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private var benda: BendaLangit? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        benda = IntentCompat.getParcelableExtra(intent, EXTRA_BENDA, BendaLangit::class.java)

        val data = benda
        if (data == null) {
            finish()
            return
        }
        tampilkan(data)
    }

    private fun tampilkan(data: BendaLangit) {
        title = data.nama
        binding.ivDetailPhoto.setImageResource(data.gambar)
        binding.ivDetailPhoto.contentDescription = getString(R.string.gambar_benda, data.nama)
        binding.tvDetailName.text = data.nama
        binding.tvDetailType.text = data.jenis
        binding.tvDetailSummary.text = data.ringkasan
        binding.tvDetailDiameter.text = data.diameter
        binding.tvDetailDistance.text = data.jarak
        binding.tvDetailOrbit.text = data.revolusi
        binding.tvDetailDescription.text = data.deskripsi
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_detail, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.action_share) {
            benda?.let { bagikan(it) }
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    private fun bagikan(data: BendaLangit) {
        val intentShare = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, data.nama)
            putExtra(Intent.EXTRA_TEXT, "${data.nama} (${data.jenis})\n\n${data.deskripsi}")
        }
        startActivity(Intent.createChooser(intentShare, getString(R.string.share)))
    }

    companion object {
        const val EXTRA_BENDA = "extra_benda"
    }
}