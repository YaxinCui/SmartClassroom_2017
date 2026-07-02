package com.example.cuistar.test1.adapter;

import android.content.Context;
import android.os.Message;
import android.support.design.widget.Snackbar;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.Manager.MyTime;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.bean.Exam;
import com.example.cuistar.test1.bean.OfficialExam;

import java.util.Calendar;
import java.util.List;

import static com.example.cuistar.test1.R.layout.exam_item;

/**
 * Created by Cui Star on 2017/10/3.
 */

public class OfficialExamAdapter extends RecyclerView.Adapter<OfficialExamAdapter.ViewHolder>{
    private Context mContext = null;
    private static final String TAG = "OfficialExamAdapter";
    private List<OfficialExam> mOfficialExamList;

    class ViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        TextView ExamName;
        TextView ExamTime;
        TextView ExamLocation;
        TextView ExamDayLeft;
        TextView tian;
        TextView remarks;
        Button imageButton;
        int position;

        public ViewHolder(View view){
            super(view);
            cardView=(CardView)view;
            ExamName=(TextView)view.findViewById(R.id.examName);
            ExamTime=(TextView)view.findViewById(R.id.exam_time);
            ExamLocation=(TextView)view.findViewById(R.id.exam_location);
            ExamDayLeft=(TextView)view.findViewById(R.id.day_left);
            tian = (TextView)view.findViewById(R.id.tian);
            remarks = (TextView)view.findViewById(R.id.exam_remarks);
            imageButton = (Button)view.findViewById(R.id.exam_Image);
        }
    }
    public OfficialExamAdapter(List<OfficialExam> officialExamList){
        mOfficialExamList = officialExamList;
    }
    @Override
    public OfficialExamAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        if (mContext==null)
            mContext=parent.getContext();
        View view= LayoutInflater.from(mContext).inflate(exam_item,parent,false);
        OfficialExamAdapter.ViewHolder holder=new OfficialExamAdapter.ViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(final OfficialExamAdapter.ViewHolder holder, final int position) {

        final OfficialExam officialExam = mOfficialExamList.get(position);

        holder.ExamName.setText(officialExam.getExamName());
        holder.ExamLocation.setText(officialExam.getExamLocation());
        holder.ExamTime.setText(officialExam.getExamTime());
        holder.remarks.setText(officialExam.getExamTag());
        holder.imageButton.setBackgroundResource(R.drawable.ic_add);
        holder.position = position;

        int days = MyTime.howManyDay(officialExam.getMyTime(), new MyTime(Calendar.getInstance()));
        if (days < 0) {
            holder.tian.setText("");
            holder.ExamDayLeft.setTextSize(36);
            holder.ExamDayLeft.setText("考试已过");
        } else if (days == 0) {
            holder.tian.setText("");
            holder.ExamDayLeft.setTextSize(30);
            holder.ExamDayLeft.setText("今天考试，加油");
        } else {
            holder.tian.setText("天");
            holder.ExamDayLeft.setTextSize(36);
            holder.ExamDayLeft.setText(String.valueOf(days));
        }
        holder.imageButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final Exam exam = new Exam(officialExam);
                exam.save();
                Snackbar.make(v, "已经加入到我的考试", Snackbar.LENGTH_SHORT)
                        .setAction("取消", new View.OnClickListener(){
                            @Override
                            public void onClick(View v){
                                Toast.makeText(mContext,"已经撤回操作",Toast.LENGTH_SHORT).show();
                                exam.delete();
                                Message message = new Message();
                                message.what = 0x1301;
                                MainActivity.meFragment.myTestFragment.myTestHandler.sendMessage(message);
                            }
                        }).show();
                Message message = new Message();
                message.what = 0x1301;
                MainActivity.meFragment.myTestFragment.myTestHandler.sendMessage(message);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mOfficialExamList.size();
    }

}
