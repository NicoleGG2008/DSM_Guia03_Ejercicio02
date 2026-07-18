package com.example.guia03_ejercicio02_formulario

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var etNombres: EditText
    lateinit var etApellidos: EditText
    lateinit var etCorreo: EditText
    lateinit var etTelefono: EditText
    lateinit var etEdad: EditText
    lateinit var btnValidar: Button
    lateinit var tvResumen: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etNombres = findViewById(R.id.etNombres)
        etApellidos = findViewById(R.id.etApellidos)
        etCorreo = findViewById(R.id.etCorreo)
        etTelefono = findViewById(R.id.etTelefono)
        etEdad = findViewById(R.id.etEdad)
        btnValidar = findViewById(R.id.btnValidar)
        tvResumen = findViewById(R.id.tvResumen)

        btnValidar.setOnClickListener {
            validarInformacion()
        }

        if (savedInstanceState != null) {
            etNombres.setText(savedInstanceState.getString("NOMBRES", ""))
            etApellidos.setText(savedInstanceState.getString("APELLIDOS", ""))
            etCorreo.setText(savedInstanceState.getString("CORREO", ""))
            etTelefono.setText(savedInstanceState.getString("TELEFONO", ""))
            etEdad.setText(savedInstanceState.getString("EDAD", ""))
            tvResumen.text = savedInstanceState.getString("RESUMEN", "")
        }
    }

    private fun validarInformacion() {
        val nombres = etNombres.text.toString().trim()
        val apellidos = etApellidos.text.toString().trim()
        val correo = etCorreo.text.toString().trim()
        val telefono = etTelefono.text.toString().trim()
        val edadTexto = etEdad.text.toString().trim()

        if (nombres.isEmpty() || apellidos.isEmpty() || correo.isEmpty() ||
            telefono.isEmpty() || edadTexto.isEmpty()) {
            Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
            return
        }

        val edad = edadTexto.toIntOrNull()
        if (edad == null) {
            Toast.makeText(this, "La edad debe ser un valor numérico", Toast.LENGTH_SHORT).show()
            return
        }

        val esMayorDeEdad = edad >= 18
        val mensajeEdad = if (esMayorDeEdad) "Es mayor de edad" else "Es menor de edad"

        val resumen = """
            Resumen de la información ingresada:
            
            Nombres: $nombres
            Apellidos: $apellidos
            Correo: $correo
            Teléfono: $telefono
            Edad: $edad años
            
            Resultado: $mensajeEdad
        """.trimIndent()

        tvResumen.text = resumen
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("NOMBRES", etNombres.text.toString())
        outState.putString("APELLIDOS", etApellidos.text.toString())
        outState.putString("CORREO", etCorreo.text.toString())
        outState.putString("TELEFONO", etTelefono.text.toString())
        outState.putString("EDAD", etEdad.text.toString())
        outState.putString("RESUMEN", tvResumen.text.toString())
    }
}