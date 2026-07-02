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
import com.example.cuistar.test1.bean.Exam;

import java.util.ArrayList;
import java.util.List;


/**
 * Created by Cui Star on 2017/7/24.
 */
public class FloorFirstFragment extends Fragment implements View.OnClickListener{
    static String TAG = "FloorFirstFragment";
    public static List<String> classroomsName = new ArrayList<>();

    private boolean isAttach = false;

    public Context mContext;
    static boolean shuju = false;
    public static Handler firstFloorHnadler = new Handler(){
        @Override
        public void handleMessage(Message msg){
            switch (msg.what){
                case 0x1101:
                    //如果获取到了数据，就
                    shuju =true;
                    if (view!=null)
                    refresh(view);
                    break;
            }
        }
    };
    static int [] allFirstLayout = {
            R.id.room_101,R.id.room_102,R.id.room_103,R.id.room_104,
            R.id.room_105,R.id.room_106,R.id.room_107,R.id.room_108,
            R.id.room_109,R.id.room_110,R.id.room_111,R.id.room_112,
            R.id.room_113,R.id.room_114,R.id.room_115,R.id.room_116,
            R.id.room_117,R.id.room_118};
    Button go_to;


    static View view = null;
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState){
        Log.e(TAG, "onCreateView");
        mContext = getContext();
            Log.e(TAG, "view is null");
        if (this.view==null) {
            view = inflater.inflate(R.layout.floor_first, container, false);
            initRoom(view);
        }
        if (shuju)
            refresh(view);
        return view;
    }

    private void initRoom(View view) {
        for (int i=0; i<allFirstLayout.length; i++){
            SelfClassroom selfClassroom;
            selfClassroom = (SelfClassroom)view.findViewById(allFirstLayout[i]);
            selfClassroom.setOnClickListener(this);
            classroomsName.add(selfClassroom.getClassroom());
        }
        go_to = (Button)view.findViewById(R.id.first_go_to_study);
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
        for (int i = 0;i<allFirstLayout.length; i++){
            SelfClassroom selfClassroom;
            selfClassroom = (SelfClassroom)view.findViewById(allFirstLayout[i]);
            String classNum = selfClassroom.getClassroomNum().getText().toString();
            //可能获取空
            String subject = MainActivity.dataManager.getSubject(classNum);
            if (subject != null) {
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

            Log.e(TAG, classNum + "要被打开");

            ClassroomActivity.actionStart(mContext, "教学楼", classNum);
        }
        else {
            Log.e(TAG, "慢点操作，我吃不消了");
            Toast.makeText(mContext, "慢点操作，我吃不消了", Toast.LENGTH_SHORT).show();
        }
    }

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
        shuju = true;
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
