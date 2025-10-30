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

public class MainActivity6 extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    SearchView searchView;
    List<Rooms> roomsList;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main6);
        recyclerView = findViewById(R.id.recyle);
        searchView=findViewById(R.id.serchview1);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(MainActivity6.this);
        recyclerView.setLayoutManager(linearLayoutManager);

        roomsList = new ArrayList<>();
        roomsList.add(new Rooms("2200", "JAIN HOSTEL", "9158217134", "abc", R.drawable.p1,R.drawable.map10));
        roomsList.add(new Rooms("3000", "S.R.Wagh Boy's Hostel", "09762105014", "xyz", R.drawable.h2,R.drawable.map10));
        roomsList.add(new Rooms("3500", "Hari Om Girls Hostel", "09922590049", "pqr", R.drawable.h3,R.drawable.map10));
        roomsList.add(new Rooms("4000", "R WAGH BOYS HOSTEL", "09762105014", "mno", R.drawable.h4,R.drawable.map10));
        roomsList.add(new Rooms("2600", "Vakratunda girls  Hostel", "8460223552", "Vakratunda girls hostel , K K ing college, geeta mala panchvati", R.drawable.h4,R.drawable.map10));

        roomAdapter1 = new roomAdapter(MainActivity6.this, roomsList);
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


