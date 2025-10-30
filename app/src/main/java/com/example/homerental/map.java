package com.example.homerental;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class map extends AppCompatActivity implements OnMapReadyCallback {
    GoogleMap googleMap1,googleMap2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);
        SupportMapFragment mapFragment=(SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.fragmentContainerView2);
        if (mapFragment!=null){
            mapFragment.getMapAsync(map.this);
        }
        else {
            Log.e("mapsActivity","Error: MapFragment is null");
            }
        }


    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {

        googleMap1=googleMap;


        LatLng latLng=new LatLng(20.007717008303338, 73.78768910291888);
        LatLng latLng1=new LatLng(20.019996561259962, 73.82823883207807);
        LatLng latLng2=new LatLng(20.003148177764455, 73.80452718765973);
        LatLng latLng3=new LatLng(20.018685898298557, 73.8284039772398);
        LatLng latLng4=new LatLng(20.01816252217414, 73.823793325704);
        LatLng latLng5=new LatLng(20.019693505986286, 73.8173414533807);
        LatLng latLng6=new LatLng(20.0132767722376, 73.8186068380045);
        LatLng latLng7=new LatLng(20.013350360999443, 73.81995320946464);
        LatLng latLng8=new LatLng(20.011805033793365, 73.8223873745932);
        LatLng latLng9=new LatLng(20.002181047096812, 73.77752001194081);
        LatLng latLng10=new LatLng(19.990704105760816, 73.71048971490224);
        LatLng latLng11=new LatLng(19.9911412374732, 73.71474677723904);
        LatLng latLng12=new LatLng(19.98923040466778, 73.71567049962813);
        LatLng latLng13=new LatLng(20.007656234003893, 73.77120263987787);
        LatLng latLng14=new LatLng(20.010072157941185, 73.76985068035022);
        LatLng latLng15=new LatLng(20.011445973358963, 73.76896492636307);
        LatLng latLng16=new LatLng(20.01002174801114, 73.7700652579362);
        LatLng latLng17=new LatLng(20.005419256283812, 73.77824943715365);
        LatLng latLng18=new LatLng(20.012605501601776, 73.76678274407712);
        LatLng latLng19=new LatLng(20.00840788016919, 73.7737806776505);
        LatLng latLng20=new LatLng(20.011373420677117, 73.77008645960846);
        LatLng latLng21=new LatLng(20.004360427116886, 73.75790451492954);
        LatLng latLng22=new LatLng(20.012073073013042, 73.76731395371915);
        LatLng latLng23=new LatLng(20.00616841193437, 73.77064972569059);
        LatLng latLng24=new LatLng(20.003786062161126, 73.75749219814413);
        LatLng latLng25=new LatLng(20.006258883662813, 73.75977116194896);
        LatLng latLng26=new LatLng(20.00433018772619, 73.75761483325512);
        LatLng latLng27=new LatLng(20.015606287508046, 73.84154574113954);
        LatLng latLng28=new LatLng(20.007115137139316, 73.75890621400802);
        LatLng latLng29=new LatLng(19.987365396369864, 73.78912426169904);
        LatLng latLng30=new LatLng(19.99154693624022, 73.77061133572423);
        LatLng latLng31=new LatLng(20.009126774522052, 73.77235133985141);
        LatLng latLng32=new LatLng(19.97720036440821, 73.78148617181775);
        LatLng latLng33=new LatLng(19.976302266516203, 73.79149410780808);
        LatLng latLng34=new LatLng(19.97978828523627, 73.78249540454112);
        LatLng latLng35=new LatLng(21.355172855090593, 74.8934820693363);
        LatLng latLng36=new LatLng(21.355000521008442, 74.89368662330227);
        LatLng latLng37=new LatLng(21.362135651006053, 74.87811691273761);
        LatLng latLng38=new LatLng(21.354200489428692, 74.88897435052654);
        LatLng latLng39=new LatLng(21.360634273143706, 74.8807287986188);
        LatLng latLng40=new LatLng(21.354313166198168, 74.89351135109165);
        LatLng latLng41=new LatLng(21.3601361593648, 74.87958776056522);
        LatLng latLng42=new LatLng(21.364733094594893, 74.8795173306224);
        LatLng latLng43=new LatLng(21.359294449859238, 74.87634306097875);
        LatLng latLng44=new LatLng(20.337514211599007, 74.46264738490692);
        LatLng latLng45=new LatLng(20.018110304247713, 73.78998699464539);
        LatLng latLng46=new LatLng(20.006671337807266, 73.79803027700511);
        LatLng latLng47=new LatLng(20.015980301971066, 73.8341167811696);
        LatLng latLng48=new LatLng(20.019828567678406, 73.78891033058548);
        LatLng latLng49=new LatLng(20.00753916639861, 73.79844097051667);
        googleMap1.addMarker(new MarkerOptions().position(latLng).title("Marker in Jain hostel nasik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng1).title("Marker in S.R.Wagh Boy's Hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng2).title("Marker in Hari Om Girls Hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng3).title("Marker in R Wagh Boys Hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng4).title("Marker in Vakratunda Girls Hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng5).title("Marker in Shreeja boys hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng6).title("Marker in Amrutvel Hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng7).title("Marker in Arihant girls hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng8).title("Marker in Vakratunda girls hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng9).title("Marker in Shri Maheshvari Vidyarathi Bhavan hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng10).title("Marker in Vaishanv girls hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng11).title("Marker in Smart girls hostel nsshik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng12).title("Marker in Sarvandya girls hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng13).title("Marker in Matruchaya paying guset house nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng14).title("Marker in Sushila girls paying girls nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng15).title("Marker in Shripad hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng16).title("Marker in Hostello india in nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng17).title("Marker in Lone girls hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng18).title("Marker in Sai Vihar girls hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng19).title("Marker in Sakhi ladies hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng20).title("Marker in Madhurath ladies hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng21).title("Marker in Vastudeep hostel room nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng22).title("Marker in Aadarsh boys hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng23).title("Marker in Dhandeep ghirls playing hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng24).title("Marker in Pramila girls hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng25).title("Marker in Jaswandi ladies hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng26).title("Marker in Vastudeep hostel in college road , nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng27).title("Marker in Shiv Beal hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng28).title("Marker in Girija girls hostel nashik"));
        googleMap1.addMarker(new MarkerOptions().position(latLng29).title("Marker in PG hostel for girls and boys"));
        googleMap1.addMarker(new MarkerOptions().position(latLng30).title("Marker in MyNest service Appaartment hostels"));
        googleMap1.addMarker(new MarkerOptions().position(latLng31).title("Marker in Swami girls and boys hostel"));
        googleMap1.addMarker(new MarkerOptions().position(latLng32).title("Marker in S P home stay girls hostel"));
        googleMap1.addMarker(new MarkerOptions().position(latLng33).title("Marker in Nashik student PG , hostel"));
        googleMap1.addMarker(new MarkerOptions().position(latLng34).title("Marker in Sawant hostel"));
        googleMap1.addMarker(new MarkerOptions().position(latLng35).title("Marker in Shri balaji girls hostel shirpur"));
        googleMap1.addMarker(new MarkerOptions().position(latLng36).title("Marker in Borse girls hostel and mess shirpur"));
        googleMap1.addMarker(new MarkerOptions().position(latLng37).title("Marker in SES boys hostel shirpur"));
        googleMap1.addMarker(new MarkerOptions().position(latLng38).title("Marker in Bhairavnath complex in hostel shirpur"));
        googleMap1.addMarker(new MarkerOptions().position(latLng39).title("Marker in Ajinkya boys hostel shirpur"));
        googleMap1.addMarker(new MarkerOptions().position(latLng40).title("Marker in SWARKUNJ hostel shirpur"));
        googleMap1.addMarker(new MarkerOptions().position(latLng41).title("Marker in hare krishna hostel shirpur"));
        googleMap1.addMarker(new MarkerOptions().position(latLng42).title("Marker in BHMS grils hostel shirpur"));
        googleMap1.addMarker(new MarkerOptions().position(latLng43).title("Marker in SES ladies hostel shirpur"));
        googleMap1.addMarker(new MarkerOptions().position(latLng44).title("Marker in Dream castle flats"));
        googleMap1.addMarker(new MarkerOptions().position(latLng45).title("Markre in bhavik arina apart flat"));
        googleMap1.addMarker(new MarkerOptions().position(latLng46).title("Marker in Jategaonkar Vivara dhikale nagar flat"));
        googleMap1.addMarker(new MarkerOptions().position(latLng47).title("Marker in Parksyde homes"));
        googleMap1.addMarker(new MarkerOptions().position(latLng48).title("Marker in Avadh Utopia flat"));
        googleMap1.addMarker(new MarkerOptions().position(latLng49).title("Marker in Tirumala heights flats"));
        googleMap1.moveCamera(CameraUpdateFactory.newLatLng(latLng));
    }
}
