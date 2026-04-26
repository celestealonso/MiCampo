package com.example.campo

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ParcelDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_parcel_detail)

        // 1. Modern way to retrieve the Parcel to avoid deprecation warnings
        val parcel = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("EXTRA_PARCEL", Parcel::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("EXTRA_PARCEL") as? Parcel
        }

        // 2. Populate the UI if data exists
        parcel?.let {
            findViewById<TextView>(R.id.tvDetailTitle).text = it.name
            findViewById<TextView>(R.id.tvDetailCrop).text = "Cultivo: ${it.crop}"
            findViewById<TextView>(R.id.tvDetailState).text = "Estado: ${it.state}"
        }

        // 3. Setup the Edit Button click listener
        val btnEdit = findViewById<ImageButton>(R.id.btnGoToEdit)
        btnEdit.setOnClickListener {
            val intent = Intent(this, EditParcelActivity::class.java).apply {
                putExtra("EXTRA_PARCEL", parcel) // Send current data to the edit screen
            }
            startActivity(intent)
        }
    }
}