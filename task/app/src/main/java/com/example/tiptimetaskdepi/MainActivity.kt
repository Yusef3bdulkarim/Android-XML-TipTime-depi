package com.example.tiptimetaskdepi

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tiptimetaskdepi.databinding.ActivityMainBinding
import com.google.android.material.snackbar.BaseTransientBottomBar
import com.google.android.material.snackbar.Snackbar
import kotlin.math.floor

class MainActivity : AppCompatActivity() {
    var total = 0.0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val biding = ActivityMainBinding.inflate(layoutInflater)
        total = savedInstanceState?.getDouble("total") ?: 0.0
        biding.textResult.text = total.toString()
        setContentView(biding.root)


        biding.calculateBtn.setOnClickListener {
            val cost = biding.textfeildET.text.toString().toDouble()
            val checkedRB = biding.radioGroup.checkedRadioButtonId
            val tip = when (checkedRB) {
                R.id.amazing_RB -> 0.2
                R.id.good_RB -> 0.18
                else -> 0.15
            }
            total = cost * tip
            if (biding.roundTipSwitch.isChecked)
                total = floor(total)
            biding.textResult.text = "$ $total"
            Snackbar.make(
                biding.root,
                "Reset Everythings",
                BaseTransientBottomBar.LENGTH_INDEFINITE
            ).setAction("Procced") {
                biding.textfeildET.text?.clear()
                biding.radioGroup.check(R.id.amazing_RB)
                biding.roundTipSwitch.isChecked = true
                biding.textResult.setText("0.0")
            }.setBackgroundTint(getColor(android.R.color.system_tertiary_dark))
                .show()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putDouble("total", total)
    }
}