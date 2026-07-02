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

/**
 * 最上面是我们要用到的全局数据，
 */
public class FloorFifthFragment extends Fragment implements View.OnClickListener{
    public static String TAG ="FloorFifthFragment";
    public static Handler fifthFloorHnadler = new Handler(){
        @Override
        public void handleMessage(Message msg){
            switch (msg.what){
                case 0x1105:
                    //如果获取到了数据，就
                    shuju =true;
                    if (view!=null)
                        refresh(view);
                    break;
            }
        }
    };
    Button go_to;
    private Context mContext = null;
    List<String>classroomsName = new ArrayList<>();
    static int [] allFifthLayout = {
            R.id.room_501, R.id.room_502, R.id.room_503, R.id.room_504,
            R.id.room_505, R.id.room_506, R.id.room_507, R.id.room_508,
            R.id.room_509, R.id.room_510, R.id.room_511, R.id.room_512,
            R.id.room_513, R.id.room_514, R.id.room_515, R.id.room_516,
            R.id.room_517, R.id.room_518};

    static boolean shuju = false;
    static View view = null;
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState){
        mContext = getContext();
        if (view == null) {
            view = inflater.inflate(R.layout.floor_fifth, container, false);
            initRoom(view);
        }
        if (mContext == null)
            mContext = getContext();
        if (shuju)
            refresh(view);
        return view;
    }
    private void initRoom(View view) {
        for (int i=0; i<allFifthLayout.length; i++){
            SelfClassroom selfClassroom;
            selfClassroom = (SelfClassroom)view.findViewById(allFifthLayout[i]);
            selfClassroom.setOnClickListener(this);
            classroomsName.add(selfClassroom.getClassroom());
        }
        go_to = (Button)view.findViewById(R.id.fifth_go_to_study);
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
        for (int i = 0;i<allFifthLayout.length; i++){
            SelfClassroom selfClassroom;
            selfClassroom = (SelfClassroom)view.findViewById(allFifthLayout[i]);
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
    public void onDestroyView() {
        super.onDestroyView();
        view = null;
        Log.e(TAG, "onDestroyView");
    }

    @Override
    public void onDetach() {
        super.onDetach();
        isAttach = false;
        shuju = true;

        Log.e(TAG, "onDetach");
    }
}