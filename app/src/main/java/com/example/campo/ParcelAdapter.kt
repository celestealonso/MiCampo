package com.example.campo

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import android.content.Intent

class ParcelAdapter(private val parcels: List<Parcel>) :
    RecyclerView.Adapter<ParcelAdapter.ParcelViewHolder>() {

    class ParcelViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvParcelName)
        val tvCrop: TextView = view.findViewById(R.id.tvCropType)
        val tvState: TextView = view.findViewById(R.id.tvState)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ParcelViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_parcel, parent, false)
        return ParcelViewHolder(view)
    }

    override fun onBindViewHolder(holder: ParcelViewHolder, position: Int) {
        val parcel = parcels[position]
        holder.tvName.text = parcel.name
        holder.tvCrop.text = "Cultivo: ${parcel.crop}"
        holder.tvState.text = "Estado: ${parcel.state}"

        // Dynamic coloring based on state
        when (parcel.state.lowercase()) {
            "urgente" -> holder.tvState.setTextColor(Color.RED)
            "medio" -> holder.tvState.setTextColor(Color.parseColor("#FFA500")) // Orange
            "estable" -> holder.tvState.setTextColor(Color.parseColor("#4CAF50")) // Green
        }
        // ---
        // CLICK LISTENER ---
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context

            // Create the Intent to open the Detail Activity
            val intent = Intent(context, ParcelDetailActivity::class.java).apply {
                // Pass the clicked parcel object to the next screen
                putExtra("EXTRA_PARCEL", parcel)
            }

            context.startActivity(intent)
        }
    }

    override fun getItemCount() = parcels.size
}