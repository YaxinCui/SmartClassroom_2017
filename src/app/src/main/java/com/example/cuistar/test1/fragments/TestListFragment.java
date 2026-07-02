package com.example.cuistar.test1.fragments;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.app.Fragment;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.cuistar.test1.R;
import com.example.cuistar.test1.adapter.OfficialExamAdapter;
import com.example.cuistar.test1.bean.OfficialExam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import cn.bmob.v3.BmobQuery;
import cn.bmob.v3.exception.BmobException;
import cn.bmob.v3.listener.FindListener;

/**
 * Created by xiaoqi on 2017/9/20.
 */

public class TestListFragment extends Fragment {

    private static final String TAG = "TestListFragment";
    Context mContext;
    SwipeRefreshLayout swipeRefreshLayout;
    RecyclerView recyclerView;
    List<OfficialExam> officialExamList =new ArrayList<>();
    OfficialExamAdapter officialExamAdapter;
    GridLayoutManager layoutManager;


    public void ToastMsg(String msg){
        Toast.makeText(mContext,msg,Toast.LENGTH_SHORT).show();
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState){
        View view=inflater.inflate(R.layout.testlist_fragment,container,false);
        mContext = getContext();

        swipeRefreshLayout=(SwipeRefreshLayout)view.findViewById(R.id.TestListActivitySwipe);
        recyclerView=(RecyclerView)view.findViewById(R.id.TestListRecycler);

        layoutManager=new GridLayoutManager(mContext,1);
        officialExamAdapter = new OfficialExamAdapter(officialExamList);

        swipeRefreshLayout.setColorSchemeResources(R.color.colorAccent);
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                refreshExams();
            }
        });

        layoutManager=new GridLayoutManager(getContext(),1);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(officialExamAdapter);

        refreshExams();
        return view;
    }

    private void refreshExams() {
        try {
            BmobQuery<OfficialExam> offcialExamBmobQuery = new BmobQuery<OfficialExam>();
           // offcialExamBmobQuery.order("year");
           // offcialExamBmobQuery.order("month");
           // offcialExamBmobQuery.order("day");
            offcialExamBmobQuery.addWhereExists("examName");
            offcialExamBmobQuery.findObjects(new FindListener<OfficialExam>() {
                @Override
                public void done(List<OfficialExam> list, BmobException e) {
                    if (e == null) {
                        ToastMsg("刷新成功");
                        officialExamList.clear();
                        officialExamList.addAll(list);

                        getActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                officialExamAdapter.notifyDataSetChanged();
                                swipeRefreshLayout.setRefreshing(false);
                            }
                        });

                    } else {
                        ToastMsg("网络开小差额..."+ e.getMessage());
                    }
                }
            });
        } catch (Exception e) {
            ToastMsg(e.getMessage());
        }
    }



}
