package com.example.calculator.helpers;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class SQLiteConnection extends SQLiteOpenHelper {

    public SQLiteConnection (Context context) {
        super(context, "CalculatorHistory", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE history (id INTEGER PRIMARY KEY AUTOINCREMENT, expression TEXT, answer TEXT/*, String date*/)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS history");
        onCreate(db);
    }

    public long insert(String expression, String answer) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues contentValues = new ContentValues();
        contentValues.put("expression", expression);
        contentValues.put("answer", answer);

//        SimpleDateFormat formatter = new SimpleDateFormat("MMMM d, yyyy", Locale.ENGLISH);
//        String today = formatter.format(new Date());
//        contentValues.put("date", today);

        long id = db.insert("history", null, contentValues);
        db.close();

        return id;
    }

    public List<EquationModel> getAllEquationsList() {
        List<EquationModel> equations = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM history ORDER BY id ASC", null);
        while(cursor.moveToNext())
        {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            String expression = cursor.getString(cursor.getColumnIndexOrThrow("expression"));
            String answer = cursor.getString(cursor.getColumnIndexOrThrow("answer"));
            //String date = cursor.getString(cursor.getColumnIndexOrThrow("date"));

            equations.add(new EquationModel(id, expression, answer/*, String date*/));
        }

        return equations;
    }

}
