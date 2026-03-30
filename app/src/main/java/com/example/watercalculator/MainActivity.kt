package com.example.watercalculator

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputBerat = findViewById<EditText>(R.id.inputBerat)
        val btnHitung = findViewById<Button>(R.id.btnHitung)
        val txtHasil = findViewById<TextView>(R.id.txtHasil)

        btnHitung.setOnClickListener {

            val beratStr = inputBerat.text.toString()

            if (beratStr.isEmpty()) {
                txtHasil.text = "Masukkan berat badan dulu!"
                return@setOnClickListener
            }

            val berat = beratStr.toDouble()

            if (berat <= 0) {
                txtHasil.text = "Berat harus lebih dari 0!"
                return@setOnClickListener
            }

            val kalori = berat * 30

            val protein = berat * 1.5
            val lemak = berat * 0.8

            val kaloriProtein = protein * 4
            val kaloriLemak = lemak * 9

            val sisaKalori = kalori - (kaloriProtein + kaloriLemak)
            val karbo = sisaKalori / 4

            txtHasil.text = getString(
                R.string.hasil_macro,
                kalori,
                protein,
                lemak,
                karbo
            )

            Toast.makeText(this, "Perhitungan berhasil!", Toast.LENGTH_SHORT).show()
        }
    }
}