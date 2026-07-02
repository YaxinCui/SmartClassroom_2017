package com.example.cuistar.test1.bean;

import android.text.style.TtsSpan;

import com.example.cuistar.test1.Manager.MyTime;

import org.litepal.crud.DataSupport;

import java.lang.ref.PhantomReference;
import java.util.Comparator;

import cn.bmob.v3.BmobObject;

/**
 * Created by xiaoqi on 2017/9/20.
 */

public class Exam extends DataSupport implements Comparable<Exam>{
    //考试名称

    private String examName;

    //考试地点
    private String examLocation;

    //考试时间
    private String examTime;

    private MyTime myTime;
    //考试标注/备忘录
    private String examTag;
    private int year;
    private int month;
    private int day;
    private int hour;
    private int minute;

    public Exam(){
        myTime = new MyTime();
    }
    public Exam(OfficialExam officialExam){
        examName = officialExam.getExamName();
        examLocation = officialExam.getExamLocation();
        examTime = officialExam.getExamTime();
        examTag = officialExam.getExamTag();
        year = officialExam.getYear();
        month = officialExam.getMonth();
        day = officialExam.getDay();
        hour = officialExam.getHour();
        month = officialExam.getMonth();
    }

    public MyTime getMyTime() {
        return new MyTime(year, month, day);
    }

    public void setMyTime(MyTime myTime) {
        year = myTime.getYear();
        month = myTime.getMonth();
        day = myTime.getDay();
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    public int getMinute() {
        return minute;
    }

    public void setMinute(int minute) {
        this.minute = minute;
    }

    public String getExamName() {
        return examName;
    }

    public void setExamName(String examName) {
        this.examName = examName;
    }

    public String getExamLocation() {
        return examLocation;
    }

    public void setExamLocation(String examLocation) {
        this.examLocation = examLocation;
    }

    public String getExamTime() {
        return examTime;
    }

    public void setExamTime(String examTime) {
        this.examTime = examTime;
    }

    public String getExamTag() {
        return examTag;
    }

    public void setExamTag(String examTag) {
        this.examTag = examTag;
    }

    @Override
    public int compareTo(Exam exam){
        if (MyTime.equal(this.getMyTime(), exam.getMyTime()))
            return 0;
        else if (MyTime.greatAndEqual(this.getMyTime(),exam.getMyTime()))
            return 1;
        else return -1;
    }
    @Override
    public String toString(){
        return myTime.toString();
    }
}
