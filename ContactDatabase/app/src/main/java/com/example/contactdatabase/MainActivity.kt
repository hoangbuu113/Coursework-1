package com.example.contactdatabase

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etDob: EditText
    private lateinit var etEmail: EditText
    private lateinit var btnSave: Button
    private lateinit var btnView: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_contact)

        etName = findViewById(R.id.etName)
        etDob = findViewById(R.id.etDob)
        etEmail = findViewById(R.id.etEmail)
        btnSave = findViewById(R.id.btnSave)
        btnView = findViewById(R.id.btnView)

        val dao = ContactDatabase.getDatabase(this).contactDao()

        btnSave.setOnClickListener {
            val name = etName.text.toString().trim()
            val dob = etDob.text.toString().trim()
            val email = etEmail.text.toString().trim()

            // kiểm tra đơn giản
            if (name.isEmpty() || dob.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val contact = Contact(
                name = name,
                dob = dob,
                email = email
            )

            CoroutineScope(Dispatchers.IO).launch {
                dao.insertContact(contact)

                // quay lại main thread để hiện thông báo + clear ô nhập
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@MainActivity,
                        "Contact saved successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    etName.text.clear()
                    etDob.text.clear()
                    etEmail.text.clear()
                }
            }
        }

        btnView.setOnClickListener {
            val intent = Intent(this, ViewContactsActivity::class.java)
            startActivity(intent)
        }
    }
}
