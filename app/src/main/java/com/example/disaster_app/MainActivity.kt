package com.example.disaster_app

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.disaster_app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // set
        binding = ActivityMainBinding.inflate(layoutInflater)
        // gunakan binding root
        setContentView(binding.root)

        // panggil fungsi untuk generate dummy
        val disaster = generateDummy()



        // init adapter
        val adapterDisasterAdapter = DisasterAdapter(generateDummy()){
            disaster ->
            Toast.makeText(this@MainActivity,"You Clicked on ${disaster.name}", Toast.LENGTH_SHORT).show()
        }
        // binding sudah terassign
        with(binding){
            // assign adapter te view
            rvDisaster.apply {
                adapter = adapterDisasterAdapter
                layoutManager = LinearLayoutManager(this@MainActivity)
            }

        }


    }

    fun generateDummy(): List<Disaster>{

        return listOf(
            Disaster("Banjir", "Alam", "Semarang"),
            Disaster("Gempa Bumi", "Alam", "Yogyakarta"),
            Disaster("Tsunami", "Alam", "Aceh"),
            Disaster("Gunung Meletus", "Alam", "Gunung Merapi"),
            Disaster("Tanah Longsor", "Alam", "Banjarnegara"),
            Disaster("Kekeringan", "Alam", "NTT"),
            Disaster("Puting Beliung", "Alam", "Bogor"),
            Disaster("Kebakaran Hutan", "Alam", "Kalimantan"),
            Disaster("Badai Tropis", "Alam", "Filipina"),
            Disaster("Gelombang Panas", "Alam", "India"),
            Disaster("Topan", "Alam", "Jepang"),
            Disaster("Angin Ribut", "Alam", "Papua"),
            Disaster("Hujan Es", "Alam", "Bandung"),
            Disaster("Kebakaran Gedung", "Non-Alam", "Jakarta"),
            Disaster("Kebocoran Gas", "Non-Alam", "Surabaya"),
            Disaster("Kecelakaan Transportasi", "Non-Alam", "Tol Cipularang"),
            Disaster("Kecelakaan Kereta Api", "Non-Alam", "Pemalang"),
            Disaster("Kecelakaan Pesawat", "Non-Alam", "Bandara Soekarno-Hatta"),
            Disaster("Kecelakaan Kapal Laut", "Non-Alam", "Selat Bali"),
            Disaster("Ledakan Pabrik", "Non-Alam", "Cilegon"),
            Disaster("Tumpahan Bahan Kimia", "Non-Alam", "Bekasi"),
            Disaster("Pencemaran Lingkungan", "Non-Alam", "Sungai Citarum"),
            Disaster("Krisis Energi", "Non-Alam", "Eropa"),
            Disaster("Kerusuhan Sosial", "Non-Alam", "Ambon"),
            Disaster("Terorisme", "Non-Alam", "Bali"),
            Disaster("Peperangan", "Non-Alam", "Ukraina"),
            Disaster("Pandemi Penyakit", "Non-Alam", "Seluruh Dunia")



        )
    }
}