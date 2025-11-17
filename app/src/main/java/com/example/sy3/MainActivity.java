package com.example.sy3;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.activity.ComponentActivity;

public class MainActivity extends ComponentActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnPage1 = findViewById(R.id.btnPage1);
        btnPage1.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, listViewActivity.class);
            startActivity(intent);
        });

        Button btnPage2 = findViewById(R.id.btnPage2);
        btnPage2.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, dialogActivity.class);
            startActivity(intent);
        });

        Button btnPage3 = findViewById(R.id.btnPage3);
        btnPage3.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, xmldyActivity.class);
            startActivity(intent);
        });

        Button btnPage4 = findViewById(R.id.btnPage4);
        btnPage4.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, actionmodeActivity.class);
            startActivity(intent);
        });
    }
}