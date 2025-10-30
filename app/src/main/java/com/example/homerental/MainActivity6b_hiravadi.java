package com.example.homerental;
import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity6b_hiravadi extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6b_hiravadi);
        recyclerView=findViewById(R.id.recyle15);
        searchView=findViewById(R.id.serchview30);
        LinearLayoutManager linearLayoutManager= new LinearLayoutManager(MainActivity6b_hiravadi.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList=new ArrayList<>();
        roomsList.add(new Rooms("14000"," Gomap flats"," 09881497001","cpm empire, Hirawadi Rd, opp. ssd nagar, Panchvati, Nashik,",R.drawable.bhira1,R.drawable.map10));
        roomsList.add(new Rooms("17500"," Shree Enclave flats","09766936666","Shiv Krupa Nagar, Hirawadi, Nashik,",R.drawable.bhira2,R.drawable.map10));
        roomsList.add(new Rooms("90000"," Archit Madhuban flats","09881687884","Makhmalabad Rd, Hirawadi, Makhmalabad Rd, Hirawadi,",R.drawable.bhira3,R.drawable.map10));
        roomsList.add(new Rooms("13700"," SAMRAAT GOKULDHAM SOCIETY, flats","07796660224","Samrat gokuldhar near by Hirawadi,",R.drawable.bhira4,R.drawable.map10));
        roomAdapter1=new roomAdapter(MainActivity6b_hiravadi.this,roomsList);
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
