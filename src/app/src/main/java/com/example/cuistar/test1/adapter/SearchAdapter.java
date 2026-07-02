package com.example.cuistar.test1.adapter;

import android.content.Context;
import android.content.Intent;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.cuistar.test1.R;
import com.example.cuistar.test1.bean.Class;
import com.example.cuistar.test1.bean.WholeClassroom;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Cui Star on 2017/10/4.
 */

public class SearchAdapter extends RecyclerView.Adapter<SearchAdapter.ViewHolder> {


    Context mContext = null;
    List<WholeClassroom>wholeClassroomList = new ArrayList<>();


    class ViewHolder extends RecyclerView.ViewHolder{
        TextView num;
        TextView building;
        TextView percentage;
        TextView firstClass;
        TextView secondClass;
        TextView thirdClass;
        TextView forthClass;
        public ViewHolder(View view){
            super(view);
            num = (TextView)view.findViewById(R.id.fragment_recommend_item_num);
            building = (TextView)view.findViewById(R.id.fragment_recommend_item_building);
            percentage = (TextView)view.findViewById(R.id.fragment_recommend_item_percentage);
            firstClass = (TextView)view.findViewById(R.id.fragment_recommend_item_first_class);
            secondClass = (TextView)view.findViewById(R.id.fragment_recommend_item_second_class);
            thirdClass = (TextView)view.findViewById(R.id.fragment_recommend_item_third_class);
            forthClass = (TextView)view.findViewById(R.id.fragment_recommend_item_forth_class);
        }
    }

    public SearchAdapter(List<WholeClassroom> wholeClassroomList) {
        super();
        this.wholeClassroomList = wholeClassroomList;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if(mContext == null)
            mContext = parent.getContext();
        View view = LayoutInflater.from(mContext).inflate(R.layout.fragment_recommend_item, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        WholeClassroom wholeClassroom = wholeClassroomList.get(position);
        holder.building.setText(wholeClassroom.getBuilding());
        holder.num.setText(wholeClassroom.getClassNum());
        holder.firstClass.setText(wholeClassroom.getFirstSubjectName());
        holder.secondClass.setText(wholeClassroom.getSecondSubjectName());
        holder.thirdClass.setText(wholeClassroom.getThirdSubjectName());
        holder.forthClass.setText(wholeClassroom.getForthSubjectName());
    }

    @Override
    public int getItemCount(){
        return wholeClassroomList.size();
    }

}
