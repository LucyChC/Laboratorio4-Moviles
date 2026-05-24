package com.example.lab4

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.lab4.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnEnviar.setOnClickListener {
            val nombre = binding.etNombre.text.toString()

            if (nombre.isNotEmpty()) {
                binding.tvResultado.text = "Hola, $nombre"

                val intent = Intent(this, SecondActivity::class.java)
                intent.putExtra("NOMBRE", nombre)
                startActivity(intent)
            } else {
                binding.tvResultado.text = "Por favor digite su nombre"
            }
        }
    }
}