package com.example.bmicalculator

import android.icu.text.DecimalFormat
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel: ViewModel() {
    var heightInput by mutableStateOf("")
        private set

    var weightInput by mutableStateOf("")
        private set

    private val height: Float
        get () {
            return heightInput.toFloatOrNull() ?: 0.0f
        }

    private val weight: Float
        get () {
            return weightInput.toFloatOrNull() ?: 0.0f
        }

    fun onHeightInputChange(value: String) {
        heightInput = value.replace(',', '.')
    }

    fun onWeightInputChange(value: String) {
        weightInput = value.replace(',', '.')
    }

    fun getBmi(): Any {
        var bmi = 0.0F
        if (weight > 0 && height > 0) {
            bmi = weight / (height * height)
        }
        val formatter = DecimalFormat("0.00")
        return formatter.format(bmi)
    }
}