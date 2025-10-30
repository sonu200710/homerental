package com.example.homerental.fragment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.Toast;


import com.example.homerental.DAdapter;
import com.example.homerental.MainActivity4;
import com.example.homerental.MainActivity5;
import com.example.homerental.MainActivity5B;
import com.example.homerental.MainActivity6;
import com.example.homerental.R;
import com.example.homerental.login2;
import com.google.firebase.auth.FirebaseAuth;


public class homeFragment extends Fragment {
    GridView gridView;
    DAdapter adapter;
    String[] s= {"Hostels","PG Room"};
    Toolbar toolbar;
    int[] image = {R.drawable.hostelsss,R.drawable.house};



    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        gridView=view.findViewById(R.id.gridview1);
        toolbar=view.findViewById(R.id.toolbar);
        adapter=new DAdapter(getActivity(), image, s);
        gridView.setAdapter(adapter);
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (position==0){
                    Intent intent=new Intent(getActivity(), MainActivity5.class);
                    getContext().startActivity(intent);
                }
                if (position==1){
                    Intent intent=new Intent(getActivity(), MainActivity5B.class);
                    getContext().startActivity(intent);
                }

            }
        });

        toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                int itemid=item.getItemId();
                if (itemid==R.id.admin){
                    Intent intent=new Intent(getActivity(), MainActivity5.class);
                    getContext().startActivity(intent);

                } else if (itemid==R.id.lagout)
                {
                    FirebaseAuth.getInstance().signOut();
                    Intent intent2=new Intent(getActivity(), login2.class);
                    intent2.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    intent2.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    getContext().startActivity(intent2);


                }
                else {
                    return true;
                }
                return true;
            }
        });


        return view;
    }


    }


