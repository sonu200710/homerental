package com.example.homerental;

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

public class MainActivity6b_Shr_k extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6b_shr_k);
        recyclerView=findViewById(R.id.recyle18);
        searchView=findViewById(R.id.serchview18);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(MainActivity6b_Shr_k.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList = new ArrayList<>();
        roomsList.add(new Rooms("12000", "Sulax Apartment flats", "09209405602", "Balaji Nagar, Karvand Rd, Naka, Shirpur,", R.drawable.bkrvn1,R.drawable.map10));
        roomsList.add(new Rooms("13400", "BSai Prasad Home flats", "09923005560", "Balaji Nagar, 7 A, Karvand Rd, Vidyavihar Colony, Naka, Shirpur", R.drawable.bkrvn2,R.drawable.map10));
        roomsList.add(new Rooms("15000", "Shiv parvati colony aprt flats", "7775634784", "add --9V4R+445, Mandal, Shirpur, Maharashtra ,", R.drawable.bkrvn3,R.drawable.map10));
        roomAdapter1=new roomAdapter(MainActivity6b_Shr_k.this,roomsList);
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