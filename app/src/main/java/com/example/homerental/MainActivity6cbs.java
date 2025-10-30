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

public class MainActivity6cbs extends AppCompatActivity {

    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6cbs);
        recyclerView=findViewById(R.id.recyle6);
       searchView=findViewById(R.id.serchview6);
        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(MainActivity6cbs.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList=new ArrayList<>();
        roomsList.add(new Rooms("2200","Sakhi ladies hostel","09422263433","5,Mangal nagar, Gangapur Rd, near pramod mahajan garden,Nashik",R.drawable.cbs1,R.drawable.map10));
        roomsList.add(new Rooms("2100","Madhurath Ladies Hostel","09423521404","Gangapur Rd, Shreerang Nagar, Nashik",R.drawable.cbs2,R.drawable.map10));
        roomsList.add(new Rooms("3400","Vastudeep Hostel room","09764777743","Samartha Nagar, Parijat Nagar, Nashik",R.drawable.cbs3,R.drawable.map10));
        roomsList.add(new Rooms("2600","Adarsh Boy's Hostel","07719830507","Flat No - 7,8 Anand Sawali Appartment,Pumping Station Road, Infront Of Akash Byjus Classes,Opp.Body Master Gym, Near Vidya Vikas Circle,Nashik",R.drawable.cbs4,R.drawable.map10));
        roomAdapter1=new roomAdapter(MainActivity6cbs.this,roomsList);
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