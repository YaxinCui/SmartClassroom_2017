package com.example.cuistar.test1.fragments;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.cuistar.test1.Manager.MyTime;
import com.example.cuistar.test1.MonthBillView;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.activity.LoginActivity;
import com.example.cuistar.test1.bean.PlanItem;

import org.litepal.crud.DataSupport;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;

/**
 * Created by Cui Star on 2017/10/8.
 */

public class PlanShowFragment extends Fragment {
    Context mContext;
    MonthBillView monthBillView;
    private static final String TAG = "PlanShowFragment";

    @Override
    public void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        mContext=getActivity();
    }
    private double scores[]= new double[7];
    List<String> dates = new ArrayList<>();
    View last ;
    View next;

    private void initView(View view){
        monthBillView = (MonthBillView)view.findViewById(R.id.monthBillView);
        last = view.findViewById(R.id.plan_show_last);
        next = view.findViewById(R.id.plan_show_next);

    }
    private void dealData(int dayLeft){
        //这里
        String time = MyTime.getTime(dayLeft-6);
        String last = MyTime.getTime(dayLeft);
        Log.e(TAG,"time "+time);
        Log.e(TAG,"last "+last);
        List<PlanItem> planItemList;

        planItemList = DataSupport.where("date >=?", time).limit(7).order("date asc").find(PlanItem.class);
        Log.e(TAG,"planItemList.size()"+planItemList.size());
        dates.clear();
        for (int i =0 ; i<7; i++)
            scores[i]=0;
        //无论是否获取都要变化
        for (int i = 0; i < 7 && i <planItemList.size(); i++) {
            dates.add(planItemList.get(i).getDate().substring(4,6)+"."+planItemList.get(i).getDate().substring(6,8));
            scores[i]=planItemList.get(i).getScore();
        }
        monthBillView.setScoreValues(scores);
        monthBillView.setWeekArray(dates);
        monthBillView.invalidate();
    }
    private void addListener(){
        last.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dealData(day = day - 7);
            }
        });
        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    dealData(day = day + 7);
            }
        });
    }
    /**
     * 这是一个计划展示图，可以看到
     */
    int day = 0;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState){
        View view=inflater.inflate(R.layout.plan_show_fragment,container,false);
        initView(view);
        dealData(day);
        addListener();
        return view;
    }
}
