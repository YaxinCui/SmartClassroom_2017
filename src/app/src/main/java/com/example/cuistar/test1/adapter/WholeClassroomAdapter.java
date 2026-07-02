package com.example.cuistar.test1.adapter;

import android.content.Context;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.activity.ClassroomActivity;
import com.example.cuistar.test1.bean.Class;
import com.example.cuistar.test1.bean.Classroom;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by Cui Star on 2017/10/3.
 */

public class WholeClassroomAdapter extends RecyclerView.Adapter<WholeClassroomAdapter.ViewHolder>{

    private Context mContext = null;
    private List<Classroom> classroomList = new ArrayList<>();
    public static int UN_CLICKLISTENER = 0;
    public static int CLICKLISTENER = 1;

    //设立一个ViewHolder，使得数据可以显示到正确的位置上
    class ViewHolder extends RecyclerView.ViewHolder{
        View view;
        TextView num;
        TextView building;
        TextView percentage;
        TextView firstClass;
        TextView secondClass;
        TextView thirdClass;
        TextView forthClass;

        public ViewHolder(View view){
            super(view);
            this.view = view;
            num = (TextView)view.findViewById(R.id.fragment_recommend_item_num);
            building = (TextView)view.findViewById(R.id.fragment_recommend_item_building);
            percentage = (TextView)view.findViewById(R.id.fragment_recommend_item_percentage);
            firstClass = (TextView)view.findViewById(R.id.fragment_recommend_item_first_class);
            secondClass = (TextView)view.findViewById(R.id.fragment_recommend_item_second_class);
            thirdClass = (TextView)view.findViewById(R.id.fragment_recommend_item_third_class);
            forthClass = (TextView)view.findViewById(R.id.fragment_recommend_item_forth_class);
        }
    }

    //他的构造函数就是把数据加入这里
    public WholeClassroomAdapter(List<Classroom>classroomList){
        this.classroomList = classroomList;

    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        if(mContext == null)
            mContext = parent.getContext();
        View view = LayoutInflater.from(mContext).inflate(R.layout.fragment_recommend_item, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, int position){
        final Classroom classroom = classroomList.get(position);
        if (classroom!=null) {
            if (classroom.getNum() != null)
                holder.num.setText(classroom.getNum());
            if (classroom.getBuilding() != null)
                holder.building.setText(classroom.getBuilding());
            if (classroom.getNowNum() != null && classroom.getAllNum() != null)
                holder.percentage.setText(String.valueOf(classroom.getNowNum()) + "/" + String.valueOf(classroom.getAllNum()));
            holder.view.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    //bug
                    ClassroomActivity.actionStart( mContext,classroom.getBuilding(),classroom.getNum());
                }
            });
            holder.firstClass.setText(MainActivity.dataManager.getRecommendClass(classroom.getNum(), 1));
            holder.secondClass.setText(MainActivity.dataManager.getRecommendClass(classroom.getNum(), 2));
            holder.thirdClass.setText(MainActivity.dataManager.getRecommendClass(classroom.getNum(), 3));
            holder.forthClass.setText(MainActivity.dataManager.getRecommendClass(classroom.getNum(), 4));
        }
    }
    @Override
    public int getItemCount(){
        return classroomList.size();
    }

}
