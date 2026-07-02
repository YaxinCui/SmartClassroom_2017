package com.example.cuistar.test1.bean;

import com.example.cuistar.test1.Manager.MyTime;

import cn.bmob.v3.BmobObject;

/**
 * Created by Cui Star on 2017/10/3.
 */

public class OfficialExam extends BmobObject implements Comparable<OfficialExam>{
    //考试名称

    private String examName = "";

    //考试地点
    private String examLocation = "";

    //考试时间
    private String examTime = "";

    private transient MyTime myTime = new MyTime();
    //考试标注/备忘录
    private String examTag = "";
    private Integer year =0;
    private Integer month =0;
    private Integer day =0;
    private Integer hour =0;
    private Integer minute =0;

    public OfficialExam(){
    }

    public MyTime getMyTime() {
        return new MyTime(year, month, day);
    }

    public void setMyTime(MyTime myTime) {
        year = myTime.getYear();
        month = myTime.getMonth();
        day = myTime.getDay();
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

    public String getExamTag() {
        return examTag;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getMonth() {
        return month;
    }

    public void setMonth(Integer month) {
        this.month = month;
    }

    public Integer getDay() {
        return day;
    }

    public void setDay(Integer day) {
        this.day = day;
    }

    public Integer getHour() {
        return hour;
    }

    public void setHour(Integer hour) {
        this.hour = hour;
    }

    public Integer getMinute() {
        return minute;
    }

    public void setMinute(Integer minute) {
        this.minute = minute;
    }

    public void setExamTag(String examTag) {
        this.examTag = examTag;
    }

    public String getExamTime() {
        return getMyTime().toString();
    }

    public void setExamTime(String examTime) {
        this.examTime = examTime;
    }
    @Override
    public int compareTo(OfficialExam officialExam){
        if (MyTime.equal(this.getMyTime(), officialExam.getMyTime()))
            return 0;
        else if (MyTime.greatAndEqual(this.getMyTime(),officialExam.getMyTime()))
            return 1;
        else return -1;
    }
    @Override
    public String toString(){
        return myTime.toString();
    }
}
