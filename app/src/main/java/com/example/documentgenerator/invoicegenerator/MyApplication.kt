package com.example.documentgenerator.invoicegenerator

import android.app.Application
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.documentgenerator.invoicegenerator.module.database.AppDatabase
import com.example.documentgenerator.invoicegenerator.module.dummyDataSeeder.DummyDataSeeder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


// TODO: working fine without dummy data
/*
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
}*/



class MyApplication : Application () {

    companion object {
        lateinit var invoiceDatabase : AppDatabase
    }

    override fun onCreate() {
        super.onCreate()

        invoiceDatabase = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            AppDatabase.DB_NAME
        ).addCallback(object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)

                CoroutineScope(Dispatchers.IO).launch {
                    DummyDataSeeder.populate(applicationContext, invoiceDatabase)
                }
            }
        }).build()
    }
}