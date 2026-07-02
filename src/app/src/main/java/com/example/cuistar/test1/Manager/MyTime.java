package com.example.cuistar.test1.Manager;


import android.support.annotation.IntDef;
import android.util.Log;
import android.widget.Toast;

import java.util.Calendar;
import java.util.Currency;
import java.util.Date;

/**
 * Created by Cui Star on 2017/10/2.
 */

public class MyTime {
    //一个时间管理类
    private static final String TAG = "MyTime";
    private int year;
    private int month;
    private int day;
    private int hour;
    private int minute;
    public MyTime(){
        year = 0;
        month = 0;
        day = 0;
        hour = 0;
        minute = 0;
    }
    public MyTime(Calendar calendar){
        setTime(calendar);
    }
    public MyTime(int year, int month, int day){
        setTime(year, month, day, 0, 0);
    }
    public void setTime(Calendar calendar){
        setYear(calendar.get(Calendar.YEAR));
        setMonth(calendar.get(Calendar.MONTH)+1);
        setDay(calendar.get(Calendar.DAY_OF_MONTH));
        setHour(calendar.get(Calendar.HOUR_OF_DAY));
        setMinute(calendar.get(Calendar.MINUTE));
    }
    public void setTime(int year, int month, int day){
        setTime(year, month, day, 0, 0);
    }
    public void setTime(int year, int month, int day, int hour, int minute){
        this.year = year;
        this.month = month;
        this.day = day;
        this.hour = hour;
        this.minute = minute;
    }

    public void plusDay(){
        if(month==1||month==3||month==5||month==7||month==8||month==10){
            day++;
            if (day==32){
                day=1;
                month++;
            }
        }
        else if(month==12){
            day++;
            if (day==32){
                day=1;
                month=1;
                year++;
            }
        }
        else if (month==4||month==6||month==9||month==11){
            day++;
            if (day==31){
                day=1;
                month++;
            }
        }
        else if (month==2){
            day++;
            if (isLun(year)&&day==30){
                day=1;
                month++;
            }
            if (!isLun(year)&&day==29){
                day=1;
                month++;
            }
        }
        else {
            year=1;
            month=1;
            day=1;
        }
    }
    public static MyTime getNowTime(){
        MyTime myTime = new MyTime();
        myTime.setTime(Calendar.getInstance());
        return myTime;
    }
    public static String getTime(int day){
        Calendar c = Calendar.getInstance();
        c.roll(Calendar.DAY_OF_YEAR,day);
        return toNumString(new MyTime(c));
    }
    public static String toNumString(MyTime time){
        String t = String.valueOf(time.getYear());
        if (time.getMonth() < 10)
            t = t + "0" + String.valueOf(time.getMonth());
        else
            t = t + String.valueOf(time.getMonth());
        if (time.getDay() < 10)
            t = t + "0" + String.valueOf(time.getDay());
        else t = t + String.valueOf(time.getDay());
        return t;
    }
    public static String getStringTime(int dayLeft){
        //dayLeft要大于0
        MyTime time = MyTime.getNowTime();
        while (dayLeft != 0) {
            time.plusDay();
            dayLeft--;
        }
        return toNumString(time);
    }
    public static boolean equal(MyTime one,MyTime two){
        return one.year==two.year && one.month==two.month && one.day==two.day;
    }
    public static boolean greatAndEqual(MyTime one,MyTime two){
        if (one.year>two.year)
            return true;
        else if (one.year<two.year)
            return false;
        else if (one.month>two.month)
            return true;
        else if (one.month<two.month)
            return false;
        else if (one.day>=two.day)
            return true;
        else return false;
    }
    //调用自己返回
    public static int howManyDay(MyTime one, MyTime two){
        Log.e(TAG, "howManyDay one :"+one.toString()+"  two:"+two.toString());
        int day = 0;
        //默认one晚于two
        if (greatAndEqual(one, two)){
            while (!equal(one,two)) {
                two.plusDay();
                day++;
                Log.e(TAG,"howManyDay two "+ two.toString());
            }
            return day;
        }
        else return -1*howManyDay(two, one);
    }
    private boolean isLun(int year){
        //判断year是否是闰年
        if(year%4==0&&!(year%100==0))
            return true;
        else
            return false;
    }

    @Override
    public String toString(){
        String re;
        re = year+"年"+month+"月"+day+"日 ";
        if (hour!=0)
            re= re+hour+":"+minute;
        return re;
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
}
