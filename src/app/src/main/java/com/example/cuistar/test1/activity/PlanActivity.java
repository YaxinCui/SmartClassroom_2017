package com.example.cuistar.test1.activity;

import android.content.Context;
import android.content.Intent;
import android.support.design.widget.TabLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;

import com.example.cuistar.test1.R;
import com.example.cuistar.test1.fragments.PlanMeFragment;
import com.example.cuistar.test1.fragments.PlanShowFragment;

import java.util.ArrayList;
import java.util.List;

public class PlanActivity extends AppCompatActivity {
    private static final String TAG = "PlanActivity";

    private TabLayout tabLayout;
    private ViewPager viewPager;

    private List<Fragment> list;
    private MyAdapter adapter;
    private String[] titles={"过去的计划","最近10次自习情况"};
    private Context mContext = null;

    public static void actionStart(Context mContext){
        Intent intent = new Intent(mContext, PlanActivity.class);
        mContext.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plan);
        mContext = this;

        if (getSupportActionBar()!=null)
            getSupportActionBar().hide();

        viewPager = (ViewPager)findViewById(R.id.plan_viewPager);
        tabLayout = (TabLayout)findViewById(R.id.plan_tableLayout);

        list = new ArrayList<>();
        list.add(new PlanMeFragment());
        list.add(new PlanShowFragment());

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

    @Override
    public void onBackPressed(){
        super.onBackPressed();
        Log.e(TAG, "onBackPressed");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.e(TAG, "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.e(TAG, "onResume");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.e(TAG, "onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.e(TAG, "onDestroy");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.e(TAG, "onStop");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.e(TAG, "onPause");
    }
}
