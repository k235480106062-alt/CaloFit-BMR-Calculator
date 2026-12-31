package com.example.myapplication

import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.databinding.ActivityMainBinding
import kotlin.math.roundToInt

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnCalculate.setOnClickListener {
            hideKeyboard()
            handleCalculateBmr()
        }
    }

    private fun handleCalculateBmr() {
        val weightInput = binding.etWeight.text?.toString()?.trim().orEmpty()
        val heightInput = binding.etHeight.text?.toString()?.trim().orEmpty()
        val ageInput = binding.etAge.text?.toString()?.trim().orEmpty()

        if (weightInput.isEmpty() || heightInput.isEmpty() || ageInput.isEmpty()) {
            showToast("Vui lòng nhập đầy đủ cân nặng, chiều cao và tuổi!")
            binding.cardResult.visibility = View.GONE
            return
        }

        val weight = weightInput.toDoubleOrNull()
        val height = heightInput.toDoubleOrNull()
        val age = ageInput.toIntOrNull()

        if (weight == null || height == null || age == null) {
            showToast("Dữ liệu không hợp lệ, vui lòng nhập số đúng định dạng!")
            binding.cardResult.visibility = View.GONE
            return
        }

        if (weight <= 0 || height <= 0 || age <= 0) {
            showToast("Cân nặng, chiều cao và tuổi phải lớn hơn 0. Vui lòng nhập lại!")
            binding.cardResult.visibility = View.GONE
            return
        }

        val selectedGenderId = binding.rgGender.checkedRadioButtonId
        if (selectedGenderId == -1) {
            showToast("Vui lòng chọn giới tính!")
            return
        }
        val isMale = (selectedGenderId == binding.rbMale.id)

        val bmrValue = calculateMifflinStJeorBmr(
            isMale = isMale,
            weightKg = weight,
            heightCm = height,
            age = age
        )

        val roundedBmr = bmrValue.roundToInt()
        binding.tvResult.text = "Lượng calo cơ bản của bạn là: $roundedBmr kcal/ngày"
        binding.cardResult.visibility = View.VISIBLE
    }

    private fun calculateMifflinStJeorBmr(
        isMale: Boolean,
        weightKg: Double,
        heightCm: Double,
        age: Int
    ): Double {
        val baseBmr = (10.0 * weightKg) + (6.25 * heightCm) - (5.0 * age)
        return if (isMale) baseBmr + 5.0 else baseBmr - 161.0
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun hideKeyboard() {
        val currentFocusView = currentFocus ?: return
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(currentFocusView.windowToken, 0)
        currentFocusView.clearFocus()
    }
}