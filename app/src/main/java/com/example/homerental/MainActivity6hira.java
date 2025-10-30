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

public class MainActivity6hira extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6hira);
        recyclerView=findViewById(R.id.recyle5);
        searchView=findViewById(R.id.serchview5);
        LinearLayoutManager linearLayoutManager=new LinearLayoutManager(MainActivity6hira.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList=new ArrayList<>();
        roomsList.add(new Rooms("2200","Shreeja boys hostel nashik","09552863100","Hirawadi, Nashik, Maharashtra 422003",R.drawable.hira1,R.drawable.map10));
        roomsList.add(new Rooms("5100","Amrutvel Hostel","07028018666","Ganesh Colony, Mirta Data road, Swaminarayan nagar, Nashik, Maharashtra 422003",R.drawable.hira2,R.drawable.map10));
        roomsList.add(new Rooms("3400","Arihant girls hostel","09545141234","Mumbai - Agra Hwy, near k.k.wagh college of engineering, near apollo hospital, Matrudarshan Colony, Nashik",R.drawable.hira3,R.drawable.map10));
        roomsList.add(new Rooms("2900","Vakratunda Girls Hostel","08208229871","S.No-279, Gite mada, Plot No-11, behind KK Wagh Engineering Collage, Panchavati, Amrutdham, Nashik",R.drawable.hira4,R.drawable.map10));
        roomsList.add(new Rooms("4100","Shri Maheshwari Vidyarthi Bhavan and Hostel","02532574054","2Q2G+RV5, Sharanpur Rd, Old Pandit Colony, Police Staff Colony, Nashik",R.drawable.hira5,R.drawable.map10));
        roomAdapter1=new roomAdapter(MainActivity6hira.this,roomsList);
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