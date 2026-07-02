package com.example.voroshilov_v_11

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "BusinessCall.db"
        private const val DATABASE_VERSION = 1
        const val TABLE_NAME = "user_profile"
        const val COLUMN_ID = "id"
        const val COLUMN_USERNAME = "username"
        const val COLUMN_MINUTES = "minutes"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = ("CREATE TABLE $TABLE_NAME ("
                + "$COLUMN_ID INTEGER PRIMARY KEY, "
                + "$COLUMN_USERNAME TEXT, "
                + "$COLUMN_MINUTES INTEGER)")
        db?.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    // Сохранение данных пользователя (удаляем старые, пишем новые)
    fun saveUserData(username: String, minutes: Int) {
        val db = this.writableDatabase
        db.execSQL("DELETE FROM $TABLE_NAME")

        val values = ContentValues().apply {
            put(COLUMN_USERNAME, username)
            put(COLUMN_MINUTES, minutes)
        }
        db.insert(TABLE_NAME, null, values)
        db.close()
    }

    // Получение данных пользователя для главного экрана
    fun getUserData(): Pair<String, Int>? {
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_NAME", null)

        var result: Pair<String, Int>? = null
        if (cursor.moveToFirst()) {
            val username = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME))
            val minutes = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_MINUTES))
            result = Pair(username, minutes)
        }
        cursor.close()
        db.close()
        return result
    }
}