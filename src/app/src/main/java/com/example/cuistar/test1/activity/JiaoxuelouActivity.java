package com.example.cuistar.test1.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.TransactionTooLargeException;
import android.support.design.widget.TabLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import com.example.cuistar.test1.R;
import com.example.cuistar.test1.floor.FloorFirstFragment;
import com.example.cuistar.test1.floor.FloorSecondFragment;
import com.example.cuistar.test1.floor.FloorThirdFragment;

import java.util.ArrayList;
import java.util.List;

public class JiaoxuelouActivity extends AppCompatActivity {

    private TabLayout tabLayout;
    private ViewPager viewPager;

    private List<Fragment> list;
    private MyAdapter adapter;
    private String[] titles={"1楼","2楼","3楼","4楼","5楼"};
    private Context mContext = null;

    FloorFirstFragment floorFirstFragment;
    FloorSecondFragment floorSecondFragment;
    FloorThirdFragment floorThirdFragment;


    private static final String TAG = "JiaoxuelouActivity";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jiaoxuelou);
        mContext = this;

        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        if (getSupportActionBar()!=null)
            getSupportActionBar().hide();

        viewPager = (ViewPager)findViewById(R.id.jiaoxuelou_viewpager);
        tabLayout = (TabLayout)findViewById(R.id.jiaoxuelou_tablayout);

        list = new ArrayList<>();
        floorFirstFragment = new FloorFirstFragment();
        floorSecondFragment = new FloorSecondFragment();
        floorThirdFragment = new FloorThirdFragment();

        list.add(floorFirstFragment);
        list.add(floorSecondFragment);
        list.add(floorThirdFragment);

        adapter = new MyAdapter(this.getSupportFragmentManager());
        viewPager.setAdapter(adapter);
        viewPager.setCurrentItem(0);
        tabLayout.setupWithViewPager(viewPager);

        IsThisFirst();
    }

    public Boolean isFirst = true;
    private void IsThisFirst(){

        final SharedPreferences.Editor editor = mContext.getSharedPreferences("data", Context.MODE_PRIVATE).edit();
        final SharedPreferences pref = mContext.getSharedPreferences("data",mContext.MODE_PRIVATE);
        Log.e(TAG, String.valueOf(pref.getBoolean("JiaoxuelouActivity",true)));
        isFirst = pref.getBoolean("BuildingFragment",true);
        if (isFirst){
            AlertDialog.Builder builder = new AlertDialog.Builder(mContext)
                    .setTitle("你会使用吗")
                    .setMessage("点击我要上自习按钮，就可以获取理想的自习室了\n教室按钮上显示了教室编号\n教室现有人数，及教室总人数\n教室按钮右上角为教室人数容量\n点击教室名称，进入教室详情")
                    .setPositiveButton("我学会了", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            isFirst=false;
                            editor.putBoolean("JiaoxuelouActivity",isFirst);
                            editor.apply();
                        }
                    })
                    .setNegativeButton("我还不会使用", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            Toast.makeText(mContext, "点击他们试试看", Toast.LENGTH_SHORT).show();
                        }
                    });
            builder.create()
                    .show();
        }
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
        Intent intent = new Intent(context, JiaoxuelouActivity.class);
        context.startActivity(intent);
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
