package com.example.p3_ui_logic_230104040121

import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rootLayout = findViewById<LinearLayout>(R.id.rootLayout)
        val switchTheme = findViewById<Switch>(R.id.switchTheme)

        val edtName = findViewById<EditText>(R.id.edtName)
        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtAge = findViewById<EditText>(R.id.edtAge)

        val btnAddHobi = findViewById<Button>(R.id.btnAddHobi)
        val hobiContainer = findViewById<LinearLayout>(R.id.hobiContainer)

        val btnPlus = findViewById<Button>(R.id.btnPlus)
        val btnMinus = findViewById<Button>(R.id.btnMinus)
        val txtCounter = findViewById<TextView>(R.id.txtCounter)

        val btnSubmitAll = findViewById<Button>(R.id.btnSubmitAll)
        val txtOutput = findViewById<TextView>(R.id.txtOutput)

        // 1. Dynamic Hobi
        btnAddHobi.setOnClickListener {
            val newHobi = EditText(this)
            newHobi.hint = "Hobi"
            val params = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 8, 0, 8)
            newHobi.layoutParams = params
            hobiContainer.addView(newHobi)
        }

        // 2. Counter
        btnPlus.setOnClickListener {
            counter++
            txtCounter.text = counter.toString()
        }

        btnMinus.setOnClickListener {
            if (counter > 0) {
                counter--
                txtCounter.text = counter.toString()
            }
        }

        // 3. Submit Data
        btnSubmitAll.setOnClickListener {
            val name = edtName.text.toString().trim()
            val email = edtEmail.text.toString().trim()
            val age = edtAge.text.toString().trim()

            if (name.isEmpty()) {
                edtName.error = "Nama wajib diisi"
                return@setOnClickListener
            }
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                edtEmail.error = "Email tidak valid"
                return@setOnClickListener
            }
            val ageInt = age.toIntOrNull()
            if (ageInt == null || ageInt !in 1..120) {
                edtAge.error = "Umur tidak valid"
                return@setOnClickListener
            }

            // Kumpulkan hobi
            val hobbies = mutableListOf<String>()
            for (i in 0 until hobiContainer.childCount) {
                val v = hobiContainer.getChildAt(i)
                if (v is EditText && v.text.toString().isNotBlank()) {
                    hobbies.add(v.text.toString())
                }
            }

            val output = """
                Halo, $name!
                Umur: $ageInt
                Email: $email
                Hobi: ${if (hobbies.isEmpty()) "-" else hobbies.joinToString(", ")}
                Counter: $counter
            """.trimIndent()

            txtOutput.text = output
        }

        // 4. Switch Light / Dark Theme
        switchTheme.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                applyDarkMode(rootLayout)
            } else {
                applyLightMode(rootLayout)
            }
        }
    }

    private fun applyDarkMode(root: LinearLayout) {
        root.setBackgroundColor(Color.BLACK)
        updateTextColorRecursive(root, Color.WHITE)
    }

    private fun applyLightMode(root: LinearLayout) {
        root.setBackgroundColor(Color.WHITE)
        updateTextColorRecursive(root, Color.BLACK)
    }

    private fun updateTextColorRecursive(layout: LinearLayout, color: Int) {
        for (i in 0 until layout.childCount) {
            val view = layout.getChildAt(i)
            when (view) {
                is TextView -> view.setTextColor(color)
                is EditText -> view.setTextColor(color)
                is LinearLayout -> updateTextColorRecursive(view, color)
            }
        }
    }
}
