package com.example.cuistar.test1.bean;

import cn.bmob.v3.BmobObject;

/**
 * Created by Cui Star on 2017/9/9.
 */

public class Class extends BmobObject{
    Integer classTime;  //上的课是第几节
    //String classNum;    //课程编号
    String classDate;   //上课的日期
    String subjectName; //课程名称
    String classTeacher;//上课教师
    String classroom;   //上课教室
    String building;
    public Class(Integer classTime,String classNum,String classDate,String subjectName,String classTeacher,String building,String classroom){
        this.classTime = classTime;
    //    this.classNum = classNum;
        this.classDate = classDate;
        this.subjectName = subjectName;
        this.classTeacher = classTeacher;
        this.building = building;
        this.classroom = classroom;
    }

    public Class(){}

    public Integer getClassTime() {
        return classTime;
    }

    public void setClassTime(Integer classTime) {
        this.classTime = classTime;
    }

 //   public String getClassNum() {
 //       return classNum;
 //   }

 //   public void setClassNum(String classNum) {
 //       this.classNum = classNum;
 //   }


    public String getBuilding() {
        return building;
    }

    public void setBuilding(String building) {
        this.building = building;
    }

    public String getClassDate() {
        return classDate;
    }

    public void setClassDate(String classDate) {
        this.classDate = classDate;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public String getClassTeacher() {
        return classTeacher;
    }

    public void setClassTeacher(String classTeacher) {
        this.classTeacher = classTeacher;
    }

    public String getClassroom() {
        return classroom;
    }

    public void setClassroom(String classroom) {
        this.classroom = classroom;
    }
}
