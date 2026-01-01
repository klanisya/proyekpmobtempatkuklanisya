package com.klanisya.proyekpmobtempatku

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.klanisya.proyekpmobtempatku.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var museumAdapter: MuseumAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.progressBar.visibility = View.GONE
        binding.toolbar.title = "Daftar Museum Yogyakarta"

        setupRecyclerView()
        loadMuseumData()
        setupLihatTiketButton() // 🔥 TAMBAHAN
    }

    private fun setupRecyclerView() {
        museumAdapter = MuseumAdapter { museumYangDiklik ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra(DetailActivity.EXTRA_MUSEUM, museumYangDiklik)
            startActivity(intent)
        }

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = museumAdapter
        }
    }

    // 🔥 HANDLE BUTTON "LIHAT TIKET SAYA"
    private fun setupLihatTiketButton() {
        binding.btnLihatTiket.setOnClickListener {
            val prefs = getSharedPreferences("tiket_pref", MODE_PRIVATE)
            val museum = prefs.getString("museum", null)

            if (museum == null) {
                Toast.makeText(
                    this,
                    "Belum ada tiket yang dipesan",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val intent = Intent(this, TicketResultActivity::class.java)
                intent.putExtra("museum", museum)
                intent.putExtra("nama", prefs.getString("nama", ""))
                intent.putExtra("telp", prefs.getString("telp", ""))
                intent.putExtra("tanggal", prefs.getString("tanggal", ""))
                intent.putExtra("jam", prefs.getString("jam", ""))
                startActivity(intent)
            }
        }
    }

    private fun loadMuseumData() {
        val daftarMuseum = listOf(

            Museum(
                "Museum Sonobudoyo",
                "Museum sejarah dan kebudayaan Jawa dengan koleksi lengkap.Museum Sonobudoyo adalah museum sejarah dan kebudayaan Jawa terlengkap kedua setelah Museum Nasional di Jakarta. Koleksinya mencakup ribuan benda bersejarah mulai dari keramik, senjata kuno, wayang, topeng, hingga artefak dari zaman prasejarah. Terletak di jantung kota Yogyakarta, museum ini menjadi jendela utama untuk memahami kekayaan peradaban dan seni budaya Jawa.",
                R.drawable.sonobudoyo,
                -7.8014,
                110.3648,
                "Jl. Pangurakan No.6, Yogyakarta"
            ),

            Museum(
                "Museum Benteng Vredeburg",
                "Berdiri kokoh di ujung Jalan Malioboro, Benteng Vredeburg adalah saksi bisu perjuangan kemerdekaan Indonesia di Yogyakarta. Awalnya dibangun oleh Belanda sebagai benteng pertahanan, kini Vredeburg menjadi museum yang menampilkan diorama-diorama menakjubkan yang menceritakan kronologi perjuangan bangsa. Pengunjung dapat berjalan melintasi sejarah dan merasakan semangat para pahlawan.",
                R.drawable.national,
                -7.8004,
                110.3667,
                "Jl. Margo Mulyo No.6, Yogyakarta"
            ),

            Museum(
                "Museum Affandi",
                "Terletak di tepi Sungai Gajah Wong, museum ini dulunya adalah rumah dan studio dari maestro lukis ekspresionis Indonesia, Affandi. Selain memamerkan ratusan lukisan karya Affandi, museum ini juga menyimpan koleksi mobil kesayangannya dan karya seni dari seniman lain. Desain arsitektur bangunannya yang unik, menyerupai daun pisang, menjadikan museum ini sebuah karya seni tersendiri.",
                R.drawable.affandi,
                -7.7829,
                110.3964,
                "Jl. Laksda Adisucipto No.167, Yogyakarta"
            ),

            Museum(
                "Museum Batik Yogyakarta",
                "Sebuah surga bagi pecinta batik, museum ini didirikan untuk melestarikan dan memperkenalkan seni batik sebagai warisan budaya adiluhung. Koleksinya mencakup lebih dari 1.200 jenis batik, mulai dari gaya klasik Keraton hingga gaya kontemporer. Pengunjung tidak hanya dapat melihat kain-kain indah, tetapi juga belajar langsung proses membatik dari para ahlinya.",
                R.drawable.batik,
                -7.7971,
                110.3659,
                "Jl. Dr. Sutomo No.13A, Yogyakarta"
            ),

            Museum(
                "Museum Ullen Sentalu",
                "Tersembunyi di kawasan sejuk Kaliurang, Ullen Sentalu adalah museum seni dan budaya Jawa yang menawarkan pengalaman berbeda. Dengan tur yang terpandu secara profesional, pengunjung diajak menyelami kehidupan para bangsawan Mataram melalui koleksi lukisan, foto, arsip, dan syair. Arsitekturnya yang menyatu dengan alam menciptakan suasana magis dan misterius.",
                R.drawable.ullensentalu,
                -7.7500,
                110.4146,
                "Jl. Boyong KM 25, Sleman"
            ),

            Museum(
                "Museum Gunungapi Merapi",
                "Berlokasi di lereng Gunung Merapi, museum ini adalah pusat informasi kegunungapian yang modern dan edukatif. Pengunjung dapat mempelajari seluk-beluk gunung berapi melalui simulasi gempa, pemutaran film letusan, dan diorama proses terbentuknya Merapi. Museum ini menjadi pengingat akan kekuatan alam sekaligus kegigihan masyarakat yang hidup berdampingan dengannya.",
                R.drawable.merapi,
                -7.6169,
                110.4247,
                "Jl. Boyong, Sleman"
            ),

            Museum(
                "De Mata Trick Eye Museum",
                "Tempat di mana imajinasi menjadi nyata! De Mata adalah museum ilusi optik 3D yang menawarkan ratusan latar belakang gambar menakjubkan untuk berfoto. Mulai dari petualangan alam liar, dunia fantasi, hingga berpose bersama tokoh terkenal, museum ini mengajak pengunjung untuk menjadi bagian dari karya seni. Ini adalah destinasi sempurna untuk bersenang-senang bersama keluarga dan teman.",
                R.drawable.demata,
                -7.8185,
                110.3706,
                "XT Square, Jl. Veteran, Yogyakarta"
            ),

            Museum(
                "De Arca Museum",
                "Berada di satu lokasi dengan De Mata, De Arca adalah museum patung lilin pertama dan terbesar di Indonesia. Di sini, pengunjung dapat bertemu dan berfoto langsung dengan patung lilin seukuran asli dari tokoh-tokoh dunia, mulai dari pahlawan nasional, presiden, atlet, hingga selebriti Hollywood. Setiap patung dibuat dengan detail yang luar biasa, memberikan pengalaman yang sangat realistis.",
                R.drawable.dearca,
                -7.8186,
                110.3708,
                "XT Square, Jl. Veteran, Yogyakarta"
            ),

            Museum(
                "Museum Dirgantara Mandala",
                "Museum Pusat TNI AU \"Dirgantara Mandala\" adalah museum kedirgantaraan terbesar di Asia Tenggara. Terletak di Pangkalan Udara Adisutjipto, museum ini memamerkan puluhan pesawat tempur, helikopter, dan pesawat angkut yang pernah berjasa dalam sejarah Angkatan Udara Indonesia. Pengunjung dapat melihat dari dekat pesawat-pesawat legendaris dan belajar tentang sejarah penerbangan bangsa.",
                R.drawable.dirgantara,
                -7.7819,
                110.4103,
                "Jl. Laksda Adisucipto, Yogyakarta"
            ),

            Museum(
                "Museum UGM",
                "Berada di dalam lingkungan Universitas Gadjah Mada, museum ini didedikasikan untuk menyimpan jejak sejarah dan pencapaian salah satu universitas tertua di Indonesia. Koleksinya mencakup foto, dokumen, dan benda-benda bersejarah yang menceritakan peran UGM dalam dunia pendidikan dan perjuangan bangsa. Museum ini adalah sumber inspirasi bagi dunia akademik dan generasi muda.",
                R.drawable.ugm,
                -7.7707,
                110.3777,
                "Bulaksumur, Yogyakarta"
            ),

            Museum(
                "Museum Arsitektur Kagungan Dalem",
                "Museum unik ini bertempat di bekas kediaman seorang arsitek Keraton Yogyakarta. Koleksinya berfokus pada arsitektur tradisional Jawa, khususnya bangunan Keraton dan sekitarnya. Pengunjung dapat melihat maket, gambar teknis, dan peralatan pertukangan kuno yang digunakan untuk membangun mahakarya arsitektur Jawa. Ini adalah tempat yang wajib dikunjungi bagi mereka yang tertarik pada desain dan filosofi bangunan Jawa.",
                R.drawable.kagungandalem,
                -7.8050,
                110.3644,
                "Kompleks Keraton Yogyakarta"
            )
        )

        museumAdapter.setData(daftarMuseum)
    }
}
