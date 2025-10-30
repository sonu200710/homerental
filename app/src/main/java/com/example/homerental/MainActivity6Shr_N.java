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

public class MainActivity6Shr_N extends AppCompatActivity {
    RecyclerView recyclerView;
    roomAdapter roomAdapter1;
    List<Rooms> roomsList;
    SearchView searchView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_activity6_shr_n);
        recyclerView = findViewById(R.id.recyle8);
        searchView=findViewById(R.id.serchview8);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(MainActivity6Shr_N.this);
        recyclerView.setLayoutManager(linearLayoutManager);
        roomsList=new ArrayList<>();
        roomsList.add(new Rooms("1700", "Ajinkya Boys Hostel", "09421524505", "House No. 51, Pitreshwer Colony, Swami Vivekanand Nagar, Shirpur, Maharashtra 425405,", R.drawable.nim1,R.drawable.map10));
        roomsList.add(new Rooms("2600", "SWARKUNJ Hostel", "7774578567", "PLOT NO 27A, PADAMAVATI NAGAR, Mandal, Shirpur, Maharashtra 425405,", R.drawable.nim2,R.drawable.map10));
        roomsList.add(new Rooms("3000", "Hare Krishna hostel", "07588629775", "Infront of R.C.Patel.Institute of Technology, 65, Swami Vivekananda nagar, Pitreshwer Colony, Swami Vivekanand Nagar, Shirpur,", R.drawable.nim3,R.drawable.map10));
        roomsList.add(new Rooms("2800", "BHMS girls hostel", "09617658633", "9V7H+QM7, Swami Vivekanand Nagar, Shirpur, Maharashtra 425405,", R.drawable.nim4,R.drawable.map10));
        roomsList.add(new Rooms("2000", "SES Ladies Hostel", "7774572367", "9V5G+H99, New Ganesh Colony, Shirpur, Maharashtra 425405", R.drawable.nim5,R.drawable.map10));
        roomAdapter1=new roomAdapter(MainActivity6Shr_N.this,roomsList);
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
