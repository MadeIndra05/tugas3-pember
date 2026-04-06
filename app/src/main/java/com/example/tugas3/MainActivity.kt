package com.example.tugas3

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etNim = findViewById<EditText>(R.id.etNim)
        val spProdi = findViewById<Spinner>(R.id.spProdi)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val cbMembaca = findViewById<CheckBox>(R.id.cbMembaca)
        val cbNgoding = findViewById<CheckBox>(R.id.cbNgoding)
        val cbOlahraga = findViewById<CheckBox>(R.id.cbOlahraga)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val prodiList = arrayOf("Teknik Informatika", "Teknik Industri", "Teknik Elektro", "Teknik Sipil", "Teknik Mesin")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, prodiList)
        spProdi.adapter = adapter

        btnSubmit.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val nim = etNim.text.toString().trim()
            if (nama.isEmpty() || nim.isEmpty()) {
                Toast.makeText(this, "Nama & NIM wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val genderId = rgGender.checkedRadioButtonId
            val gender = if (genderId != -1) {
                findViewById<RadioButton>(genderId).text.toString()
            } else {
                "Belum dipilih"
            }
            val hobiList = mutableListOf<String>()
            if (cbMembaca.isChecked) hobiList.add("Membaca")
            if (cbNgoding.isChecked) hobiList.add("Ngoding")
            if (cbOlahraga.isChecked) hobiList.add("Olahraga")
            val hobi = if (hobiList.isNotEmpty()) hobiList.joinToString(", ") else "Tidak ada"
            val user = User(nama, nim, spProdi.selectedItem.toString(), gender, hobi)
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("DATA_USER", user)
            startActivity(intent)
        }
    }
}