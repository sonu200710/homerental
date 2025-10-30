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

public class MainActivity6b_clg extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6b_clg);
        recyclerView=findViewById(R.id.recyle17);
        searchView=findViewById(R.id.serchview22);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(MainActivity6b_clg.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomAdapter1=new roomAdapter(MainActivity6b_clg.this,roomsList);
        roomsList=new ArrayList<>();
        roomsList.add(new Rooms("14000"," RUSHIRAJ MANJULA flats "," 09209405602","RUSHIRAJ MANJULA, PATIL LANE NO - 3, College Rd, Canada Corner,",R.drawable.bclg1,R.drawable.map10));
        roomsList.add(new Rooms("17500"," DREAM CASTLE flats","09923005560","Shop No 1, Dream Castel, 12, Makhmalabad Rd, near Janta Chauk, Pankaj Colony, Panchavati,",R.drawable.bclg2,R.drawable.map10));
        roomsList.add(new Rooms("90000"," 3BHK Service appartment collage road ","09370270028","701, Garden court appartment, Vese Mala,college road, Canada Corner, Nashik",R.drawable.bclg3,R.drawable.map10));
        roomAdapter1=new roomAdapter(MainActivity6b_clg.this,roomsList);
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