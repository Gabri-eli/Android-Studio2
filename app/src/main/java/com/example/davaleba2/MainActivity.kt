package com.example.davaleba2

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.materialswitch.MaterialSwitch
import java.util.*

class MainActivity : AppCompatActivity() {

    // 4. Code Structure: State variables named exactly as requested
    private var nameState: String = ""
    private var emailState: String = ""
    private var dateState: String = ""
    private var selectedOption: String? = null
    private var isAgreed: Boolean = false
    
    // Additional state for Last Name
    private var lastNameState: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Linking the design code from activity_main.xml
        setContentView(R.layout.activity_main)

        // Essential UI References
        val etFirstName = findViewById<EditText>(R.id.etFirstName)
        val etLastName = findViewById<EditText>(R.id.etLastName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etDate = findViewById<EditText>(R.id.etDate)
        val rgDirections = findViewById<RadioGroup>(R.id.rgDirections)
        val swTerms = findViewById<MaterialSwitch>(R.id.swTerms)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        // 2. Date Picker Logic
        val calendar = Calendar.getInstance()
        val datePickerDialog = DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                // Format: DD/MM/YYYY
                dateState = String.format("%02d/%02d/%d", dayOfMonth, month + 1, year)
                etDate.setText(dateState)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )

        etDate.setOnClickListener { datePickerDialog.show() }

        // 3. Validation Logic (Submit Button)
        btnSubmit.setOnClickListener {
            // Update state variables from UI
            nameState = etFirstName.text.toString()
            lastNameState = etLastName.text.toString()
            emailState = etEmail.text.toString()
            isAgreed = swTerms.isChecked
            
            val checkedRadioButtonId = rgDirections.checkedRadioButtonId
            selectedOption = if (checkedRadioButtonId != -1) {
                findViewById<RadioButton>(checkedRadioButtonId).text.toString()
            } else null

            // Validation checks
            val allFieldsFilled = nameState.isNotBlank() && 
                                 lastNameState.isNotBlank() && 
                                 emailState.isNotBlank() && 
                                 dateState.isNotBlank()
            
            if (allFieldsFilled && selectedOption != null && isAgreed) {
                // Success: "მონაცემები გაიგზავნა!"
                Toast.makeText(this, "მონაცემები გაიგზავნა!", Toast.LENGTH_SHORT).show()
            } else {
                // Failure: "შეავსეთ ყველა ველი!"
                Toast.makeText(this, "შეავსეთ ყველა ველი!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
