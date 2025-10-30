package com.example.homerental;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.example.homerental.fragment1.ShirpurFragment;
import com.example.homerental.fragment1.nashikFragment;

public class pageAdapter extends FragmentPagerAdapter {
    public pageAdapter(@NonNull FragmentManager fm) {
        super(fm);
    }



    @NonNull
    @Override
    public Fragment getItem(int position) {
        if (position==0){
            return  new nashikFragment();
        } else if (position==1) {
            return  new ShirpurFragment();

        }
        return null;
    }

    @Override
    public int getCount() {
        return 2;
    }
    public CharSequence getPageTitle(int position){
        switch (position){
            case 0:
                return "Nashik";
            case 1:
                return "shirpur";
        }
        return "";
    }
}
