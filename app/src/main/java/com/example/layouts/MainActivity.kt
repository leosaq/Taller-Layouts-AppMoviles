package com.example.layouts

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }


    fun IrVentanaHome(view: View) {
        val intent = Intent(this, Home2::class.java)
        startActivity(intent)
    }


    fun IrEjercicio1(view: View) {
        startActivity(Intent(this, Ejercicio1::class.java))
    }

    fun IrEjercicio2(view: View) {
        startActivity(Intent(this, Ejercicio2::class.java))
    }

    fun IrEjercicio3(view: View) {
        startActivity(Intent(this, Ejercicio3::class.java))
    }

    fun IrEjercicio4(view: View) {
        startActivity(Intent(this, Ejercicio4::class.java))
    }

    fun IrEjercicio5(view: View) {
        startActivity(Intent(this, Ejercicio5::class.java))
    }
}
