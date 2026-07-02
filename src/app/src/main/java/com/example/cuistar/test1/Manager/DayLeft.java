package com.example.cuistar.test1.Manager;

import android.icu.util.Calendar;
import android.os.Build;
import android.support.annotation.RequiresApi;

/**
 * Created by xiaoqi on 2017/9/23.
 */

@RequiresApi(api = Build.VERSION_CODES.N)
public class DayLeft {

    public String mStartDate;

    public String mEndDate;

    Calendar cal1=getCanlendarFromDate(mStartDate);

    public long startTime=cal1.getTimeInMillis();

    Calendar cal2=getCanlendarFromDate(mEndDate);

    long endTime=cal2.getTimeInMillis();

   public int numberOfDays=(int)(endTime-startTime)/(24*60*60*1000);


    public String getmStartDate() {
        return mStartDate;
    }

    public void setmStartDate(String mStartDate) {
        this.mStartDate = mStartDate;
    }

    public String getmEndDate() {
        return mEndDate;
    }

    public void setmEndDate(String mEndDate) {
        this.mEndDate = mEndDate;
    }

    public int getNumberOfDays() {
        return numberOfDays;
    }

    public void setNumberOfDays(int numberOfDays) {
        this.numberOfDays = numberOfDays;
    }

    private Calendar getCanlendarFromDate(final String date){

        int year=0;
        int month=0;
        int day=0;
        try{
            String[] array=date.split("-");
            int[] arrayInt=new int[array.length];
            for (int i=0;i<array.length;i++){
                arrayInt[i]=Integer.parseInt(array[i]);
                if (i==0){
                    year=arrayInt[0];
                }else if (i==1){
                    month=arrayInt[1];
                }else if (i==2){
                    day=arrayInt[2];
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    Calendar cal=Calendar.getInstance();
        if (year>0&&month>=0&&day>=0){
            cal.set(year,month,day);
        }
        return cal;
    }


}
