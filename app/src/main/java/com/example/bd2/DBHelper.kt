package com.example.bd2

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) :
    SQLiteOpenHelper(context, "Escuela.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase?) {

        db?.execSQL(
            "CREATE TABLE alumnos(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "nombre TEXT," +
                    "edad TEXT," +
                    "materia TEXT," +
                    "curp TEXT)"
        )
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {

        db?.execSQL("DROP TABLE IF EXISTS alumnos")
        onCreate(db)
    }

    fun insertarDatos(
        nombre: String,
        edad: String,
        materia: String,
        curp: String
    ): Boolean {

        val db = this.writableDatabase

        val values = ContentValues()

        values.put("nombre", nombre)
        values.put("edad", edad)
        values.put("materia", materia)
        values.put("curp", curp)

        val resultado = db.insert(
            "alumnos",
            null,
            values
        )

        db.close()

        return resultado != -1L
    }

    fun mostrarDatos(): Cursor {

        val db = this.readableDatabase

        return db.rawQuery(
            "SELECT * FROM alumnos",
            null
        )
    }
}