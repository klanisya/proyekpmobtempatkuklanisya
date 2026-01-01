package com.klanisya.proyekpmobtempatku

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MapsActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_maps)

        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        // Ambil data dari DetailActivity
        val nama = intent.getStringExtra("nama") ?: "Lokasi Museum"
        val lat = intent.getDoubleExtra("lat", 0.0)
        val lng = intent.getDoubleExtra("lng", 0.0)
        val alamat = intent.getStringExtra("alamat") ?: ""

        val lokasi = LatLng(lat, lng)

        mMap.addMarker(
            MarkerOptions()
                .position(lokasi)
                .title(nama)
                .snippet(alamat)
        )

        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(lokasi, 15f))
    }
}
