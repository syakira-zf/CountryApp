package com.example.countryapp

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.TimePicker
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.countryapp.databinding.ActivityMainBinding
import java.util.*

class MainActivity : AppCompatActivity(),
    DatePickerDialog.OnDateSetListener,
    TimePickerDialog.OnTimeSetListener {

    private lateinit var binding: ActivityMainBinding

    private val countries = arrayOf(
        "Indonesia",
        "Malaysia",
        "Singapore",
        "United Kingdom",
        "United States",
        "Thailand",
        "Korea",
        "Philippines"
    )

    private val provinces = arrayOf(
        "Aceh",
        "Bali",
        "Banten",
        "Bengkulu",
        "Gorontalo",
        "Jakarta",
        "Jambi",
        "Jawa Barat",
        "Jawa Tengah",
        "Jawa Timur"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupCountrySpinner()
        setupProvinceSpinner()

        binding.btnShowCalendar.setOnClickListener {
            showDatePickerDialog()
        }

        binding.btnShowTimePicker.setOnClickListener {
            showTimePickerDialog()
        }

        binding.btnShowAlertDialog.setOnClickListener {
            showExitAlertDialog()
        }

        // Tambahan untuk custom dialog keluar (DialogExit)
        binding.btnShowCustomDialog.setOnClickListener {
            val dialog = DialogExit()
            dialog.show(supportFragmentManager, "dialogExit")
        }
    }

    private fun setupCountrySpinner() {
        val adapterCountry = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            countries
        )
        adapterCountry.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCountry.adapter = adapterCountry

        binding.spinnerCountry.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?, view: android.view.View?, position: Int, id: Long
            ) {
                val selectedCountry = countries[position]
                Toast.makeText(this@MainActivity, "Country: $selectedCountry", Toast.LENGTH_SHORT).show()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun setupProvinceSpinner() {
        val adapterProvince = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            provinces
        )
        adapterProvince.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerProvinces.adapter = adapterProvince

        binding.spinnerProvinces.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?, view: android.view.View?, position: Int, id: Long
            ) {
                val selectedProvince = provinces[position]
                Toast.makeText(this@MainActivity, "Province: $selectedProvince", Toast.LENGTH_SHORT).show()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun showDatePickerDialog() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(this, this, year, month, day)
        datePickerDialog.show()
    }

    private fun showTimePickerDialog() {
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        val minute = calendar.get(Calendar.MINUTE)

        val timePickerDialog = TimePickerDialog(this, this, hour, minute, true)
        timePickerDialog.show()
    }

    private fun showExitAlertDialog() {
        val builder = androidx.appcompat.app.AlertDialog.Builder(this)
        builder.setTitle("Keluar")
        builder.setMessage("Apakah Anda yakin ingin keluar dari aplikasi?")
        builder.setPositiveButton("Ya") { dialog, _ ->
            finish()
        }
        builder.setNegativeButton("Tidak") { dialog, _ ->
            dialog.dismiss()
        }
        val dialog = builder.create()
        dialog.show()
    }

    override fun onDateSet(view: android.widget.DatePicker?, year: Int, month: Int, dayOfMonth: Int) {
        val selectedDate = "$dayOfMonth/${month + 1}/$year"
        Toast.makeText(this, "Selected date: $selectedDate", Toast.LENGTH_SHORT).show()
    }

    override fun onTimeSet(view: TimePicker?, hourOfDay: Int, minute: Int) {
        val selectedTime = String.format("%02d:%02d", hourOfDay, minute)
        Toast.makeText(this, "Selected time: $selectedTime", Toast.LENGTH_SHORT).show()
    }
}
