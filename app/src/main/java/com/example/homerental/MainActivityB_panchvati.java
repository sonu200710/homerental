package com.example.homerental;

import android.annotation.SuppressLint;
import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;

import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivityB_panchvati extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_bpanchvati);
        recyclerView=findViewById(R.id.recyle1);
        searchView=findViewById(R.id.serchview1);
        LinearLayoutManager linearLayoutManager =new LinearLayoutManager(MainActivityB_panchvati.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList=new ArrayList<>();
        roomsList.add(new Rooms("8000","DREAM CASTLE flats","09923005560","Shop No 1, Dream Castel, 12, Makhmalabad Rd, near Janta Chauk, Pankaj Colony, Panchavati, Nashik,",R.drawable.bp1,R.drawable.map10));
        roomsList.add(new Rooms("9000","BHAVIK ARINA Apartment","08007333360","Bhavik Arina Apartment, Near Dream Castle, Madhuban Colony, Panchavati, Nashik,",R.drawable.bp2,R.drawable.map10));
        roomsList.add(new Rooms("11000","Jategaonkar Vivara,dhikale Nagar,panchavti","09923003330","New Sanket Glas, PANCHAVATI, Panchavati, Nashik,",R.drawable.bp3,R.drawable.map10));
        roomsList.add(new Rooms("14000","Parksyde Homes","07350507111","Off, Mumbai - Agra Hwy, opp. Rashbihari International school, Pagar Mala, Annex, Adgaon Naka, Panchavati, Nashik,",R.drawable.bp4,R.drawable.map10));
        roomsList.add(new Rooms("16000","Avadh Utopia flat","08484846363","Avadh Utopia, Makhmalabad Rd, Ganesh Nagar, Radha nagar, Panchavati,Nashik,",R.drawable.bp5,R.drawable.map10));
        roomsList.add(new Rooms("17500","Tirumala heights flat","09850798777","2Q4X+W6Q, Panchavati, Nashik, Maharashtra 422003,",R.drawable.bp6,R.drawable.map10));
        roomAdapter1=new roomAdapter(MainActivityB_panchvati.this,roomsList);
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

