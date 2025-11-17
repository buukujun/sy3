package com.example.sy3;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class listViewActivity extends AppCompatActivity {
    private ListView listView;
    private String[] animalNames = {"Lion","Tiger","Monkey","Dog","Cat","Elephant"};
    private int[] animalImages = {R.drawable.lion,R.drawable.tiger,R.drawable.monkey,R.drawable.dog,R.drawable.cat,R.drawable.elephant};

    private Button buttonButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.list_view);

        listView = findViewById(R.id.list_view);

        buttonButton = findViewById(R.id.bottom_button);

        List<Map<String, Object>> data = new ArrayList<>();
        for (int i = 0; i < animalNames.length; i++) {
            Map<String, Object> item = new HashMap<>();
            item.put("name", animalNames[i]);
            item.put("image", animalImages[i]);
            data.add(item);
        }

        SimpleAdapter adapter = new SimpleAdapter(this,data,R.layout.listitem,
                new String[]{"name","image"},
                new int[]{R.id.animal_name,R.id.animal_image});

        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedAnimal = animalNames[position];
                Toast.makeText(listViewActivity.this,"Selected:" + selectedAnimal,
                        Toast.LENGTH_SHORT).show();

                sendNotification(selectedAnimal);

                buttonButton.setText(selectedAnimal);

                listView.setItemChecked(position, true);
            }
        });

        //按钮事件
        buttonButton = findViewById(R.id.bottom_button);
        buttonButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(listViewActivity.this, "selectedAnimal", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void sendNotification(String animalName) {
        NotificationManager notificationManager =
                (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        String channelId = "channel_id";

        // Android 8.0 及以上必须创建通知渠道
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence channelName = "Animal Notifications";
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel channel = new NotificationChannel(channelId, channelName, importance);
            notificationManager.createNotificationChannel(channel);
        }

        // 创建点击通知后打开的 Intent
        Intent intent = new Intent(this, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                this,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        // 构建 Notification
        Notification notification = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            notification = new Notification.Builder(this, channelId)
                    .setSmallIcon(R.mipmap.ic_launcher)
                    .setContentTitle("Selected Animal")
                    .setContentText("You selected: " + animalName)
                    .setContentIntent(pendingIntent)
                    .setAutoCancel(true)
                    .build();
        }

        // 发送通知
        notificationManager.notify(1, notification);
    }
}