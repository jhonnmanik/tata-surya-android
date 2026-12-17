package com.jhon.tatasurya

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.jhon.tatasurya.databinding.ActivityMainBinding

/** Halaman utama: daftar benda langit. */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvBendaLangit.setHasFixedSize(true)
        binding.rvBendaLangit.layoutManager = LinearLayoutManager(this)
        binding.rvBendaLangit.adapter =
            ListBendaLangitAdapter(DataBendaLangit.daftar) { benda -> bukaDetail(benda) }
    }

    // Pindah ke halaman detail sambil membawa data item yang ditekan
    private fun bukaDetail(benda: BendaLangit) {
        val intentDetail = Intent(this, DetailActivity::class.java)
        intentDetail.putExtra(DetailActivity.EXTRA_BENDA, benda)
        startActivity(intentDetail)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.about_page) {
            startActivity(Intent(this, AboutActivity::class.java))
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
