package com.proyecto.calculadoraimc

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.slider.Slider

class MainActivity : AppCompatActivity() {

    private lateinit var cvMan: CardView
    private lateinit var cvWoman: CardView
    private lateinit var tvHeightValue: TextView
    private lateinit var sliderHeight: Slider
    private lateinit var tvWeightValue: TextView
    private lateinit var sliderWeight: Slider
    private lateinit var btnCalculate: MaterialButton

    private var currentHeight: Int = 180
    private var currentWeight: Int = 70

    private var selectedGender: String = "MAN"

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
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        initComponents()
        initListeners()
    }

    /**
     * Inicializa los componentes de la interfaz de usuario.
     */
    private fun initComponents() {
        cvMan = findViewById(R.id.cvMan)
        cvWoman = findViewById(R.id.cvWoman)
        tvHeightValue = findViewById(R.id.tvHeightValue)
        sliderHeight = findViewById(R.id.sliderHeight)
        tvWeightValue = findViewById(R.id.tvWeightValue)
        sliderWeight = findViewById(R.id.sliderWeight)
        btnCalculate = findViewById(R.id.btnCalculate)

        tvHeightValue.text = "$currentHeight cm"
        tvWeightValue.text = "$currentWeight kg"

        updateGenderCards()
    }

    /**
     * Inicializa los listeners para los componentes de la interfaz de usuario.
     */
    private fun initListeners() {

        cvMan.setOnClickListener {
            selectedGender = "MAN"
            updateGenderCards()
        }

        cvWoman.setOnClickListener {
            selectedGender = "WOMAN"
            updateGenderCards()
        }

        sliderHeight.addOnChangeListener { _, value, _ ->
            currentHeight = value.toInt()
            tvHeightValue.text = "$currentHeight cm"
        }

        sliderWeight.addOnChangeListener { _, value, _ ->
            currentWeight = value.toInt()
            tvWeightValue.text = "$currentWeight kg"
        }

        btnCalculate.setOnClickListener {
            val heightInMeters = currentHeight.toFloat() / 100.0f
            val imc = currentWeight.toFloat() / (heightInMeters * heightInMeters)
            calculateAndNavigate(imc)
        }
    }

    /**
     * Actualiza el color de fondo de las tarjetas de género según el género seleccionado.
     */
    private fun updateGenderCards() {
        if (selectedGender == "MAN") {
            cvMan.setCardBackgroundColor(ContextCompat.getColor(this, R.color.blue))
            cvWoman.setCardBackgroundColor(ContextCompat.getColor(this, R.color.colorDeseleccionado))
        } else {
            cvWoman.setCardBackgroundColor(ContextCompat.getColor(this, R.color.blue))
            cvMan.setCardBackgroundColor(ContextCompat.getColor(this, R.color.colorDeseleccionado))
        }
    }

    /**
     * Calcula el IMC y navega a la ResultActivity.
     *
     * @param imcResult El resultado del cálculo del IMC.
     */
    private fun calculateAndNavigate(imcResult: Float) {
        val intent = Intent(this, ResultActivity::class.java)

        intent.putExtra(EXTRA_IMC_RESULT, imcResult)
        intent.putExtra(EXTRA_GENDER, selectedGender)
        startActivity(intent)
    }

    companion object {
        const val EXTRA_IMC_RESULT = "EXTRA_IMC_RESULT"
        const val EXTRA_GENDER = "EXTRA_GENDER"
    }
}