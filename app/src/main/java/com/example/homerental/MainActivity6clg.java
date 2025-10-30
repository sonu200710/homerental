package com.example.homerental;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity6clg extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6clg);
        recyclerView=findViewById(R.id.recyle4);
        searchView=findViewById(R.id.serchview4);
        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(MainActivity6clg.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList=new ArrayList<>();
        roomsList.add(new Rooms("2200","Dhandeep Girls Paying Guest Hoste","07507500770","Krishna banglow, Opposite Karmaveer Bhausaheb Hire School Front of Vasant Market Patil Lane, 1, College Rd, Nashik,",R.drawable.clg1,R.drawable.map10));
        roomsList.add(new Rooms("3100","Pramila Girls Hostel Nashik","08888465888","Plot No 4 Sr.No731 Laxmi Bunglow Manohar Colony, College Road Jogging Track, College Rd, beside Krishi Nagar, near Cycle Circle, Nashik,",R.drawable.clg2,R.drawable.map10));
        roomsList.add(new Rooms("3100","Jaswandi Ladies Hostel","02532571567","14, College Rd, Krishi Nagar, Nashik, Maharashtra 422005",R.drawable.clg3,R.drawable.map10));
        roomsList.add(new Rooms("2000","Vastudeep Hostel And Mess","07041592095","Food Zone Plot No 8 Manohar Nagar, Jogging Track Near Parijat Nagar Jogging Track Behing Hpt Colllege Manohar Colony, Krushi Nagar, College Road",R.drawable.clg4,R.drawable.map10));
        roomsList.add(new Rooms("4000","Shiv Beal Hostel","9762262272","Boys PG in Vijaynagar Colony,college road Nashik ",R.drawable.clg5,R.drawable.map10));
        roomsList.add(new Rooms("4100","Girija Girls Hostel","09326580056","College Rd, Model Colony, Canada Corner, Nashik, Maharashtra 422005",R.drawable.clg6,R.drawable.map10));



        roomAdapter1=new roomAdapter(MainActivity6clg.this,roomsList);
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

