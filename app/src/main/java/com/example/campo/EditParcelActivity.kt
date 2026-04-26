package com.example.campo

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class EditParcelActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_parcel)

        // 1. Setup the Dropdown (AutoCompleteTextView)
        val crops = arrayOf("Maíz", "Café", "Cereza")
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, crops)

        val autoComplete = findViewById<AutoCompleteTextView>(R.id.actvCropType)
        autoComplete.setAdapter(adapter)

        // Set a default value so it's not empty
        autoComplete.setText(crops[0], false)

        // 2. Setup the Save Button logic
        val btnSave = findViewById<Button>(R.id.btnSaveChanges)
        val etName = findViewById<TextInputEditText>(R.id.etEditName)

        btnSave.setOnClickListener {
            val newName = etName.text.toString()
            val selectedCrop = autoComplete.text.toString()

            if (newName.isNotEmpty()) {
                // For now, we just show a toast and close the screen
                Toast.makeText(this, "Guardado: $newName - $selectedCrop", Toast.LENGTH_SHORT).show()
                finish() // This takes you back to the previous screen
            } else {
                etName.error = "El nombre es obligatorio"
            }
        }
    }
}