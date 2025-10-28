package com.example.dash;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.dash.database.SQLiteHelper;

import java.util.ArrayList;

public class BloodStockActivity extends AppCompatActivity {

    EditText etType, etQty;
    Button btnAdd;
    ListView listView;
    SQLiteHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_blood_stock);

        etType = findViewById(R.id.etType);
        etQty = findViewById(R.id.etQty);
        btnAdd = findViewById(R.id.btnAdd);
        listView = findViewById(R.id.lvStock);
        dbHelper = new SQLiteHelper(this);

        btnAdd.setOnClickListener(v -> {
            String type = etType.getText().toString().trim();
            String qtyText = etQty.getText().toString().trim();

            if (type.isEmpty() || qtyText.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            int qty = Integer.parseInt(qtyText);
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            ContentValues cv = new ContentValues();
            cv.put("blood_type", type);
            cv.put("quantity", qty);
            db.insert("blood_stock", null, cv);
            Toast.makeText(this, "Đã thêm vào tồn kho", Toast.LENGTH_SHORT).show();

            etType.setText("");
            etQty.setText("");
            loadData();
        });

        loadData();
    }

    void loadData() {
        ArrayList<String> data = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM blood_stock", null);
        while (c.moveToNext()) {
            data.add(c.getString(1) + " - " + c.getInt(2) + " đơn vị");
        }
        c.close();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, data);
        listView.setAdapter(adapter);
    }
}
