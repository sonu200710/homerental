package com.example.homerental;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity6b_gangapur extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6b_gangapur);
        recyclerView = findViewById(R.id.recyle16);
        searchView=findViewById(R.id.serchview16);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(MainActivity6b_gangapur.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList = new ArrayList<>();
        roomsList.add(new Rooms("18000", "SAMRAAT TROPICANO flats", "07796660216", "Samrat Tropicano, Gangapur Rd, Serene Meadows, Anandvalli, Nashik,", R.drawable.bgr1, R.drawable.map10));
        roomsList.add(new Rooms("15000", "Prabhu's ATLANTIS flats", "02532315137", "Near Wisdom High School, Right Canal Road, Swargiya Sitamai Savaliram Kale Marg, off Anandvalli, Rameshwar Nagar, Balawant Nagar, Nashik", R.drawable.bgr2, R.drawable.map10));
        roomsList.add(new Rooms("19000", "Ekaant flats", "02532573172", "2Q92+PHC, Gangapur Rd, near Gangajal Nursery, Atharv Colony, Savarkar Nagar, Nashik", R.drawable.bgr3, R.drawable.map10));
        roomsList.add(new Rooms("11000", "Samraat Apna Ghar flats", "07796660224", "Survey No. 49/1/2 50/2 Someshwar Satpur Link Road, Canal Road, behind Serene Meadows, Satpur Colony, Nashik", R.drawable.bgr4, R.drawable.map10));
        roomsList.add(new Rooms("21000", "D J Riva Meadows Apartment Condominium flats", "08055660044", "S.No. 49/3, near Ashoka Campus Canal Road, Gangapur Rd, behind Serene Meadows, Gangapur, Shiwar, Nashik ", R.drawable.bgr5, R.drawable.map10));
        roomAdapter1 = new roomAdapter(MainActivity6b_gangapur.this, roomsList);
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