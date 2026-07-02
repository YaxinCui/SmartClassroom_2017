package com.example.cuistar.test1;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.ParcelUuid;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * Created by Cui Star on 2017/9/17.
 */

/**
 * 自定义组件
 */

public class SelfClassroom extends LinearLayout {

    private TextView classroomNum;
    private TextView classroomSubject;
    private TextView classroomColor1;
    private TextView classroomColor2;
    private TextView classroomColor3;
    private LinearLayout linearLayout;

    public SelfClassroom(Context context, AttributeSet attrs){
        super(context, attrs);
        super.setOrientation(LinearLayout.VERTICAL);
        LayoutInflater.from(context).inflate(R.layout.self_layout ,this, true);
        classroomNum = (TextView) findViewById(R.id.self_classroom_num);
        classroomSubject = (TextView) findViewById(R.id.self_classroom_subject);
        classroomColor1 = (TextView) findViewById(R.id.self_classroom_color1);
        classroomColor2 = (TextView) findViewById(R.id.self_classroom_color2);
        classroomColor3 = (TextView) findViewById(R.id.self_classroom_color3);
        linearLayout = (LinearLayout) findViewById(R.id.self_layout_background);

        TypedArray attributes = context.obtainStyledAttributes(attrs, R.styleable.SelfClassroom);
        if (attributes!=null){
            String mClassroomNum = attributes.getString(R.styleable.SelfClassroom_self_classroom_num);
            String mClassroomSubject = attributes.getString(R.styleable.SelfClassroom_self_classroom_subject);
            float percentage = attributes.getFloat(R.styleable.SelfClassroom_self_classroom_percentage,0.1f);

            classroomNum.setText(mClassroomNum);
            classroomSubject.setText(mClassroomSubject);
            setIcon(percentage);
        }
    }
    private void setIcon(float per){
        if (per>=0.7){
            setManyIcon();
        }else if (per >=0.3f && per <0.7){
            setMiddleIcon();
        }else{
            setLittleIcon();
        }
    }
    private void setManyIcon(){
        classroomColor1.setBackgroundResource(R.color.ManyPeople);
        classroomColor2.setBackgroundResource(R.color.ManyPeople);
        classroomColor3.setBackgroundResource(R.color.ManyPeople);
    }
    private void setMiddleIcon(){
        classroomColor1.setBackgroundColor(Color.WHITE);
        classroomColor2.setBackgroundResource(R.color.MiddlePeople);
        classroomColor3.setBackgroundResource(R.color.MiddlePeople);
    }
    private void setLittleIcon(){
        classroomColor1.setBackgroundColor(Color.WHITE);
        classroomColor2.setBackgroundColor(Color.WHITE);
        classroomColor3.setBackgroundResource(R.color.LittlePeople);
    }
    public String getClassroom(){
        return classroomNum.getText().toString();
    }
    public TextView getClassroomNum(){
        return classroomNum;
    }
    public TextView getClassroomSubject(){
        return classroomSubject;
    }
    public void setClassroomNum(String num){
        classroomNum.setText(num);
    }
    public void setClassroomSubject(String subject){
        classroomSubject.setText(subject);
    }
    public void setClassroomColor(float percentage){
        setIcon(percentage);
    }
}
