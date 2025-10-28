package com.example.dash;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.dash.database.SQLiteHelper;

import java.util.ArrayList;

public class BloodListActivity extends AppCompatActivity {

    ListView listView;
    SQLiteHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_blood_list);

        listView = findViewById(R.id.lvBloodRequests);
        dbHelper = new SQLiteHelper(this);

        ArrayList<String> data = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM blood_requests", null);
        while (cursor.moveToNext()) {
            String line = cursor.getString(1) + " - " + cursor.getString(2) + " (" + cursor.getString(3) + ")";
            data.add(line);
        }
        cursor.close();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, data);
        listView.setAdapter(adapter);
    }
}
