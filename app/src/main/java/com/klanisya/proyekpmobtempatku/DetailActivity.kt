package com.klanisya.proyekpmobtempatku

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.klanisya.proyekpmobtempatku.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_MUSEUM = "extra_museum"
    }

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val museum = intent.getParcelableExtra<Museum>(EXTRA_MUSEUM)

        museum?.let { data ->
            supportActionBar?.title = data.nama
            supportActionBar?.setDisplayHomeAsUpEnabled(true)

            // Gambar museum
            binding.ivCoverDetail.load(data.gambarResId) {
                crossfade(true)
                placeholder(R.drawable.ic_launcher_background)
            }

            // Informasi museum
            binding.tvTitleDetail.text = data.nama
            binding.tvDescriptionDetail.text = data.deskripsi

            // Field tidak dipakai
            binding.tvOriginalTitleDetail.text = ""
            binding.tvReleaseDateDetail.visibility = View.GONE
            binding.tvPagesDetail.visibility = View.GONE

            // ================= BELI TIKET =================
            binding.btnBeliTiket.setOnClickListener {
                val intent = Intent(this, FormTiketActivity::class.java)
                intent.putExtra("nama_museum", data.nama)
                startActivity(intent)

                // 🔥 Tutup DetailActivity agar tidak balik ke sini
                finish()
            }

            // ================= LOKASI (MAPS) =================
            binding.btnLokasi.setOnClickListener {
                val intent = Intent(this, MapsActivity::class.java)
                intent.putExtra("nama", data.nama)
                intent.putExtra("lat", data.latitude)
                intent.putExtra("lng", data.longitude)
                intent.putExtra("alamat", data.alamat)
                startActivity(intent)
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
