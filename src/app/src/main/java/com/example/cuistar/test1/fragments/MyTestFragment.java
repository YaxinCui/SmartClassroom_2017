package com.example.cuistar.test1.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.design.widget.FloatingActionButton;
import android.support.v4.app.Fragment;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.cuistar.test1.R;
import com.example.cuistar.test1.activity.Add_Exam;
import com.example.cuistar.test1.adapter.ExamAdapter;
import com.example.cuistar.test1.bean.Exam;

import org.litepal.crud.DataSupport;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Created by xiaoqi on 2017/9/20.
 */

public class MyTestFragment extends Fragment{

    Context mContext;
    SwipeRefreshLayout swipeRefreshLayout;
    FloatingActionButton floatingActionButton;
    RecyclerView recyclerView;
    List<Exam> examList=new ArrayList<>();
    ExamAdapter examAdapter;
    GridLayoutManager layoutManager;
    public Handler myTestHandler = new Handler(){
        @Override
        public void handleMessage(Message message){
            switch (message.what){
                case 0x1301:
                    refreshExams();
                break;
            }
        }
    };

    public void ToastMsg(String msg){
        Toast.makeText(getContext(),msg,Toast.LENGTH_SHORT).show();
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savesInstanceState){
        View view=inflater.inflate(R.layout.mytest_fragment,container,false);
        mContext = getContext();

        swipeRefreshLayout=(SwipeRefreshLayout)view.findViewById(R.id.myTestActivitySwipe);
        recyclerView=(RecyclerView)view.findViewById(R.id.myTestActivityRecycler);

        layoutManager=new GridLayoutManager(getContext(),1);
//添加的时候有错误
        floatingActionButton=(FloatingActionButton)view.findViewById(R.id.add_exam);
        floatingActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(getActivity(), Add_Exam.class);
                startActivity(intent);
            }
        });

        swipeRefreshLayout.setColorSchemeResources(R.color.colorPrimary);
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                //重新获取数据
                refreshExams();
            }
        });
        layoutManager=new GridLayoutManager(getContext(),1);
        recyclerView.setLayoutManager(layoutManager);
        examAdapter=new ExamAdapter(examList);
        recyclerView.setAdapter(examAdapter);
        refreshExams();
        return view;
    }

    private void refreshExams(){
        List<Exam> exams =DataSupport.order("ExamTime desc").find(Exam.class);

        examList.clear();
        examList.addAll(exams);
        Collections.sort(examList);
        getActivity().runOnUiThread(new Runnable() {
            @Override
            public void run() {
                examAdapter.notifyDataSetChanged();
                swipeRefreshLayout.setRefreshing(false);
            }
        });
    }



}