package com.example.homerental.fragment1;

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
import com.example.homerental.MainActivity6cbs;
import com.example.homerental.MainActivity6clg;
import com.example.homerental.MainActivity6gr;
import com.example.homerental.MainActivity6hira;
import com.example.homerental.MainActivity6ind;
import com.example.homerental.MainActivity6mbn;
import com.example.homerental.R;


public class nashikFragment extends Fragment {
    GridView gridView;
 nAdapter adapter1;


    int[] i={R.drawable.panchavati,R.drawable.hiravadi,R.drawable.ashoknagar,R.drawable.gangapurroad,R.drawable.cbs,R.drawable.clgroad,R.drawable.mbn90,R.drawable.canedacorner};



    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_nashik, container, false);


        gridView = view.findViewById(R.id.gridview1);
        adapter1 = new nAdapter(getActivity(), i);
        gridView.setAdapter(adapter1);
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(getActivity(), "" + i[position], Toast.LENGTH_SHORT).show();
                if (position==0){
                    Intent intent=new Intent(getActivity(), MainActivity6.class);
                    getContext().startActivity(intent);

                }
                if (position==1){
                    Intent intent=new Intent(getActivity(), MainActivity6hira.class);
                    getContext().startActivity(intent);
                }
                if (position==2){
                    Intent intent=new Intent(getActivity(), MainActivity6ask.class);
                    getContext().startActivity(intent);
                }
                if (position==3){
                    Intent intent=new Intent(getActivity(), MainActivity6gr.class);
                    getContext().startActivity(intent);
                }
                if (position==4){
                    Intent intent=new Intent(getActivity(), MainActivity6cbs.class);
                    getContext().startActivity(intent);
                }
                if(position==5){
                    Intent intent=new Intent(getActivity(), MainActivity6clg.class);
                    getContext().startActivity(intent);
                }
                if (position==6){
                    Intent intent =new Intent(getActivity(),MainActivity6mbn.class);
                    getContext().startActivity(intent);
                }
                if(position==7){
                    Intent intent=new Intent(getActivity(), MainActivity6ind.class);
                    getContext().startActivity(intent);
                }

            }
        });
        return view;
    }


}

