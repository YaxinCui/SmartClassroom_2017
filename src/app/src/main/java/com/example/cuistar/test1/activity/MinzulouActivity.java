package com.example.cuistar.test1.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.design.widget.TabLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;

import com.example.cuistar.test1.R;
import com.example.cuistar.test1.floor.FloorFifthFragment;
import com.example.cuistar.test1.floor.FloorForthFragment;

import java.util.ArrayList;
import java.util.List;

public class MinzulouActivity extends AppCompatActivity {

    private TabLayout tabLayout;
    private ViewPager viewPager;

    private List<Fragment> list;
    private MyAdapter adapter;
    private String[] titles={"4楼","5楼"};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jiaoxuelou);
        if (getSupportActionBar()!=null)
            getSupportActionBar().hide();

        viewPager = (ViewPager)findViewById(R.id.jiaoxuelou_viewpager);
        tabLayout = (TabLayout)findViewById(R.id.jiaoxuelou_tablayout);

        list = new ArrayList<>();
        list.add(new FloorForthFragment());
        list.add(new FloorFifthFragment());

        adapter = new MyAdapter(this.getSupportFragmentManager());
        viewPager.setAdapter(adapter);
        viewPager.setCurrentItem(0);
        tabLayout.setupWithViewPager(viewPager);
    }
    class MyAdapter extends FragmentPagerAdapter {
        public MyAdapter(FragmentManager fm){
            super(fm);
        }
        @Override
        public Fragment getItem(int position){
            return list.get(position);
        }
        @Override
        public int getCount(){
            return list.size();
        }
        @Override
        public CharSequence getPageTitle(int position){
            return titles[position];
        }
    }
    public static void startIntent(Context context) {
        Intent intent = new Intent(context, MinzulouActivity.class);
        context.startActivity(intent);
    }
}
