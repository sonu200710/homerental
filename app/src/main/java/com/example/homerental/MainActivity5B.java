package com.example.homerental;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;

public class MainActivity5B extends AppCompatActivity {
    pageAdapter1 pg;


    @SuppressLint({"MissingInflatedId", "NonConstantResourceId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity5_b);
        ViewPager viewPager=findViewById(R.id.viewpager7);
        TabLayout tabLayout=findViewById(R.id.tablayout1);
        tabLayout.setupWithViewPager(viewPager);

   pg=new pageAdapter1(getSupportFragmentManager());

        viewPager.setAdapter(pg);



    }
}