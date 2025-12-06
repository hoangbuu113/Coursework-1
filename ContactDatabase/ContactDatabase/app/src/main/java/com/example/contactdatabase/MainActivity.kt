package com.example.contactdatabase

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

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
            val contact = Contact(
                name = etName.text.toString(),
                dob = etDob.text.toString(),
                email = etEmail.text.toString()
            )
            CoroutineScope(Dispatchers.IO).launch {
                dao.insertContact(contact)
            }
        }

        btnView.setOnClickListener {
            val intent = Intent(this, ViewContactsActivity::class.java)
            startActivity(intent)
        }
    }
}
