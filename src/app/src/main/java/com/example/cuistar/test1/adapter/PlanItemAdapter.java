package com.example.cuistar.test1.adapter;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.example.cuistar.test1.R;
import com.example.cuistar.test1.bean.Exam;
import com.example.cuistar.test1.bean.PlanItem;

import org.litepal.crud.DataSupport;

import java.util.ArrayList;
import java.util.List;

import static com.example.cuistar.test1.R.layout.plan_item;

/**
 * Created by Cui Star on 2017/10/8.
 */

public class PlanItemAdapter extends RecyclerView.Adapter<PlanItemAdapter.ViewHolder> {

    private Context mContext = null;
    private static final String TAG = "ExamAdapter";
    private List<PlanItem> planItemList = new ArrayList<>();

    class ViewHolder extends RecyclerView.ViewHolder {
        LinearLayout linearLayout;
        TextView score;
        TextView date;
        TextView first;
        TextView second;
        TextView third;
        TextView forth;
        TextView fifth;
        PopupWindow popupWindow;

        public ViewHolder(View view){
            super(view);
            linearLayout = (LinearLayout)view;
            score = (TextView)view.findViewById(R.id.plan_item_score);
            date = (TextView)view.findViewById(R.id.plan_item_date);
            first = (TextView)view.findViewById(R.id.plan_item_first);
            second = (TextView)view.findViewById(R.id.plan_item_second);;
            third = (TextView)view.findViewById(R.id.plan_item_third);
            forth = (TextView)view.findViewById(R.id.plan_item_forth);
            fifth = (TextView)view.findViewById(R.id.plan_item_fifth);
        }
    }
    public PlanItemAdapter(List<PlanItem> planItems){
        planItemList=planItems;
    }
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        if (mContext==null)
            mContext=parent.getContext();
        View view= LayoutInflater.from(mContext).inflate(plan_item,parent,false);
        ViewHolder holder=new ViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, final int position){
        final PlanItem planItem = planItemList.get(position);
        if (planItem.getDate()!=null)
            holder.date.setText(planItem.getDate().substring(4));
        if (planItem.getScore()>0)
            holder.score.setText(String.valueOf(planItem.getScore()));
        else holder.score.setText("0");
        if (planItem.getContent1()!=null)
            holder.first.setText(planItem.getContent1());
        if (planItem.getContent2()!=null)
            holder.second.setText(planItem.getContent2());
        if (planItem.getContent3()!=null)
            holder.third.setText(planItem.getContent3());
        if (planItem.getContent4()!=null)
            holder.forth.setText(planItem.getContent4());
        if (planItem.getContent5()!=null)
            holder.fifth.setText(planItem.getContent5());
        View root=View.inflate(mContext, R.layout.mytest_drawer,null);

        holder.popupWindow=new PopupWindow(root, 260,140);
        holder.popupWindow.setBackgroundDrawable(new ColorDrawable(0X00000000));
        holder.popupWindow.setOutsideTouchable(false);
        holder.popupWindow.setFocusable(true);
        holder.linearLayout.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                holder.popupWindow.showAsDropDown(v,300,10);
                return true;
            }
        });
        root.findViewById(R.id.popupDelete).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                planItemList.get(holder.getLayoutPosition()).delete();
                Log.e(TAG,"planItemList.size()"+ String.valueOf(DataSupport.findAll(PlanItem.class).size()));
                planItemList.remove(holder.getLayoutPosition());
                notifyItemRemoved(holder.getLayoutPosition());
                holder.popupWindow.dismiss();
            }}
        );
    }
    @Override
    public int getItemCount(){return planItemList.size();}
}