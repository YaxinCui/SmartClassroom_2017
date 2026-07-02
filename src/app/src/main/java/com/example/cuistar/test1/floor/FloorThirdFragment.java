package com.example.cuistar.test1.floor;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v7.app.AlertDialog;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.SelfClassroom;
import com.example.cuistar.test1.activity.ClassroomActivity;
import com.example.cuistar.test1.adapter.WholeClassroomAdapter;
import com.example.cuistar.test1.bean.Classroom;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Cui Star on 2017/7/24.
 */

public class FloorThirdFragment extends Fragment implements View.OnClickListener{
    static public String TAG = "FloorThirdFragment";
    private Context mContext;
    static int [] allThirdLayout = {
            R.id.room_301,R.id.room_302,R.id.room_303,R.id.room_304,
            R.id.room_305,R.id.room_306,R.id.room_307,R.id.room_308,
            R.id.room_309,R.id.room_310,R.id.room_311,R.id.room_312,
            R.id.room_313,R.id.room_314,R.id.room_315,R.id.room_316,
            R.id.room_317,R.id.room_318};

    public static Handler thirdFloorHnadler = new Handler(){
        @Override
        public void handleMessage(Message msg){
            switch (msg.what){
                case 0x1103:
                    //如果获取到了数据，就
                    shuju =true;
                    if (view!=null)
                        refresh(view);
                    break;
            }
        }
    };
    Button go_to;
    public static List<String>classroomsName = new ArrayList<>();
    static boolean shuju = false;
    static View view = null;
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState){
        mContext = getContext();
        if (view == null) {
            view = inflater.inflate(R.layout.floor_third, container, false);
            initRoom(view);
        }

        if (mContext==null)mContext = getContext();
        if (shuju)
            refresh(view);
        this.view = view;
        return view;
    }
    private void initRoom(View view) {
        for (int i=0; i<allThirdLayout.length; i++){
            SelfClassroom selfClassroom;
            selfClassroom = (SelfClassroom)view.findViewById(allThirdLayout[i]);
            selfClassroom.setOnClickListener(this);
            classroomsName.add(selfClassroom.getClassroom());
        }
        go_to = (Button)view.findViewById(R.id.third_go_to_study);
        go_to.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.e(TAG, "go_to被打开");
                if (isAttach)showAlertDialog(classroomsName, mContext);
                else {
                    Log.e(TAG, "慢点操作，我吃不消了");
                    Toast.makeText(mContext, "慢点操作，我吃不消了", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    private void showAlertDialog(List<String> classroomsName,Context mContext){

        View view = View.inflate(mContext,R.layout.fragment_recommend,null);
        RecyclerView recyclerView = (RecyclerView)view.findViewById(R.id.recommend_recyclerView);
        List<Classroom> classroomList = new ArrayList<Classroom>();
        //要获取
        //这里可能浪费内存
        Log.e(TAG, "showAlertDialog");
        classroomList.addAll(MainActivity.dataManager.getRecommendClassrooomList(classroomsName));

        WholeClassroomAdapter wholeClassroomAdapter = new WholeClassroomAdapter(classroomList);

        GridLayoutManager layoutManager = new GridLayoutManager(mContext, 1);
        recyclerView.setLayoutManager(layoutManager);

        Log.e(TAG, String.valueOf(classroomList.size()));

        recyclerView.setAdapter(wholeClassroomAdapter);

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext())
                .setTitle("推荐自习室如下")
                .setView(view)
                .setPositiveButton("确定", null);
        builder.create()
                .show();
    }

    private static void refresh(View view){
        //更新数据  更新课程与人数
        Log.e(TAG, String.valueOf(shuju));
        for (int i = 0;i<allThirdLayout.length; i++){
            SelfClassroom selfClassroom;
            selfClassroom = (SelfClassroom)view.findViewById(allThirdLayout[i]);
            String classNum = selfClassroom.getClassroomNum().getText().toString();
            //可能获取空
            String subject = MainActivity.dataManager.getSubject(classNum);
            if (subject != null) {
                //有课的话 设置 课程，并显示人多
         //       Log.e(TAG, i+" 课程不为空 显示");
                selfClassroom.setClassroomSubject(subject);
                selfClassroom.setClassroomColor(R.color.ManyPeople);
            }
            else
            {
                selfClassroom.setClassroomSubject(MainActivity.dataManager.getNowNum(classNum)+"/"+MainActivity.dataManager.getAllNum(classNum));
                double percentage = MainActivity.dataManager.getPercentage(classNum);
                selfClassroom.setClassroomColor((float)percentage);
            }
        }
        shuju = false;
    }

    @Override
    //各个不同的教室
    public void onClick(View v){
        if (isAttach) {
            SelfClassroom selfClassroom = (SelfClassroom) v;
            String classNum = selfClassroom.getClassroomNum().getText().toString();

            Log.e(TAG, String.valueOf(mContext.toString()) + "  " + String.valueOf(ClassroomActivity.class));
            Intent intent = new Intent(mContext, ClassroomActivity.class);
            intent.putExtra("classNum", classNum);
            Log.e(TAG, classNum + "被打开");
            startActivity(intent);
        }
        else {
            Log.e(TAG, "慢点操作，我吃不消了");
            Toast.makeText(mContext, "慢点操作，我吃不消了", Toast.LENGTH_SHORT).show();
        }

    }

    private boolean isAttach = false;
    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        isAttach = true;
        Log.e(TAG, "onAttach");
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        view = null;
        shuju = true;
        Log.e(TAG, "onDestroyView");
    }
/*
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Log.e(TAG, "onCreate");
    }

    @Override
    public void onStart() {
        super.onStart();

        Log.e(TAG, "onStart");
    }

    @Override
    public void onResume() {
        super.onResume();
        Log.e(TAG, "onResume");
    }

    @Override
    public void onPause() {
        super.onPause();

        Log.e(TAG, "onPause");
    }

    @Override
    public void onStop() {
        super.onStop();

        Log.e(TAG, "onStop");
    }


    @Override
    public void onDetach() {
        super.onDetach();
        isAttach = false;

        Log.e(TAG, "onDetach");
    }*/
}
