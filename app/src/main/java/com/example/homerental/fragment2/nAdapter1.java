package com.example.homerental.fragment2;

import android.annotation.SuppressLint;
import android.content.Context;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.example.homerental.R;


public class nAdapter1 extends Fragment {


    Context context;
    int[] image;

    public nAdapter1(Context context, int[] image) {
        this.context = context;
        this.image = image;
    }


    @Nullable
    @Override
    public Context getContext() {
        return context;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public int[] getImage() {
        return image;
    }

    public void setImage(int[] image) {
        this.image = image;
    }

    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater layoutInflater=(LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        @SuppressLint("InflateParams") View view=layoutInflater.inflate(R.layout.gridnashik,null);
        ImageView imageView= view.findViewById(R.id.imageView5);
        imageView.setImageResource(image[position]);

        return view;
    }
}
