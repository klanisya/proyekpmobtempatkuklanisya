package com.klanisya.proyekpmobtempatku

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MuseumAdapter(
    private val onItemClick: (Museum) -> Unit
) : RecyclerView.Adapter<MuseumAdapter.MuseumViewHolder>() {

    private val listMuseum = ArrayList<Museum>()

    fun setData(newList: List<Museum>) {
        listMuseum.clear()
        listMuseum.addAll(newList)
        notifyDataSetChanged()
    }

    inner class MuseumViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivGambar = itemView.findViewById<ImageView>(R.id.ivGambarMuseum)
        private val tvNama = itemView.findViewById<TextView>(R.id.tvNamaMuseum)
        private val tvDeskripsi = itemView.findViewById<TextView>(R.id.tvDeskripsiSingkat)

        fun bind(museum: Museum) {
            tvNama.text = museum.nama
            tvDeskripsi.text = museum.deskripsi
            ivGambar.setImageResource(museum.gambarResId)


            itemView.setOnClickListener {
                onItemClick(museum)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MuseumViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_museum, parent, false)
        return MuseumViewHolder(view)
    }

    override fun onBindViewHolder(holder: MuseumViewHolder, position: Int) {
        holder.bind(listMuseum[position])
    }

    override fun getItemCount(): Int = listMuseum.size
}
