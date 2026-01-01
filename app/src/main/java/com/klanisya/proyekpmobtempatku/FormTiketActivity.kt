package com.klanisya.proyekpmobtempatku

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar
import com.google.firebase.database.FirebaseDatabase


class FormTiketActivity : AppCompatActivity() {
    private lateinit var database: FirebaseDatabase


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.form_tiket)
        // Inisialisasi Firebase Database dengan URL Anda
        database =
            FirebaseDatabase.getInstance("https://proyekpmobtempatkufix-default-rtdb.asia-southeast1.firebasedatabase.app/")


        // ===== Inisialisasi View =====
        val actMuseum = findViewById<AutoCompleteTextView>(R.id.actMuseum)
        val etNama = findViewById<EditText>(R.id.etNama)
        val etTelepon = findViewById<EditText>(R.id.etTelepon)
        val etTanggal = findViewById<EditText>(R.id.etTanggal)
        val actJam = findViewById<AutoCompleteTextView>(R.id.actJamKunjungan)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        // ===== Disable input manual tanggal =====
        etTanggal.isFocusable = false
        etTanggal.isClickable = true

        // ===== Data Museum =====
        val listMuseum = arrayOf(
            "Museum Sonobudoyo",
            "Museum Benteng Vredeburg",
            "Museum Affandi",
            "Museum Batik Yogyakarta",
            "Museum Ullen Sentalu",
            "Museum Gunung Merapi",
            "De Mata Trick Eye Museum",
            "De Arca Museum",
            "Museum Dirgantara Mandala",
            "Museum UGM",
            "Museum Arsitektur Kagungan Dalem"
        )

        actMuseum.setAdapter(
            ArrayAdapter(
                this,
                android.R.layout.simple_dropdown_item_1line,
                listMuseum
            )
        )

        // ===== Date Picker =====
        etTanggal.setOnClickListener {
            val calendar = Calendar.getInstance()

            DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->
                    etTanggal.setText("$dayOfMonth/${month + 1}/$year")
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).apply {
                datePicker.minDate = System.currentTimeMillis()
                show()
            }
        }

        // ===== Jam Kunjungan =====
        actJam.setAdapter(
            ArrayAdapter(
                this,
                android.R.layout.simple_dropdown_item_1line,
                arrayOf(
                    "08.00 - 10.00",
                    "10.00 - 12.00",
                    "12.00 - 14.00",
                    "14.00 - 16.00"
                )
            )
        )

        // ===== Submit Form =====
        btnSubmit.setOnClickListener {
            // Ambil semua data dari input
            val museum = actMuseum.text.toString()
            val nama = etNama.text.toString()
            val telp = etTelepon.text.toString()
            val tanggal = etTanggal.text.toString()
            val jam = actJam.text.toString()

            // Validasi input (TIDAK BERUBAH)
            if (museum.isEmpty() || nama.isEmpty() || telp.isEmpty() || tanggal.isEmpty() || jam.isEmpty()) {
                Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // --- Logika Baru: Simpan ke Firebase ---
            val ref = database.getReference("tiket_terjual")
            val tiketId = ref.push().key
            val tiketData = hashMapOf(
                "id" to tiketId,
                "namaMuseum" to museum,
                "namaPembeli" to nama,
                "nomorTelepon" to telp,
                "tanggalKunjungan" to tanggal,
                "jamKunjungan" to jam,
                "waktuPembelian" to System.currentTimeMillis()
            )

            if (tiketId != null) {
                ref.child(tiketId).setValue(tiketData)
                    .addOnSuccessListener {
                        // JIKA SUKSES MENYIMPAN, JALANKAN KODE ANDA UNTUK PINDAH HALAMAN
                        Toast.makeText(this, "Berhasil membeli Tiket!", Toast.LENGTH_SHORT)
                            .show()

                        // Kode Intent Anda yang sudah ada, dipindahkan ke sini
                        val intent = Intent(this, TicketResultActivity::class.java)
                        intent.putExtra("museum", museum)
                        intent.putExtra("nama", nama)
                        intent.putExtra("telp", telp)
                        intent.putExtra("tanggal", tanggal)
                        intent.putExtra("jam", jam)
                        startActivity(intent)

                        // Tutup Form (Kode Anda yang sudah ada)
                        finish()
                    }
                    .addOnFailureListener {
                        // JIKA GAGAL MENYIMPAN, TAMPILKAN PESAN ERROR DAN JANGAN PINDAH HALAMAN
                        Toast.makeText(this, "GAGAL: ${it.message}", Toast.LENGTH_LONG).show()
                    }
            }
        }
    }
}