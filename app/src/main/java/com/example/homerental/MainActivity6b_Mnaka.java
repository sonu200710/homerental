package com.example.homerental;
import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
public class MainActivity6b_Mnaka extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
  SearchView searchView;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6b_mnaka);
        recyclerView = findViewById(R.id.recyle11);
        searchView=findViewById(R.id.serchview20);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(MainActivity6b_Mnaka.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList = new ArrayList<>();
        roomsList.add(new Rooms("10000", " SAMRAAT NUCLEUS flats", " 02536663333", "Bhabha Nagar, Mumbai Naka, Bhagwant Nagar, Dr.Homi Bhabha Nagar, Nashik,", R.drawable.bmbn1,R.drawable.map10));
        roomsList.add(new Rooms("13000", " Amodini Apartment - Ravi Mahajan Builders & Developers flats", "  09011076019", "Gurudwara Road, opp. Kalika Darshan Apartment Road, near Jain Temple & Gurudwara, Shingada Talav, Mumbai Naka, Renuka Nagar,", R.drawable.bmbn2,R.drawable.map10));
        roomsList.add(new Rooms("20000", " Lalit Roongta Group flats", " 07770002222", "9th Floor, Roongta Supremus, Near Chandak Circle, Shri Hari Narayan Kute Marg, Tidke Colony, Nashik, ", R.drawable.bmbn3,R.drawable.map10));
        roomsList.add(new Rooms("13000", " Ravi Mahajan  flats", " 09011076019", "109, 113 to 116, The Presidency, Old Agra Rd, near Janlaxmi Co-op Bank, Gadkari Chowk, Matoshree Nagar,", R.drawable.bmbn4,R.drawable.map10));
        roomAdapter1 = new roomAdapter(MainActivity6b_Mnaka.this, roomsList);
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