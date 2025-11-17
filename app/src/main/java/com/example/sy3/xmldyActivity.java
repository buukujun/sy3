package com.example.sy3;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.example.sy3.R;  // 确保包名正确

public class xmldyActivity extends AppCompatActivity {
    private TextView tvTest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.menu_test);
        tvTest = findViewById(R.id.tv_test);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        TextView testText = findViewById(R.id.tv_test);

        int id = item.getItemId();
        if (id == R.id.font_small) {
            tvTest.setTextSize(10);
            return true;
        } else if (id == R.id.font_medium) {
            tvTest.setTextSize(16);
            return true;
        } else if (id == R.id.font_large) {
            tvTest.setTextSize(20);
            return true;
        } else if (id == R.id.menu_normal) {
            Toast.makeText(this, "你点击了普通菜单项", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.color_red) {
            tvTest.setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_dark));
            return true;
        } else if (id == R.id.color_black) {
            tvTest.setTextColor(ContextCompat.getColor(this, android.R.color.black));
            return true;
        } else {
            return super.onOptionsItemSelected(item);
        }
    }
}
