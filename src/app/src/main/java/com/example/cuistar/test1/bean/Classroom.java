package com.example.cuistar.test1.bean;

import cn.bmob.v3.BmobObject;

/**
 * Created by Cui Star on 2017/7/25.
 */

public class Classroom extends BmobObject {
    private String num = "";
    private String building = "";
    private Integer nowNum;
    private Integer allNum;

    public Classroom(){
        nowNum = 0 ;
        allNum = 0;
    }

    public String getBuilding() {
        if (building==null)
            return "";
        return building;
    }

    public void setBuilding(String building) {
        this.building = building;
    }

    public void setNum(String num) {
        this.num = num;
    }

    public void setNowNum(Integer nowNum) {
        this.nowNum = nowNum;
    }

    public void setAllNum(Integer allNum) {
        this.allNum = allNum;
    }

    public String getNum() {
        return num;
    }

    public Integer getNowNum() {
        return nowNum;
    }

    public Integer getAllNum() {
        return allNum;
    }

}

