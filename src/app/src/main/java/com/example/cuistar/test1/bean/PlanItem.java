package com.example.cuistar.test1.bean;

import android.support.annotation.NonNull;

import com.example.cuistar.test1.Manager.MyTime;

import org.litepal.crud.DataSupport;


/**
 * 一项PlanItem，当与日期与次数编号合在一起时就成为了
 *
 *
 * Created by Cui Star on 2017/10/8.
 */

public class PlanItem extends DataSupport implements Comparable<PlanItem>{

    /*
    transient private static final String TAG = "PlanItem";
    transient private static char splitTag = '^';
    transient int time = 0;

    */


    private String date;//日期,默认是今天的日期
    private String content1;
    private String content2;
    private String content3;
    private String content4;
    private String content5;
    private int score;

    @Override
    public int compareTo(@NonNull PlanItem o) {
        return date.compareTo(o.date);
    }


    public PlanItem(){
        date = MyTime.getStringTime(0);
        score = -1;
    }
    public void clear(){
        content1 = "";
        content2 = "";
        content3 = "";
        content4 = "";
        content5 = "";
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getContent1() {
        return content1;
    }

    public void setContent1(String content1) {
        this.content1 = content1;
    }

    public String getContent2() {
        return content2;
    }

    public void setContent2(String content2) {
        this.content2 = content2;
    }

    public String getContent3() {
        return content3;
    }

    public void setContent3(String content3) {
        this.content3 = content3;
    }

    public String getContent4() {
        return content4;
    }

    public void setContent4(String content4) {
        this.content4 = content4;
    }

    public String getContent5() {
        return content5;
    }

    public void setContent5(String content5) {
        this.content5 = content5;
    }
    /*
    private int indexChar(String content ,char tag, int time){
        //看content找到tag的坐标

        for (int i = 0; i < content.length(); i++){
            if (content.charAt(i)==tag) {
                time--;
                if (time == 0)return i;
            }
        }
        return -1;
    }
    public void deleteLast(){
        if (time>0)
            time--;

        Log.e(TAG,"delete");
    }

    //把 content的第 i 段用replace替换
    public void setString(String replace,int i){
        int head = indexChar(content,splitTag, i);
        int tail = indexChar(content, splitTag, i+1);
        String h = content.substring(head+1);
        String t = content.substring(tail);
        content = h + replace + t;
        this.save();
    }

    public String split(int i){
        //把 s 从content的i个String
        int head = indexChar(content, splitTag, i);
        int tail = indexChar(content, splitTag, i+1);
        if (head<0 || tail<0)
            return "出现错误";

        String split = content.substring(head+1, tail);

        return split;
    }

    public void addItem(String s){
        time++;
        content = content + splitTag + s;
        this.save();
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }*/

}
