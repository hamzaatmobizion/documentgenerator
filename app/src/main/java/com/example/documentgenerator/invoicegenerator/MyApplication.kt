package com.example.documentgenerator.invoicegenerator

import android.app.Application
import androidx.room.Room
import com.example.documentgenerator.invoicegenerator.module.database.AppDatabase


class MyApplication : Application () {

    companion object{
        lateinit var invoiceDatabase :AppDatabase
    }

    override fun onCreate() {
        super.onCreate()

        invoiceDatabase = Room.databaseBuilder(applicationContext,
            AppDatabase::class.java,
            AppDatabase.DB_NAME).build()
    }
}