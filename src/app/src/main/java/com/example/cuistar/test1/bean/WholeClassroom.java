package com.example.cuistar.test1.bean;

import java.util.List;

/**
 * Created by Cui Star on 2017/10/4.
 */

public class WholeClassroom {
    String classNum;
    String building;
    String firstSubjectName;
    String secondSubjectName;
    String thirdSubjectName;
    String forthSubjectName;

    //如果一个为空，那是否可以直接删除
    //将一个列表
    public WholeClassroom(List<Class>classList,String building, String classNum){
        this.classNum = classNum;
        this.building = building;
        int t = 0;
        for (int i = 0; i < classList.size(); i++){
            if (classList.get(i).getClassroom().equals(classNum)){
                if (classList.get(i).getClassTime().equals(1))
                    firstSubjectName = classList.get(i).getSubjectName();
                else if (classList.get(i).getClassTime().equals(2))
                    secondSubjectName = classList.get(i).getSubjectName();
                else if (classList.get(i).getClassTime().equals(3))
                    thirdSubjectName = classList.get(i).getSubjectName();
                else if (classList.get(i).getClassTime().equals(4))
                    thirdSubjectName = classList.get(i).getSubjectName();
                classList.remove(i);
                i--;
                t++;
            }
            //由于我们数据库里面有第5节课，所以要等t=5时，才能跳出循环
            if (t==5)
                break;
        }
    }

    public String getBuilding() {
        return building;
    }

    public void setBuilding(String building) {
        this.building = building;
    }

    public String getClassNum() {
        return classNum;
    }

    public void setClassNum(String classNum) {
        this.classNum = classNum;
    }

    public String getFirstSubjectName() {
        return firstSubjectName;
    }

    public void setFirstSubjectName(String firstSubjectName) {
        this.firstSubjectName = firstSubjectName;
    }

    public String getSecondSubjectName() {
        return secondSubjectName;
    }

    public void setSecondSubjectName(String secondSubjectName) {
        this.secondSubjectName = secondSubjectName;
    }

    public String getThirdSubjectName() {
        return thirdSubjectName;
    }

    public void setThirdSubjectName(String thirdSubjectName) {
        this.thirdSubjectName = thirdSubjectName;
    }

    public String getForthSubjectName() {
        return forthSubjectName;
    }

    public void setForthSubjectName(String forthSubjectName) {
        this.forthSubjectName = forthSubjectName;
    }
}
