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

public class MainActivity6gr extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6gr);
        recyclerView=findViewById(R.id.recyle3);
        searchView=findViewById(R.id.serchview3);
        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(MainActivity6gr.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList=new ArrayList<>();
        roomsList.add(new Rooms("2200","Matruchaya Paying Guest House -Boy's Hostel Nashik","08087277949","Shop No. 2, Sharmila Apartment, Gangapur Rd, Old Gangapur Naka, Nashik, Maharashtra 422005",R.drawable.gr1,R.drawable.map10));
        roomsList.add(new Rooms("1900","Sushila Girls Paying Guest Hostel","08460820235","Kamal Row Housing Society, Opposite Vigneshwar Ganpati Mandir, Gangapur Road",R.drawable.gr2,R.drawable.map10));
        roomsList.add(new Rooms("4500","Shripad Hostel","08401198497","Shripad Hostel, Near Kusumagraj Samarak, Opposite Vidya Vikas Hospital, Gangapur Road",R.drawable.gr3,R.drawable.map10));
        roomsList.add(new Rooms("5600","Hostello India","08460301113","Ganga Apartment, Lokmanya Nagar, Near Pramod Mahajan Garden, Gangapur Road",R.drawable.gr4,R.drawable.map10));
        roomsList.add(new Rooms("3600","Lone Girls Hostel","09822649114","Lone Pride, Thakare Bunglow, Gangapur Rd, Old Pandit Colony, Pandit Colony, Nashik, Maharashtra 422005",R.drawable.gr5,R.drawable.map10));
        roomsList.add(new Rooms("4300","Sai Vihar Girls Hostel","088885 46524","Gangapur road, Pumping Station Rd, near ShivDarshan Dairy, opp. to Geetanjai CHS Hall, Nashik",R.drawable.gr6,R.drawable.map10));

        roomAdapter1=new roomAdapter(MainActivity6gr.this,roomsList);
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
