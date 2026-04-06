package com.example.tugas3

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Terima data Parcelable
        val user = intent.getParcelableExtra<User>("DATA_USER")

        // Set teks ke TextView
        findViewById<TextView>(R.id.tvNama).text = "Nama: ${user?.nama ?: "-"}"
        findViewById<TextView>(R.id.tvNim).text = "NIM: ${user?.nim ?: "-"}"
        findViewById<TextView>(R.id.tvProdi).text = "Program Studi: ${user?.prodi ?: "-"}"
        findViewById<TextView>(R.id.tvGender).text = "Gender: ${user?.gender ?: "-"}"
        findViewById<TextView>(R.id.tvHobi).text = "Hobi: ${user?.hobi ?: "-"}"
    }
}