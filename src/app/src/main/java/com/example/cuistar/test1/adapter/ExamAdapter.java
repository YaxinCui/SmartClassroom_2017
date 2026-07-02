package com.example.cuistar.test1.adapter;

import android.content.Context;
import android.graphics.BitmapRegionDecoder;
import android.graphics.drawable.ColorDrawable;
import android.nfc.Tag;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.example.cuistar.test1.Manager.MyTime;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.bean.Exam;
import com.example.cuistar.test1.bean.OfficialExam;

import org.litepal.crud.DataSupport;

import java.util.Calendar;
import java.util.List;

import static com.example.cuistar.test1.R.layout.exam_item;

/**
 * Created by xiaoqi on 2017/9/20.
 */

public class ExamAdapter extends RecyclerView.Adapter<ExamAdapter.ViewHolder> {

    private Context mContext = null;
    private static final String TAG = "ExamAdapter";
    private List<Exam> mExamList;

    class ViewHolder extends RecyclerView.ViewHolder {

        CardView cardView;
        TextView ExamName;
        TextView ExamTime;
        TextView ExamLocation;
        TextView ExamDayLeft;
        TextView tian;
        TextView remarks;
        int position;
        public PopupWindow popupWindow;

        public ViewHolder(View view){
            super(view);
            cardView=(CardView)view;
            ExamName=(TextView)view.findViewById(R.id.examName);
            ExamTime=(TextView)view.findViewById(R.id.exam_time);
            ExamLocation=(TextView)view.findViewById(R.id.exam_location);
            ExamDayLeft=(TextView)view.findViewById(R.id.day_left);
            tian = (TextView)view.findViewById(R.id.tian);
            remarks = (TextView)view.findViewById(R.id.exam_remarks);
        }
    }
    public ExamAdapter(List<Exam> examList){
        mExamList=examList;
    }
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent,int viewType){
        if (mContext==null)
            mContext=parent.getContext();
        View view= LayoutInflater.from(mContext).inflate(exam_item,parent,false);
        ViewHolder holder=new ViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, final int position){
        Exam exam=mExamList.get(position);
        holder.ExamName.setText(exam.getExamName());
        holder.ExamLocation.setText(exam.getExamLocation());
        holder.ExamTime.setText(exam.getExamTime());
        holder.remarks.setText(exam.getExamTag());
        holder.position = position;

        int days = MyTime.howManyDay(exam.getMyTime(),new MyTime(Calendar.getInstance()));
        if (days<0){
            holder.tian.setText("");
            holder.ExamDayLeft.setTextSize(36);
            holder.ExamDayLeft.setText("考试已过");
        }else if (days==0) {
            holder.tian.setText("");
            holder.ExamDayLeft.setTextSize(30);
            holder.ExamDayLeft.setText("今天考试，加油");
        }
        else {
            holder.tian.setText("天");
            holder.ExamDayLeft.setTextSize(36);
            holder.ExamDayLeft.setText(String.valueOf(days));
        }
        View root=View.inflate(mContext, R.layout.mytest_drawer,null);

        holder.popupWindow=new PopupWindow(root,270,250);
        holder.popupWindow.setBackgroundDrawable(new ColorDrawable(0X00000000));
        holder.popupWindow.setOutsideTouchable(false);
        holder.popupWindow.setFocusable(true);

        holder.cardView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                holder.popupWindow.showAsDropDown(v,600,10);
                return true;
            }
        });
        root.findViewById(R.id.popupDelete).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//比对数据库前后数量变化
                mExamList.get(holder.getLayoutPosition()).delete();
                mExamList.remove(holder.getLayoutPosition());

                notifyItemRemoved(holder.getLayoutPosition());
                holder.popupWindow.dismiss();
            }
        }
        );
    }

    @Override
    public int getItemCount(){return mExamList.size();}

}
