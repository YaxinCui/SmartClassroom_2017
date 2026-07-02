package com.example.cuistar.test1.fragments;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.v4.app.Fragment;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.cuistar.test1.R;
import com.example.cuistar.test1.adapter.PlanItemAdapter;
import com.example.cuistar.test1.bean.Exam;
import com.example.cuistar.test1.bean.PlanItem;

import org.litepal.crud.DataSupport;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Created by Cui Star on 2017/10/8.
 */

public class PlanMeFragment extends Fragment{
    private static final String TAG = "PlanMeFragment";
    Context mContext;
    SwipeRefreshLayout swipeRefreshLayout;
    RecyclerView recyclerView;
    GridLayoutManager layoutManager;
    PlanItemAdapter planItemAdapter;
    List<PlanItem>planItemList = new ArrayList<>();

    @Override
    public void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        mContext=getActivity();
    }
    private void initView(View view){
        swipeRefreshLayout = (SwipeRefreshLayout)view.findViewById(R.id.plan_me_swipeRefresh);
        swipeRefreshLayout.setColorSchemeResources(R.color.colorPrimary);
        recyclerView = (RecyclerView)view.findViewById(R.id.plan_me_recyclerView);
        layoutManager=new GridLayoutManager(getContext(),1);
        recyclerView.setLayoutManager(layoutManager);
        planItemAdapter = new PlanItemAdapter(planItemList);
        recyclerView.setAdapter(planItemAdapter);
    }
    private void addListener(){
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                refreshPlanItems();
            }
        });
    }
    /**
     * 这是一个计划展示图，可以看到
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState){
        View view=inflater.inflate(R.layout.plan_me_fragment,container,false);
        initView(view);
        addListener();
        refreshPlanItems();
        return view;
    }

    private void refreshPlanItems(){
        Log.e(TAG, "refreshPlanItems");
        List<PlanItem> planItems = DataSupport.order("date desc").find(PlanItem.class);
        Log.e(TAG,"planItems.size()"+String.valueOf(planItems.size()));
        planItemList.clear();
        planItemList.addAll(planItems);
        Log.e(TAG,"planItems.size()"+String.valueOf(planItems.size()));
        getActivity().runOnUiThread(new Runnable() {
            @Override
            public void run() {
                planItemAdapter.notifyDataSetChanged();
                swipeRefreshLayout.setRefreshing(false);
            }
        });
    }

}
