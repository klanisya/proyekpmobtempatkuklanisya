package com.klanisya.proyekpmobtempatku

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.zxing.BarcodeFormat
import com.google.zxing.MultiFormatWriter
import com.google.zxing.common.BitMatrix

class TicketResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ticket_result)

        val tvMuseum = findViewById<TextView>(R.id.tvMuseum)
        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvTelp = findViewById<TextView>(R.id.tvTelp)
        val tvTanggal = findViewById<TextView>(R.id.tvTanggal)
        val tvJam = findViewById<TextView>(R.id.tvJam)
        val imgQrCode = findViewById<ImageView>(R.id.imgQrCode)
        val btnSelesai = findViewById<Button>(R.id.btnSelesai)

        val museum = intent.getStringExtra("museum") ?: "-"
        val nama = intent.getStringExtra("nama") ?: "-"
        val telp = intent.getStringExtra("telp") ?: "-"
        val tanggal = intent.getStringExtra("tanggal") ?: "-"
        val jam = intent.getStringExtra("jam") ?: "-"

        tvMuseum.text = museum
        tvNama.text = nama
        tvTelp.text = telp
        tvTanggal.text = tanggal
        tvJam.text = jam

        // Simpan tiket
        getSharedPreferences("tiket_pref", MODE_PRIVATE)
            .edit()
            .putString("museum", museum)
            .putString("nama", nama)
            .putString("telp", telp)
            .putString("tanggal", tanggal)
            .putString("jam", jam)
            .apply()

        val dataQr = """
KODE:TKT-${System.currentTimeMillis()}
MUSEUM:$museum
NAMA:$nama
TELP:$telp
TANGGAL:$tanggal
JAM:$jam
""".trimIndent()

        imgQrCode.setImageBitmap(generateQrCode(dataQr))

        btnSelesai.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }

    private fun generateQrCode(text: String): Bitmap {
        val size = 400
        val matrix = MultiFormatWriter()
            .encode(text, BarcodeFormat.QR_CODE, size, size)

        val bitmap = Bitmap.createBitmap(size, size, Bitmap.Config.RGB_565)
        for (x in 0 until size) {
            for (y in 0 until size) {
                bitmap.setPixel(x, y, if (matrix[x, y]) Color.BLACK else Color.WHITE)
            }
        }
        return bitmap
    }
}
