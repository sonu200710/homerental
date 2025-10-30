package com.example.homerental.fragment2;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.Toast;

import com.example.homerental.MainActivity6;
import com.example.homerental.MainActivity6ask;
import com.example.homerental.MainActivity6b_Mnaka;
import com.example.homerental.MainActivity6b_ashok;
import com.example.homerental.MainActivity6b_clg;
import com.example.homerental.MainActivity6b_gangapur;
import com.example.homerental.MainActivity6b_hiravadi;
import com.example.homerental.MainActivity6cbs;
import com.example.homerental.MainActivity6clg;
import com.example.homerental.MainActivity6gr;
import com.example.homerental.MainActivity6hira;
import com.example.homerental.MainActivity6ind;
import com.example.homerental.MainActivity6mbn;
import com.example.homerental.MainActivityB_panchvati;
import com.example.homerental.R;
import com.example.homerental.fragment1.nAdapter;


public class nashikFragment_flat extends Fragment {

    GridView gridView;
    nAdapter adapter1;


    int[] i={R.drawable.panchavati,R.drawable.hiravadi,R.drawable.ashoknagar,R.drawable.gangapurroad,R.drawable.clgroad,R.drawable.mbn90,};



    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_nashik_flat, container, false);


        gridView = view.findViewById(R.id.gridview3);
        adapter1 = new nAdapter(getActivity(), i);
        gridView.setAdapter(adapter1);
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(getActivity(), "" + i[position], Toast.LENGTH_SHORT).show();
             if (position==0){
                 Intent intent =new Intent(getActivity(), MainActivityB_panchvati.class);
                 getContext().startActivity(intent);
             }

             if (position==1){
                 Intent intent=new Intent(getActivity(), MainActivity6b_hiravadi.class);
                 getContext().startActivity(intent);
             }
             if (position==2){
                 Intent intent=new Intent(getActivity(), MainActivity6b_ashok.class);
                 getContext().startActivity(intent);
             }
             if (position==3){
                 Intent intent=new Intent(getActivity(), MainActivity6b_gangapur.class);
                 getContext().startActivity(intent);
             }
             if (position==5){
                 Intent intent=new Intent(getActivity(), MainActivity6b_Mnaka.class);
                 getContext().startActivity(intent);
             }
             if (position==4){
                 Intent intent=new Intent(getActivity(), MainActivity6b_clg.class);
                 getContext().startActivity(intent);
             }

            }
        });
        return view;
    }


}

