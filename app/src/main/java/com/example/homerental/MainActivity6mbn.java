package com.example.homerental;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity6mbn extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6mbn);
        recyclerView=findViewById(R.id.recyle2);
        searchView=findViewById(R.id.serchview24);
        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(MainActivity6mbn.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList=new ArrayList<>();
        roomsList.add(new Rooms("2200","PG Hostel for Girls and Boys","08007273488","Swarsangam Apt, Navshakti Chowk, Mumbai Naka, Bhagwant Nagar, Bhabhanagar, Nashik, Maharashtra 422011",R.drawable.mbn1,R.drawable.map10));
        roomsList.add(new Rooms("3500","MyNest Service Appartment hostels","09921515431","Plot No. 2, Survay No. 780, New, Tidke Colony, Nashik",R.drawable.mbn2,R.drawable.map10));
        roomsList.add(new Rooms("2900","Swami Girls and Boys' Hostel","07378522293","Thakkar retreat, B -8, Gangapur Rd, near Hanuman temple, Ashwin Nagar, Shreerang Nagar, Nashik",R.drawable.mbn3,R.drawable.map10));


        roomAdapter1=new roomAdapter(MainActivity6mbn.this,roomsList);
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(roomAdapter1);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filter(newText);
                return false;
            }
        });


    }

    private void filter(String newText) {
        List<Rooms>filteredList=new ArrayList<>();
        for (Rooms item:roomsList){
            if (item.getName().toLowerCase().contains(newText.toLowerCase())){
                filteredList.add(item);
            }
        }
        roomAdapter1.filterList(filteredList);
    }
}