package com.example.homerental;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity6Shr_k extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6_shr_k);
        recyclerView = findViewById(R.id.recyle7);
        searchView=findViewById(R.id.serchview7);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(MainActivity6Shr_k.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList=new ArrayList<>();
        roomsList.add(new Rooms("2200", "Shri Balaji Girls Hostel", "08814977777", "47/48, opp. to pharmacy college gate, near karvand naka, padmavati nagar, Shirpur,", R.drawable.krvn1,R.drawable.map10));
        roomsList.add(new Rooms("3400", "Borse Girls Hostel & Mess", "08329134272", "Borse House, Shri Padmavati Nagar, 35, Karvand Naka, Mandal, Shirpur ", R.drawable.krvn2,R.drawable.map10));
        roomsList.add(new Rooms("1800", "SES Boys Hostel", "7774853869", " New Ganesh Colony, Shirpur-Warwade, Shirpur, Maharashtra 425405", R.drawable.krvn4,R.drawable.map10));
        roomsList.add(new Rooms("2100", "Bhairavnath Complex Hostel", "094232 39933", "Karvand Naka, Shirpur, Maharashtra 425405", R.drawable.krvn3,R.drawable.map10));
        roomAdapter1 = new roomAdapter(MainActivity6Shr_k.this, roomsList);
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