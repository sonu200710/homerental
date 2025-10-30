package com.example.homerental;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class roomAdapter extends RecyclerView.Adapter<roomAdapter.RoomViewHolder>  {
    Context context;
    private List<Rooms>roomsList;

    public roomAdapter(Context context,List<Rooms>roomsList) {
        this.context=context;
        this.roomsList=roomsList;
    }

    @NonNull
    @Override
    public roomAdapter.RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater=LayoutInflater.from(context);
        View view=layoutInflater.inflate(R.layout.home,parent,false);
        return new  RoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull roomAdapter.RoomViewHolder holder, int position) {
        Rooms rooms = roomsList.get(position);
        holder.t2.setText(rooms.getName());
        holder.t4.setText(rooms.getAddress());
        holder.t3.setText(rooms.getContract());
        holder.t1.setText(String.valueOf(rooms.getRent()));
        holder.imageView.setImageResource(rooms.getImage());
        holder.imageView1.setImageResource(rooms.getImage1());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(context, MainActivity7.class);
                intent.putExtra("Name",rooms.getName());
                intent.putExtra("Address",rooms.getAddress());
                intent.putExtra("contact",rooms.getContract());
                intent.putExtra("Rate",String.valueOf(rooms.getRent()));
              intent.putExtra("image",rooms.getImage());
              intent.putExtra("image1",rooms.getImage());
                context.startActivity(intent);

            }
        });



    }

    @Override
    public int getItemCount() { return  roomsList.size(); }

    public void filterList(List<Rooms> filteredList){
        roomsList=filteredList;
        notifyDataSetChanged();
    }



    public class RoomViewHolder extends  RecyclerView.ViewHolder {
        ImageView imageView,imageView1;
    TextView t1,t2,t3,t4;
        public RoomViewHolder(@NonNull View view) {
            super(view);
            imageView=view.findViewById(R.id.imageView);
            imageView1=view.findViewById(R.id.imageView76);
            t1=view.findViewById(R.id.textView8);
            t2=view.findViewById(R.id.textView9);
            t3=view.findViewById(R.id.textView10);
            t4=view.findViewById(R.id.textView11);

        }

    }
}


