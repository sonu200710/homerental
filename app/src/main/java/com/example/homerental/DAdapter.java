package com.example.homerental;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class DAdapter extends BaseAdapter {
    Context context;
    int[] image;
    String[] s;

    public DAdapter(Context context, int[] image, String[] s) {
        this.context = context;
        this.image = image;
        this.s = s;
    }

    @Override
    public int getCount() {
        return s.length;
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater layoutInflater=(LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        @SuppressLint("InflateParams") View view=layoutInflater.inflate(R.layout.grid,null);
        ImageView imageView= view.findViewById(R.id.imageView2);
        TextView textView=view.findViewById(R.id.textView7);
        textView.setText(s[position]);
        imageView.setImageResource(image[position]);

        return view;
    }
}
