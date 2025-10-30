package com.example.homerental;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity6b_ashok extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6b_ashok);
        recyclerView=findViewById(R.id.recyle13);
        searchView=findViewById(R.id.serchview13);
        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(MainActivity6b_ashok.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList=new ArrayList<>();
        roomsList.add(new Rooms("19000"," Anmol Nayantara City One flats"," 09145000900","XQQC+MX5, near Durvankur Lawns, Radha Vasudev Batavia Nagar, Govind Nagar, Nashik,",R.drawable.bask1,R.drawable.map10));
        roomsList.add(new Rooms("8500"," D J Riva Meadows Apartment  flats","08055660044"," 49/3, near Ashoka Campus Canal Road, Gangapur Rd, behind Serene Meadows,ask, Gangapur,",R.drawable.bask2,R.drawable.map10));
        roomsList.add(new Rooms("12000"," Archit Madhuban flats","09881687884","Makhmalabad Rd, Hirawadi, Makhmalabad Rd, Hirawadi,",R.drawable.bhira3,R.drawable.map10));
        roomsList.add(new Rooms("15700"," SAMRAAT GOKULDHAM SOCIETY, flats","07796660224","Samrat gokuldhar near by Hirawadi,",R.drawable.bhira4,R.drawable.map10));
        roomAdapter1=new roomAdapter(MainActivity6b_ashok.this,roomsList);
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




