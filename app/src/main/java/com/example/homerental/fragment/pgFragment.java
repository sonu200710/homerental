package com.example.homerental.fragment;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.SearchView;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.homerental.R;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnSuccessListener;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.Executor;


public class pgFragment extends Fragment implements OnMapReadyCallback {
    private GoogleMap googleMap1;
    private SearchView searchView;
    private   FusedLocationProviderClient fusedLocationClient;
    private Marker currentLocationMarker;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_pg, container, false);
            searchView=view.findViewById(R.id.searchView);
            fusedLocationClient = LocationServices.getFusedLocationProviderClient(getActivity());

            SupportMapFragment mapFragment = (SupportMapFragment) getChildFragmentManager().findFragmentById(R.id.map1);


            if (mapFragment != null)
                mapFragment.getMapAsync(this);

            setupSearchView();
        return view;
    }




    @Override
        public void onMapReady(@NonNull GoogleMap googleMap) {
         googleMap1=googleMap;

            googleMap.getUiSettings().setZoomControlsEnabled(true);

            // Show current location
            if (ActivityCompat.checkSelfPermission(getActivity(), android.Manifest.permission.ACCESS_FINE_LOCATION)
                    == PackageManager.PERMISSION_GRANTED) {
                googleMap.setMyLocationEnabled(true);
                showCurrentLocation();
            } else {
                ActivityCompat.requestPermissions(getActivity(), new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION}, 101);
            }
        }

        private void showCurrentLocation() {


            if (ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                // TODO: Consider calling
                //    ActivityCompat#requestPermissions
                // here to request the missing permissions, and then overriding
                //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                //                                          int[] grantResults)
                // to handle the case where the user grants the permission. See the documentation
                // for ActivityCompat#requestPermissions for more details.
                return;
            }
            fusedLocationClient.getLastLocation().addOnSuccessListener(new OnSuccessListener<Location>() {
                @Override
                public void onSuccess(Location location) {

                    if (location != null) {
                        LatLng currentLatLng = new LatLng(location.getLatitude(), location.getLongitude());
                        if (currentLocationMarker != null) currentLocationMarker.remove();
                        currentLocationMarker = googleMap1.addMarker(
                                new MarkerOptions().position(currentLatLng).title("Your Location"));
                        googleMap1.moveCamera(CameraUpdateFactory.newLatLngZoom(currentLatLng, 14));
                    }
                }

            });
        }
        private void setupSearchView() {
            searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                @Override public boolean onQueryTextSubmit(String query) {
                    searchLocation(query);
                    return true;
                }
                @Override public boolean onQueryTextChange(String newText) {
                    return false;
                }
            });
        }
        private void searchLocation(String locationName) {
            Geocoder geocoder = new Geocoder(getActivity());
            try {
                List<Address> addressList = geocoder.getFromLocationName(locationName, 1);
                if (!addressList.isEmpty()) {
                    Address address = addressList.get(0);
                    LatLng latLng = new LatLng(address.getLatitude(), address.getLongitude());
                    googleMap1.addMarker(new MarkerOptions().position(latLng).title(locationName));
                    googleMap1.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 12));
                } else {
                    Toast.makeText(getActivity(), "Location not found", Toast.LENGTH_SHORT).show();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        @Override
        public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
            super.onRequestPermissionsResult(requestCode, permissions, grantResults);
            if (requestCode == 101 && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                onMapReady(googleMap1);
            } else {
                Toast.makeText(getActivity(), "Permission denied", Toast.LENGTH_SHORT).show();
            }
        }

    }