package com.example.ap_dbsalar_6_11;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBSalar extends SQLiteOpenHelper {
    public DBSalar (@Nullable Context context) {
        super(context, "Salar.db", null, 2);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tabla Roles
        db.execSQL("CREATE TABLE roles (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT UNIQUE NOT NULL," +
                "descripcion TEXT)");

        // Nueva Tabla Usuarios
        db.execSQL("CREATE TABLE usuarios(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT," +
                "apellido TEXT," +
                "correo TEXT UNIQUE," +
                "contraseña TEXT," +
                "telefono TEXT," +
                "fecha_nac TEXT," +
                "verificado INTEGER DEFAULT 0," +
                "id_rol INTEGER," +
                "FOREIGN KEY(id_rol) REFERENCES roles(id)" +
                ")");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS roles");
        onCreate(db);
    }


}
