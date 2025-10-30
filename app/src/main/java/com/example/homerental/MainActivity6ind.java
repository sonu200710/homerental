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

public class MainActivity6ind extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6ind);
        recyclerView=findViewById(R.id.recyle6);
        searchView=findViewById(R.id.serchview23);
        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(MainActivity6ind.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList=new ArrayList<>();
        roomsList.add(new Rooms("2200","S P Home Stay Girls hostel","09657515633","Opposite, Mahila Bank Rd, near Jogging Track, Yogeshwar Colony, Indira Nagar, Nashik,",R.drawable.ind1,R.drawable.map10));
        roomsList.add(new Rooms("3400","Nashik Student PG / HOSTEL, Girls and Women Paying Guest House","09890721578","Banglo No. 25, opp. Silver plaza Building, back side of indiranagar ",R.drawable.ind2,R.drawable.map10));
        roomsList.add(new Rooms("2600","SAWANT HOSTE","08888830498","Sawata Mali Rd, Suchita Nagar, Deepali Nagar,indira nagar, Nashik,",R.drawable.ind3,R.drawable.map10));
        roomAdapter1=new roomAdapter(MainActivity6ind.this,roomsList);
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