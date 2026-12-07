package edu.campus.taxi

import edu.campus.taxi.domain.FareCalculator
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import edu.campus.taxi.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val calculator = FareCalculator(4000L)

        binding.calculateButton.setOnClickListener { _ ->
            val distance = binding.distanceInput.text
                .toString().trim().toIntOrNull()
            if (distance == null || distance !in 1..100000) {
                binding.distanceInput.error = "Use 1 to 100000 metres"
            } else {
                binding.distanceInput.error = null
                val amount = calculator.estimate(distance)
                binding.fareText.text = "$amount KRW"
            }
        }
    }
}