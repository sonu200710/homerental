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

public class MainActivity6b_Shr_N extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6b_shr_n);
        recyclerView = findViewById(R.id.recyle19);
        searchView=findViewById(R.id.serchview19);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(MainActivity6b_Shr_N.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList = new ArrayList<>();
        roomsList.add(new Rooms("2200", "Shri Balaji Girls Hostel", "08814977777", "47/48, opp. to pharmacy college gate, near karvand naka, padmavati nagar, Shirpur,", R.drawable.krvn1, R.drawable.map10));
        roomsList.add(new Rooms("3400", "Borse Girls Hostel & Mess", "08329134272", "Borse House, Shri Padmavati Nagar, 35, Karvand Naka, Mandal, Shirpur ", R.drawable.krvn2, R.drawable.map10));
        roomAdapter1=new roomAdapter(MainActivity6b_Shr_N.this,roomsList);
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