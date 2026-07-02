package com.example.cuistar.test1.fragments;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.Manager.DataManager;
import com.example.cuistar.test1.Manager.MyTime;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.adapter.CommentAdapter;
import com.example.cuistar.test1.bean.Comment;

import org.litepal.crud.DataSupport;

import java.util.ArrayList;
import java.util.List;

import cn.bmob.v3.BmobQuery;
import cn.bmob.v3.b.V;
import cn.bmob.v3.exception.BmobException;
import cn.bmob.v3.listener.FindListener;

/**
 * Created by Cui Star on 2017/7/29.
 */

public class MyCircleActivityFragment extends Fragment{

    LinearLayout notification;
    TextView notificationTextView;

    SwipeRefreshLayout swipeRefreshLayout;
    RecyclerView recyclerView;
    List<Comment> commentList = new ArrayList<>();
    CommentAdapter adapter;
    GridLayoutManager layoutManager;

    public void ToastMsg(String msg){
        Toast.makeText(getContext(), msg, Toast.LENGTH_SHORT).show();
    }

    private void initView(View view){
        notification = (LinearLayout)view.findViewById(R.id.my_circle_notification) ;
        notificationTextView = (TextView)view.findViewById(R.id.my_circle_notification_textView);

        swipeRefreshLayout = (SwipeRefreshLayout)view.findViewById(R.id.mycircleactivityswipe);
        recyclerView = (RecyclerView)view.findViewById(R.id.mycircleactivityrecycler);

        layoutManager = new GridLayoutManager(getContext(),1);
        adapter = new CommentAdapter(commentList);

        swipeRefreshLayout.setColorSchemeResources(R.color.colorPrimary);
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                refreshComments();
            }
        });


        layoutManager = new GridLayoutManager(getContext(), 1);
        recyclerView.setLayoutManager(layoutManager);
        adapter = new CommentAdapter(commentList);
        recyclerView.setAdapter(adapter);
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState){
        View view = inflater.inflate(R.layout.my_circle_activity, container, false);

        initView(view);

        refreshComments();

        return view;
    }
    List<String> classroomList  = new ArrayList<>();

    private void refreshComments(){
        if (MyTime.getNowTime().getHour()>=0){
            notification.setVisibility(View.VISIBLE);
            classroomList.clear();
            for (int i = 0; i< DataManager.firstClassrooms.length; i++)
                classroomList.add(DataManager.firstClassrooms[i]);
            notificationTextView.setText(MainActivity.dataManager.getRecommend(classroomList));
        }else {
            notification.setVisibility(View.GONE);
        }

        try{
            BmobQuery<Comment> query = new BmobQuery<Comment>();
            query.include("author");
            query.order("-createdAt");
            query.addWhereExists("classNum");
            query.findObjects(new FindListener<Comment>() {
                @Override
                public void done(List<Comment> list, BmobException e) {

                    if(e==null){
                        ToastMsg("更新成功");
                        commentList.clear();
                        commentList.addAll(list);
                        getActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                adapter.notifyDataSetChanged();
                                swipeRefreshLayout.setRefreshing(false);
                            }
                        });
                    }else {
                        ToastMsg("网络差");
                    }
                }
            });}catch (Exception E){
            ToastMsg(E.getMessage());
        }
    }
}
