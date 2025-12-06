package com.example.contactdatabase

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ContactDao {

    @Insert
    suspend fun insertContact(contact: Contact)

    @Query("SELECT * FROM contact ORDER BY id DESC")
    suspend fun getAllContacts(): List<Contact>
}
