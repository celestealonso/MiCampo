package com.example.campo

import android.os.Bundle
import android.view.View
import android.widget.PopupMenu
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    // 1. Keep track of the original data and what's currently showing
    private val originalParcels = mutableListOf<Parcel>()
    private val displayParcels = mutableListOf<Parcel>()
    private lateinit var adapter: ParcelAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Mock Data (In the future, this would come from Firebase)
        loadInitialData()

        // Setup RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.rvParcels)
        adapter = ParcelAdapter(displayParcels)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Setup Buttons
        setupSortButton()
        setupFilterButton()
    }

    private fun loadInitialData() {
        val data = listOf(
            Parcel("Lote Norte", "Maíz", "Urgente"),
            Parcel("Lote Sur", "Café", "Estable"),
            Parcel("Lote Este", "Cereza", "Medio"),
            Parcel("Lote Oeste", "Maíz", "Estable")
        )
        originalParcels.addAll(data)
        displayParcels.addAll(data)
    }

    private fun setupSortButton() {
        val btnSort = findViewById<MaterialButton>(R.id.btnSortEstado)
        btnSort.setOnClickListener {
            displayParcels.sortWith(compareBy {
                when(it.state.lowercase()) {
                    "urgente" -> 1
                    "medio" -> 2
                    else -> 3
                }
            })
            adapter.notifyDataSetChanged()
        }
    }

    private fun setupFilterButton() {
        val btnFilter = findViewById<MaterialButton>(R.id.btnFilterCrop)

        btnFilter.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menu.add("Todos")
            popup.menu.add("Maíz")
            popup.menu.add("Café")
            popup.menu.add("Cereza")

            popup.setOnMenuItemClickListener { item ->
                val selectedCrop = item.title.toString()

                // Clear current display and filter from the original list
                displayParcels.clear()
                if (selectedCrop == "Todos") {
                    displayParcels.addAll(originalParcels)
                } else {
                    val filtered = originalParcels.filter { it.crop == selectedCrop }
                    displayParcels.addAll(filtered)
                }

                adapter.notifyDataSetChanged()
                btnFilter.text = "Filtrar: $selectedCrop"
                true
            }
            popup.show()
        }
    }
}