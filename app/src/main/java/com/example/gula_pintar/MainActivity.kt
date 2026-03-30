package com.example.gula_pintar

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.pow

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etBerat = findViewById<EditText>(R.id.etBerat)
        val etTinggi = findViewById<EditText>(R.id.etTinggi)
        val btnHitung = findViewById<Button>(R.id.btnHitung)
        val tvHasil = findViewById<TextView>(R.id.tvHasil)

        btnHitung.setOnClickListener {
            hitungBMI(etBerat, etTinggi, tvHasil)
        }
    }

    private fun hitungBMI(
        etBerat: EditText,
        etTinggi: EditText,
        tvHasil: TextView
    ) {
        val beratText = etBerat.text.toString().trim()
        val tinggiText = etTinggi.text.toString().trim()

        if (beratText.isEmpty() || tinggiText.isEmpty()) {
            Toast.makeText(this, "Berat dan tinggi harus diisi", Toast.LENGTH_SHORT).show()
            return
        }

        val berat = beratText.toDoubleOrNull()
        val tinggiCm = tinggiText.toDoubleOrNull()

        if (berat == null || tinggiCm == null) {
            Toast.makeText(this, "Input harus berupa angka", Toast.LENGTH_SHORT).show()
            return
        }

        if (berat <= 0 || tinggiCm <= 0) {
            Toast.makeText(this, "Input harus lebih dari 0", Toast.LENGTH_SHORT).show()
            return
        }

        val tinggiMeter = tinggiCm / 100
        val bmi = berat / tinggiMeter.pow(2)

        val kategori = when {
            bmi < 18.5 -> "Kurus"
            bmi < 25 -> "Normal"
            bmi < 30 -> "Gemuk"
            else -> "Obesitas"
        }

        val hasil = "BMI Anda: %.2f\nKategori: %s".format(bmi, kategori)
        tvHasil.text = hasil
    }
}