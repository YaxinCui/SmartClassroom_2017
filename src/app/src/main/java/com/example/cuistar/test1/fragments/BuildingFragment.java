package com.example.cuistar.test1.fragments;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import android.support.v4.app.Fragment;
import android.support.v7.app.AlertDialog;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.SearchView;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.SimpleTarget;
import com.crazysunj.cardslideview.CardViewPager;
import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.Manager.DataManager;
import com.example.cuistar.test1.MyCardHandler;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.activity.AddPlanActivity;
import com.example.cuistar.test1.activity.SearchClassActivity;
import com.example.cuistar.test1.adapter.WholeClassroomAdapter;
import com.example.cuistar.test1.bean.Building;
import com.example.cuistar.test1.bean.Classroom;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Cui Star on 2017/9/24.
 */

public class BuildingFragment extends Fragment {

    private CardViewPager viewPager;
    public static Context mContext = null;

    public MyCardHandler myCardHandler;

    public static List<String>JiaoxuelouClassroomsName = new ArrayList<>();
    public static List<String>MinzulouClassroomsName = new ArrayList<>();

    List<String>CumtbClassroomsName = new ArrayList<>();

    private static final String TAG = "BuildingFragment";
    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable final Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.test_viewpager, container, false);
        viewPager = (CardViewPager) view.findViewById(R.id.test_viewPager);
        final List<Building> list = new ArrayList<Building>();
        if (mContext==null)mContext = getContext();


        Glide.with(getContext())
                .load(R.drawable.building_back07)
                .into(new SimpleTarget<GlideDrawable>() {
                    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
                    @Override
                    public void onResourceReady(GlideDrawable resource, GlideAnimation<? super GlideDrawable> glideAnimation) {
                        view.setBackground(resource);
                    }
                });



        Toolbar toolbar = (Toolbar)view.findViewById(R.id.building_toolbar);
        toolbar.setTitle("");


        TextView textView=(TextView) view.findViewById(R.id.search_text);
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SearchClassActivity.actionStart(mContext);
            }
        });
        //这是一个搜索将来课程的搜索界面
        View searchView = (View)view.findViewById(R.id.future_search);
        searchView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SearchClassActivity.actionStart(mContext);
            }
        });

        list.add(new Building(R.drawable.building_cumtb, "\n中国矿业大学（北京）\n",0));
        list.add(new Building(R.drawable.building_jiaoxue, "\n教学楼\n", 1));
        list.add(new Building(R.drawable.building_minzu, "\n民族楼\n", 2));

        myCardHandler = new MyCardHandler();
        JiaoxuelouAddClassrooms();

        viewPager.bind(getFragmentManager(), myCardHandler, list);
        Button go_to_study = (Button)view.findViewById(R.id.go_to_study);
        go_to_study.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<String> roomNamesList = new ArrayList<String>();
                Log.e(TAG,"currentItem"+ String.valueOf(viewPager.getCurrentItem()));
                switch (viewPager.getCurrentItem()) {
                    case 0:
                        roomNamesList.clear();
                        roomNamesList.addAll(CumtbClassroomsName);
                        showAlertDialog(JiaoxuelouClassroomsName,MinzulouClassroomsName,mContext);
                        break;
                    case 1:
                        roomNamesList.clear();
                        roomNamesList.addAll(JiaoxuelouClassroomsName);
                        showAlertDialog(roomNamesList,mContext);
                        break;

                    case 2:
                        roomNamesList.clear();
                        roomNamesList.addAll(MinzulouClassroomsName);
                        showAlertDialog(roomNamesList,mContext);

                        break;
                    default:
                        break;
                }
            }
        });
        return view;
    }

    private void showAlertDialog(List<String> classroomsName1, List<String> classroomsName2, final Context mContext){
        View view = View.inflate(mContext,R.layout.fragment_recommend,null);
        RecyclerView recyclerView = (RecyclerView)view.findViewById(R.id.recommend_recyclerView);
        List<Classroom> classroomList = new ArrayList<>();
        //要获取
        //这里可能浪费内存
        Log.e(TAG, "showAlertDialog");
        classroomList.addAll(MainActivity.dataManager.getRecommendClassrooomList(classroomsName1,3));
        classroomList.addAll(MainActivity.dataManager.getRecommendClassrooomList(classroomsName2,3));
        WholeClassroomAdapter wholeClassroomAdapter = new WholeClassroomAdapter(classroomList);

        GridLayoutManager layoutManager = new GridLayoutManager(mContext, 1);
        recyclerView.setLayoutManager(layoutManager);
        Log.e(TAG, String.valueOf(classroomList.size()));

        recyclerView.setAdapter(wholeClassroomAdapter);

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext())
                .setTitle("推荐自习室如下")
                .setView(view)
                .setPositiveButton("确定", null)
                .setNegativeButton("添加今日学习计划", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        AddPlanActivity.actionStart(mContext);
                    }
                });
        builder.create()
                .show();
    }

    private void showAlertDialog(List<String> classroomsName,final Context mContext){

        View view = View.inflate(mContext,R.layout.fragment_recommend,null);
        RecyclerView recyclerView = (RecyclerView)view.findViewById(R.id.recommend_recyclerView);
        List<Classroom> classroomList = new ArrayList<>();
        //要获取
        //这里可能浪费内存
        Log.e(TAG, "showAlertDialog");
        classroomList.addAll(MainActivity.dataManager.getRecommendClassrooomList(classroomsName,6));

        WholeClassroomAdapter wholeClassroomAdapter = new WholeClassroomAdapter(classroomList);

        GridLayoutManager layoutManager = new GridLayoutManager(mContext, 1);
        recyclerView.setLayoutManager(layoutManager);
        Log.e(TAG, String.valueOf(classroomList.size()));

        recyclerView.setAdapter(wholeClassroomAdapter);

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext())
                .setTitle("推荐自习室如下")
                .setView(view)
                .setPositiveButton("确定", null)
                .setNegativeButton("添加今日学习计划", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        AddPlanActivity.actionStart(mContext);
                    }
                });
        builder.create()
                .show();
    }
    private void JiaoxuelouAddClassrooms(){
        for (int i = 0; i< DataManager.firstClassrooms.length; i++)
            JiaoxuelouClassroomsName.add(DataManager.firstClassrooms[i]);
        for (int i = 0; i< DataManager.secondClassrooms.length; i++)
            JiaoxuelouClassroomsName.add(DataManager.secondClassrooms[i]);
        for (int i = 0; i< DataManager.thirdClassrooms.length; i++)
            JiaoxuelouClassroomsName.add(DataManager.thirdClassrooms[i]);
        for (int i =0; i< DataManager.forthClassrooms.length; i++)
            MinzulouClassroomsName.add(DataManager.forthClassrooms[i]);
        for (int i =0; i< DataManager.fifthClassrooms.length; i++)
            MinzulouClassroomsName.add(DataManager.fifthClassrooms[i]);

        CumtbClassroomsName.addAll(JiaoxuelouClassroomsName);
        CumtbClassroomsName.addAll(MinzulouClassroomsName);
    }

    Boolean isFirst;
    private void IsThisFirst(){
        final SharedPreferences.Editor editor = mContext.getSharedPreferences("data", Context.MODE_PRIVATE).edit();
        final SharedPreferences pref = mContext.getSharedPreferences("data",mContext.MODE_PRIVATE);
        Log.e(TAG, String.valueOf(pref.getBoolean("BuildingFragment",true)));
        isFirst = pref.getBoolean("BuildingFragment",true);

        if (isFirst){
            AlertDialog.Builder builder = new AlertDialog.Builder(getContext())
                    .setTitle("你会使用吗")
                    .setMessage("点击我要上自习按钮，就可以获取理想的自习室了")
                    .setPositiveButton("我学会了", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            isFirst=false;
                            editor.putBoolean("BuildingFragment",isFirst);
                            editor.apply();
                        }
                    })
                    .setNegativeButton("我还不会使用", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            Toast.makeText(getContext(), "点击试试看", Toast.LENGTH_SHORT).show();
                        }
                    });
            builder.create()
                    .show();
        }
    }
    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onStart() {
        super.onStart();
        IsThisFirst();
    }

    @Override
    public void onResume() {
        super.onResume();
    }

    @Override
    public void onPause() {
        super.onPause();
    }

    @Override
    public void onStop() {
        super.onStop();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override
    public void onDetach() {
        super.onDetach();
    }

}
