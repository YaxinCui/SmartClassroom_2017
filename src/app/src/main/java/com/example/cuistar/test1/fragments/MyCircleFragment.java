package com.example.cuistar.test1.fragments;

import android.content.Context;
import android.os.Bundle;

import android.support.design.widget.TabLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.cuistar.test1.R;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Cui Star on 2017/7/29.
 */

public class MyCircleFragment extends Fragment{

    private Context mContext;

    private TabLayout tabLayout;
    private ViewPager viewPager;

    private List<Fragment>list;
    private MyAdapter adapter;
    private String[]titles = {"活动","推荐"};

    @Override
    public void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        mContext = getActivity();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState){
        View view = inflater.inflate(R.layout.mycircle_fragment, container, false);
        viewPager = (ViewPager)view.findViewById(R.id.myCircleViewPager);
        tabLayout = (TabLayout)view.findViewById(R.id.myCircleTabLayout);

        //页面，数据源
        list = new ArrayList<>();
        list.add(new MyCircleActivityFragment());
        list.add(new MyCircleRecommendFragment());

        //ViewPager的适配器
        adapter = new MyAdapter(getChildFragmentManager());
        viewPager.setAdapter(adapter);
        tabLayout.setupWithViewPager(viewPager);

        return view;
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

}
