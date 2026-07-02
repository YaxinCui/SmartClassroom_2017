package com.example.cuistar.test1.fragments;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.support.design.widget.FloatingActionButton;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.activity.WriteComment;
import com.example.cuistar.test1.adapter.CommentAdapter;
import com.example.cuistar.test1.adapter.GuildPagerAdapter;
import com.example.cuistar.test1.bean.Comment;

import java.util.ArrayList;
import java.util.List;

import cn.bmob.v3.BmobQuery;
import cn.bmob.v3.exception.BmobException;
import cn.bmob.v3.listener.FindListener;

/**
 * Created by Cui Star on 2017/7/29.
 */

public class MyCircleRecommendFragment extends Fragment{
    public Context mContext;


    private SwipeRefreshLayout swipeRefresh;
    private List<Comment> commentList = new ArrayList<>();
    CommentAdapter adapter;
    RecyclerView recyclerView ;
    GridLayoutManager layoutManager;
    FloatingActionButton floatingActionButton;

    public void ToastMsg(String msg){
        Toast.makeText(mContext, msg, Toast.LENGTH_SHORT).show();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState){
        View view = inflater.inflate(R.layout.my_circle_recommend, container, false);
        mContext = getActivity();

        swipeRefresh = (SwipeRefreshLayout)view.findViewById(R.id.mycirclecommendswipe);
        recyclerView = (RecyclerView)view.findViewById(R.id.mycirclecommendrecycler);
        floatingActionButton = (FloatingActionButton)view.findViewById(R.id.mycirclerecommendfab);

        swipeRefresh.setColorSchemeResources(R.color.colorPrimary);
        swipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                refreshComments();
            }
        });


        floatingActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (MainActivity.user==null||MainActivity.user.getObjectId()==null){
                    ToastMsg("登录才能发表评论");
                }else {
                    //bug，还没有教室
                    WriteComment.actionStart(mContext, "000");
                }
            }
        });


        layoutManager = new GridLayoutManager(mContext, 1);
        recyclerView.setLayoutManager(layoutManager);
        adapter = new CommentAdapter(commentList);
        recyclerView.setAdapter(adapter);
        refreshComments();

        viewPager = (ViewPager)view.findViewById(R.id.viewpager_banner);
        tv_desc = (TextView)view.findViewById(R.id.tv_desc);
        tv_ratio = (TextView)view.findViewById(R.id.tv_ratio);
        ll_dots = (LinearLayout) view.findViewById(R.id.ll_dots);

        //从服务器端获取数据(通知那一块)要修改
        initHeadView();
        return view;
    }
    public List<String> titleList = new ArrayList<String>();
    public List<ImageView> dotsList = new ArrayList<ImageView>();
    public List<ImageView> imagesList = new ArrayList<ImageView>();

    private ViewPager viewPager;
    private TextView tv_desc;
    private TextView tv_ratio;
    private LinearLayout ll_dots;
    private void initHeadView(){
        initTitleList();
        initImagesList();
        initDots();

        viewPager.setCurrentItem(0);
        GuildPagerAdapter pagerAdapter = new GuildPagerAdapter (mContext, imagesList);
        viewPager.setAdapter(pagerAdapter);
        //自动翻页
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                tv_desc.setText(titleList.get(position));
                tv_ratio.setText(1+position+"/"+titleList.size());
                for(int i=0; i <dotsList.size(); i++){
                    if(i==position){
                        dotsList.get(i).setBackgroundResource(
                                R.mipmap.page_indicator_focused);
                    }else
                        dotsList.get(i).setBackgroundResource(
                                R.mipmap.page_indicator_unfocused);

                }

            }

            @Override
            public void onPageSelected(int position) {

            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });


    }//initHeadView
    private void initImagesList() {
        imagesList.clear();

        ImageView iv1 = new ImageView(mContext);
        ImageView iv2 = new ImageView(mContext);
        ImageView iv3 = new ImageView(mContext);

        iv1.setBackgroundResource(R.mipmap.icon_selected_carousel_one);
        iv2.setBackgroundResource(R.mipmap.icon_selected_carousel_two);
        iv3.setBackgroundResource(R.mipmap.icon_selected_carousel_three);

        imagesList.add(iv1);
        imagesList.add(iv2);
        imagesList.add(iv3);
    }
    //通知，初始化标题
    private void initTitleList() {
        titleList.clear();
        titleList.add("这是第一张图的标题");
        titleList.add("这是第二张图的标题");
        titleList.add("这是第三张图的标题");
    }
    //通知，初始化小点
    private void initDots() {
        ll_dots.removeAllViews();
        dotsList.clear();
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(10, 0, 0, 0);
        for (int i = 0; i < titleList.size(); i++) {
            ImageView iv = new ImageView(mContext);
            if (i == 0) {
                iv.setBackgroundResource(R.mipmap.page_indicator_focused);
            } else {
                iv.setBackgroundResource(R.mipmap.page_indicator_unfocused);
            }

            ll_dots.addView(iv, params);
            dotsList.add(iv);
        }
    }


//自动更新
    private Handler handler = new Handler() {
        public void handleMessage(android.os.Message msg){
            if(msg.what==0){
                //主要是这个让他自动更新
                viewPager.setCurrentItem((viewPager.getCurrentItem()+1)%imagesList.size());
                handler.sendEmptyMessageDelayed(0, 3000);
                Log.d("tag", "sendEmptyMessageDelayed");

            }
        }
    };

    @Override
    public void onResume(){
        super.onResume();
        handler.sendEmptyMessageDelayed(0, 3000);
    }

    //移除消息，防止内存泄漏，但由于viewpager的缓存，导致只有缓存页面数量一定后才可以 没有内存泄漏

    @Override
    public void onPause(){
        handler.removeMessages(0);
        super.onPause();
    }


    private void refreshComments(){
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
                                swipeRefresh.setRefreshing(false);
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
