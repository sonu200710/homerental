package com.example.homerental;

import static java.util.Locale.filter;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.ArrayAdapter;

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

public class MainActivity6ask extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6ask);
        recyclerView = findViewById(R.id.recyle4);
        searchView=findViewById(R.id.serch);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(MainActivity6ask.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList = new ArrayList<>();
        roomsList.add(new Rooms("2200", "Vaishnav Girls Hostels", "08147300661", "Vishwasnagar Road, Room No 6 Raje Appartment, Near By Bhaji Market and Bhaji Mraket, Near Bhaji Market and Nagare Chowk, Ashok Nagar", R.drawable.ask1, R.drawable.map10));
        roomsList.add(new Rooms("5100", "Smart girls hostel", "099708 67654", "Serve no.499/1, plot no 30, near Rajya Karmchari Udyan, Ashoknagar,", R.drawable.ask2, R.drawable.map10));
        roomsList.add(new Rooms("3400", "Sarvadnya girls hostel", "09372525926", "survey no 494, Sarvadnya girls hostel, Plot no 4b, Ashoknagar", R.drawable.ask3, R.drawable.map10));
        roomsList.add(new Rooms("2600", "Smart girls hostel", "09970867654", "Serve no.499/1, plot no 30, near Rajya Karmchari Udyan, Ashoknagar", R.drawable.ask4, R.drawable.map10));
        roomAdapter1 = new roomAdapter(MainActivity6ask.this, roomsList);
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



