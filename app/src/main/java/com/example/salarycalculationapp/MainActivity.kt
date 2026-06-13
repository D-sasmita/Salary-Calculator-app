package com.example.salarycalculationapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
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

        val etBasic = findViewById<EditText>(R.id.etBasic)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvDA = findViewById<TextView>(R.id.tvDA)
        val tvTA = findViewById<TextView>(R.id.tvTA)
        val tvPF = findViewById<TextView>(R.id.tvPF)
        val tvHRA = findViewById<TextView>(R.id.tvHRA)
        val tvNetSalary = findViewById<TextView>(R.id.tvNetSalary)






        btnCalculate.setOnClickListener {
            val basicStr = etBasic.text.toString()
            if(basicStr.isNotEmpty()){
                val basic = basicStr.toDouble()
                val da = basic * 0.1
                val ta = basic * 0.05
                val pf = basic * 0.03
                val hra = basic * 0.02
                val netSalary = basic + da + ta - pf - hra
                tvDA.text = "DA: $da"
                tvTA.text = "TA: $ta"
                tvPF.text = "PF: $pf"
                tvHRA.text = "HRA: $hra"
                tvNetSalary.text = "Net Salary: $netSalary"

            }else{
                etBasic.error = "Enter Basic Salary"
            }
            }




    }
}