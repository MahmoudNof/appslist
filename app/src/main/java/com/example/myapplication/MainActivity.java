package com.example.myapplication;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    AppAdapter adapter;
    ArrayList<AppModel> appList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("My Apps");

        recyclerView = findViewById(R.id.recyclerView);

        // Layout Manager
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Data
        appList = new ArrayList<>();

        appList.add(new AppModel("WhatsApp", R.drawable.whatsapp));
        appList.add(new AppModel("Telegram", R.drawable.telegram));
        appList.add(new AppModel("Instagram", R.drawable.instagram));
        appList.add(new AppModel("TikTok", R.drawable.tiktok));
        appList.add(new AppModel("Bank of Palestine", R.drawable.bank));
        appList.add(new AppModel("Duolingo", R.drawable.duolingo));
        appList.add(new AppModel("YouTube", R.drawable.youtube));
        appList.add(new AppModel("Facebook", R.drawable.facebook));
        appList.add(new AppModel("Binance", R.drawable.binance));
        appList.add(new AppModel("PayPal", R.drawable.paypal));

        // Adapter
        adapter = new AppAdapter(appList);
        recyclerView.setAdapter(adapter);
    }
}