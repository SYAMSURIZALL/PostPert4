package com.rizal.postpert4

import android.os.Bundle
import android.text.InputFilter
import android.text.InputFilter.LengthFilter
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etNik: EditText
    private lateinit var etKabupaten: EditText
    private lateinit var etKecamatan: EditText
    private lateinit var etDesa: EditText
    private lateinit var etRt: EditText
    private lateinit var etRw: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var spStatus: Spinner
    private lateinit var btnSimpan: Button
    private lateinit var btnReset: Button
    private lateinit var tvDaftarWarga: TextView

    // List untuk menyimpan data warga
    private val daftarWarga = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNama = findViewById(R.id.etNama)
        etNik = findViewById(R.id.etNik)
        etKabupaten = findViewById(R.id.etKabupaten)
        etKecamatan = findViewById(R.id.etKecamatan)
        etDesa = findViewById(R.id.etDesa)
        etRt = findViewById(R.id.etRt)
        etRw = findViewById(R.id.etRw)
        rgGender = findViewById(R.id.rgGender)
        spStatus = findViewById(R.id.spStatus)
        btnSimpan = findViewById(R.id.btnSimpan)
        btnReset = findViewById(R.id.btnReset)
        tvDaftarWarga = findViewById(R.id.tvDaftarWarga)

        // Batasi NIK hanya 16 angka
        etNik.filters = arrayOf<InputFilter>(LengthFilter(16))

        // Isi spinner status
        val statusList = arrayOf("Belum Menikah", "Menikah", "Cerai")
        spStatus.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, statusList)

        // Saat pertama kali masuk, tampilkan pesan awal
        tvDaftarWarga.text = "Daftar Warga Negara:\nBelum ada data warga yang tersimpan."

        btnSimpan.setOnClickListener { simpanData() }
        btnReset.setOnClickListener { resetData() }
    }

    private fun simpanData() {
        val nama = etNama.text.toString().trim()
        val nik = etNik.text.toString().trim()
        val kabupaten = etKabupaten.text.toString().trim()
        val kecamatan = etKecamatan.text.toString().trim()
        val desa = etDesa.text.toString().trim()
        val rt = etRt.text.toString().trim()
        val rw = etRw.text.toString().trim()
        val genderId = rgGender.checkedRadioButtonId
        val status = spStatus.selectedItem.toString()

        // Validasi input
        if (nama.isEmpty() || nik.isEmpty() || kabupaten.isEmpty() || kecamatan.isEmpty() ||
            desa.isEmpty() || rt.isEmpty() || rw.isEmpty() || genderId == -1
        ) {
            Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        if (nik.length != 16) {
            Toast.makeText(this, "NIK harus 16 digit!", Toast.LENGTH_SHORT).show()
            return
        }

        val gender = findViewById<RadioButton>(genderId).text.toString()

        val wargaBaru = "${daftarWarga.size + 1}. $nama ($gender) - $status\n" +
                "NIK: $nik\n" +
                "Alamat: RT $rt/RW $rw, $desa, $kecamatan, $kabupaten\n"

        daftarWarga.add(wargaBaru)

        // Gabungkan semua data jadi satu string untuk ditampilkan
        val allData = daftarWarga.joinToString("\n")
        tvDaftarWarga.text = "Daftar Warga Negara:\n$allData"

        // Kosongkan input setelah disimpan
        etNama.text.clear()
        etNik.text.clear()
        etKabupaten.text.clear()
        etKecamatan.text.clear()
        etDesa.text.clear()
        etRt.text.clear()
        etRw.text.clear()
        rgGender.clearCheck()
        spStatus.setSelection(0)
    }

    private fun resetData() {
        daftarWarga.clear()
        tvDaftarWarga.text = "Daftar Warga Negara:\nBelum ada data warga yang tersimpan."
        Toast.makeText(this, "Semua data berhasil dihapus!", Toast.LENGTH_SHORT).show()
    }
}
