package lat.pam.cafedroid

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class OrderActivity : AppCompatActivity(), AdapterView.OnItemSelectedListener { // Implementasikan listener di sini

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        // --- SEMUA KODE SPINNER PINDAHKAN KE SINI ---

        // 1. Temukan Spinner dari layout
        val mySpinner: Spinner = findViewById(R.id.city_spinner)

        // 2. Buat ArrayAdapter menggunakan string array dan layout spinner default
        ArrayAdapter.createFromResource(
            this,
            R.array.cities_array, // Array dari strings.xml
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            // Tentukan layout yang akan digunakan saat daftar pilihan muncul
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            // Terapkan adapter ke spinner
            mySpinner.adapter = adapter
        }

        // 3. Set listener untuk spinner
        mySpinner.onItemSelectedListener = this
    }

    // Fungsi ini dipanggil ketika sebuah item dipilih di Spinner
    override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
        val selectedItem = parent.getItemAtPosition(position).toString()

        // Tampilkan pesan Toast dengan item yang dipilih
        displayToast("Selected: $selectedItem")
    }

    // Fungsi ini dipanggil jika tidak ada item yang dipilih
    override fun onNothingSelected(parent: AdapterView<*>) {
        // Tidak perlu melakukan apa-apa di sini (opsional)
    }

    // Fungsi untuk menangani klik pada RadioButton
    fun onRadioButtonClicked(view: View) {
        // Pastikan view yang diklik adalah RadioButton
        if (view is RadioButton) {
            val checked = view.isChecked
            when (view.id) {
                R.id.sameday -> if (checked) {
                    displayToast(getString(R.string.same_day_messenger_service))
                }
                R.id.nextday -> if (checked) {
                    displayToast(getString(R.string.next_day_ground_delivery))
                }
                R.id.pickup -> if (checked) {
                    displayToast(getString(R.string.pick_up))
                }
            }
        }
    }

    // Fungsi helper untuk menampilkan Toast
    private fun displayToast(message: String) {
        Toast.makeText(
            applicationContext,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }
}
