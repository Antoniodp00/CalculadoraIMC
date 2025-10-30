package com.proyecto.calculadoraimc

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.color.MaterialColors
import com.proyecto.calculadoraimc.MainActivity.Companion.EXTRA_GENDER
import com.proyecto.calculadoraimc.MainActivity.Companion.EXTRA_IMC_RESULT

class ResultActivity : AppCompatActivity() {
    private lateinit var tvResultStatus: TextView
    private lateinit var tvResultIMC: TextView
    private lateinit var tvResultDescription: TextView
    private lateinit var btnRecalculate: MaterialButton

    /**
     * Método llamado cuando se crea la actividad.
     *
     * @param savedInstanceState Si la actividad se reinicia después de haber sido cerrada previamente,
     * este Bundle contiene los datos que suministró más recientemente en onSaveInstanceState(Bundle).
     * Nota: De lo contrario es nulo.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)

        val imcResult = intent.getFloatExtra(EXTRA_IMC_RESULT, 0.0f)
        val gender = intent.getStringExtra(EXTRA_GENDER) ?: "MAN"


        initComponent()
        initUI(imcResult, gender)
        initListeners()
    }

    /**
     * Inicializa los componentes de la interfaz de usuario.
     */
    private fun initComponent() {
        tvResultStatus = findViewById(R.id.tvResultStatus)
        tvResultIMC = findViewById(R.id.tvResultIMC)
        tvResultDescription = findViewById(R.id.tvResultDescription)
        btnRecalculate = findViewById(R.id.btnRecalculate)
    }

    /**
     * Inicializa los listeners para los componentes de la interfaz de usuario.
     */
    private fun initListeners(){
        btnRecalculate.setOnClickListener {
            finish()
        }
    }

    /**
     * Rellena la interfaz de usuario con los datos calculados a partir del IMC y el género.
     * Muestra el estado del peso (bajo peso, normal, sobrepeso, obesidad), el valor del IMC y una descripción.
     * Los rangos de IMC y los mensajes son específicos para hombres y mujeres.
     *
     * @param imc El valor del Índice de Masa Corporal.
     * @param gender El género del usuario ("MAN" o "WOMAN").
     */
    private fun initUI(imc: Float, gender: String) {

        tvResultIMC.text = String.format("%.1f", imc)

        val status: String
        val description: String
        val color: Int


        if (gender == "MAN") {

            when {
                imc < 18.5 -> {
                    status = "Bajo Peso"
                    color = R.color.yellowSobrepeso
                    description = "Estás por debajo del rango de peso ideal para un hombre."
                }
                imc in 18.5..24.9 -> {
                    status = "Peso Normal"
                    color = R.color.greenNormal
                    description = "¡Excelente! Te encuentras en el peso ideal para un hombre de tu estatura."
                }
                imc in 25.0..29.9 -> {
                    status = "Sobrepeso"
                    color = R.color.yellowSobrepeso
                    description = "Estás por encima del rango de peso ideal para un hombre."
                }
                else -> { // 30.0 o más
                    status = "Obesidad"
                    color = R.color.redObesidad
                    description = "Tu peso está en un rango de obesidad. Consulta a un médico."
                }
            }
        } else {
            when {
                imc < 17.5 -> { // Ligeramente más bajo para mujeres
                    status = "Bajo Peso"
                    color = R.color.yellowSobrepeso
                    description = "Estás por debajo del rango de peso ideal para una mujer."
                }
                imc in 17.5..23.9 -> { // El rango "normal" termina un poco antes
                    status = "Peso Normal"
                    color = R.color.greenNormal
                    description = "¡Excelente! Te encuentras en el peso ideal para una mujer de tu estatura."
                }
                imc in 24.0..29.9 -> { // El 'Sobrepeso' empieza un poco antes
                    status = "Sobrepeso"
                    color = R.color.yellowSobrepeso
                    description = "Estás por encima del rango de peso ideal para una mujer."
                }
                else -> { // 30.0 o más
                    status = "Obesidad"
                    color = R.color.redObesidad
                    description = "Tu peso está en un rango de obesidad. Consulta a un médico."
                }
            }
        }

        tvResultStatus.text = status
        tvResultDescription.text = description
        tvResultStatus.setTextColor(ContextCompat.getColor(this, color))
        tvResultIMC.setTextColor(ContextCompat.getColor(this, color))
    }
}