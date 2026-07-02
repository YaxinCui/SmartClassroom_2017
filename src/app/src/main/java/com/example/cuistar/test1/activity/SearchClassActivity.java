package com.example.cuistar.test1.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Message;
import android.support.design.widget.Snackbar;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.Manager.MyTime;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.adapter.SearchAdapter;
import com.example.cuistar.test1.bean.Class;
import com.example.cuistar.test1.bean.WholeClassroom;
import com.example.cuistar.test1.fragments.BuildingFragment;

import java.util.ArrayList;
import java.util.List;

import cn.bmob.v3.BmobQuery;
import cn.bmob.v3.exception.BmobException;
import cn.bmob.v3.listener.FindListener;

public class SearchClassActivity extends AppCompatActivity {
    private static final String TAG = "SearchClassActivity";
    Context mContext;

    Spinner spinnerDay;
    Spinner spinnerBuilding;
    Button time;
    View v;
    RecyclerView recyclerView;
    SearchAdapter searchAdapter;

    public static void actionStart(Context context){
        Intent intent = new Intent(context, SearchClassActivity.class);
        context.startActivity(intent);
    }


    //默认是今天
    List<WholeClassroom>wholeClassroomList = new ArrayList<>();
    Boolean first = false, second = false, third= false, forth = false;
    int dayLeft = 0;
    String building;

    /**
     *   从云端获取 classList数据
     *   将 获取的数据变成 wholeClassroom
     *   判断其是否符合条件，是的话加入  wholeClassroomList
     *   不是的话就舍弃
     *
     *
     *
     */

    //这里主要
    private void chuli(List<Class>classList ,boolean first, boolean second, boolean third, boolean forth){
        Log.e(TAG,"first second third forth"+first+" "+second+" "+ third+ " "+ forth);
        //将classList转换为可用的，经过选择的 wholeClassroom
        for (int i = 0; i < BuildingFragment.JiaoxuelouClassroomsName.size();i++){
            Log.e(TAG, "start chuli classList.size() "+String.valueOf(classList.size()));
            WholeClassroom wholeClassroom = new WholeClassroom(classList,building, BuildingFragment.JiaoxuelouClassroomsName.get(i));
            if (first)
                if (wholeClassroom.getFirstSubjectName()!=null && !wholeClassroom.getFirstSubjectName().equals(""))
                    continue;
            if (second)
                if (wholeClassroom.getSecondSubjectName()!= null && !wholeClassroom.getSecondSubjectName().equals(""))
                    continue;
            if (third)
                if (wholeClassroom.getThirdSubjectName()!=null && !wholeClassroom.getThirdSubjectName().equals(""))
                    continue;
            if (forth)
                if (wholeClassroom.getForthSubjectName()!=null && !wholeClassroom.getForthSubjectName().equals(""))
                    continue;
            wholeClassroomList.add(wholeClassroom);
            Log.e(TAG, "end chuli classList.size() "+String.valueOf(classList.size()));
        }
        if (wholeClassroomList.size()!=0) {
            Snackbar.make(v, "搜索成功", Snackbar.LENGTH_SHORT)
                    .show();

        }
        else Toast.makeText(mContext,"搜到的教室为空", Toast.LENGTH_SHORT).show();

        searchAdapter.notifyDataSetChanged();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_class);
        mContext = this;

        spinnerDay = (Spinner)findViewById(R.id.search_class_spinner_day);
        spinnerBuilding = (Spinner)findViewById(R.id.search_class_spinner_building) ;
        time = (Button)findViewById(R.id.search_class_search_time);
        v = findViewById(R.id.search_class_ok);
        recyclerView = (RecyclerView)findViewById(R.id.search_class_recyclerView);
        GridLayoutManager layoutManager = new GridLayoutManager(mContext, 1);
        recyclerView.setLayoutManager(layoutManager);

        searchAdapter = new SearchAdapter(wholeClassroomList);
        recyclerView.setAdapter(searchAdapter);


        //第一个spinner
        final List<String> listDay = new ArrayList<>();
        listDay.add("今天");
        listDay.add("明天");
        listDay.add("后天");
        ArrayAdapter<String>arrayAdapterDay = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item,listDay);
        arrayAdapterDay.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDay.setAdapter(arrayAdapterDay);
        //默认选择为今天
        spinnerDay.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                dayLeft = position;
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        List<String>listBuilding = new ArrayList<>();
        listBuilding.add("教学楼");
        listBuilding.add("民族楼");
        ArrayAdapter<String>arrayAdapterBuilding = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item,listBuilding);
        arrayAdapterBuilding.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerBuilding.setAdapter(arrayAdapterBuilding);
        //默认选择为今天


        time.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                View view = View.inflate(mContext,R.layout.activity_search_dialog,null);
                final CheckBox firstCheckBox = (CheckBox)view.findViewById(R.id.search_dialog_first_checkBox);
                final CheckBox secondCheckBox = (CheckBox)view.findViewById(R.id.search_dialog_second_checkBox);
                final CheckBox thirdCheckBox = (CheckBox)view.findViewById(R.id.search_dialog_third_checkBox);
                final CheckBox forthCheckBox = (CheckBox)view.findViewById(R.id.search_dialog_forth_checkBox);
                AlertDialog.Builder builder = new AlertDialog.Builder(mContext)
                        .setTitle("你想找到的教室那几节课没有课")
                        .setView(view)
                        .setPositiveButton("确定", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {

                                first = firstCheckBox.isChecked();
                                second = secondCheckBox.isChecked();
                                third = thirdCheckBox.isChecked();
                                forth = forthCheckBox.isChecked();

                            }
                        });
                builder.create()
                        .show();
            }
        });


        v.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(mContext, "搜索中", Toast.LENGTH_SHORT).show();
                wholeClassroomList.clear();
                searchAdapter.notifyDataSetChanged();

                BmobQuery<Class> classQueryDate = new BmobQuery<Class>();
                String classDate = MyTime.getStringTime(dayLeft);
                classQueryDate.addWhereEqualTo("classDate",classDate);
                Log.e(TAG, "search classDate"+classDate);

                BmobQuery<Class> classQueryBuilding = new BmobQuery<Class>();
                building = spinnerBuilding.getSelectedItem().toString();
                Log.e(TAG, "search building"+ building);
                classQueryBuilding.addWhereEqualTo("building",building);

                List<BmobQuery<Class>> queryAnd = new ArrayList<BmobQuery<Class>>();

                queryAnd.add(classQueryDate);
                queryAnd.add(classQueryBuilding);

                BmobQuery<Class> query = new BmobQuery<Class>();
                query.and(queryAnd);


                query.setLimit(1000);
                query.findObjects(new FindListener<Class>() {
                    @Override
                    public void done(List<Class> list, BmobException e) {
                        if (e==null){
                            //把list转换为可用的wholeclassroom
                            chuli(list, first, second, third, forth);
                        }else {

                        }
                    }
                });


            }
        });





    }
}
