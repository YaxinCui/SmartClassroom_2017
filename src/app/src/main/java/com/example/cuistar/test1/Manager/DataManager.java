package com.example.cuistar.test1.Manager;

import android.os.Message;
import android.util.Log;
import android.widget.Toast;

import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.bean.Class;
import com.example.cuistar.test1.bean.Classroom;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;

import cn.bmob.v3.BmobQuery;
import cn.bmob.v3.exception.BmobException;
import cn.bmob.v3.listener.FindListener;

/**
 * Created by Cui Star on 2017/9/18.
 */

public class DataManager {
    /**
     * 使用方法，定义一个DtaThread类，然后运行
     DataThread dataThread = new DataThread();
     dataThread.start();

     他就自动获取当前时间所有教室的课程与人数
     如果要更新数据 dataThread.start()。就可以更新数据了

     获取数据
     获取教室名为  num 的教室 Classroom （存放教室人数）
     getNumClassroom()；
     如果获取成功就返回 一个Classroom 对象,里面有数据
     如果失败就返回 null

     获取教室名为  classroom 的教室 Class （存放 教室课程）
     如果获取成功就返回 一个 Class 对象,里面有数据
     如果失败就返回 null


     //要的操作，直接获取教室 课程，教室的 人数
     */
    public List<Classroom> classroomList = new ArrayList<>();
    public List<Class> classList = new ArrayList<>();
    //这一天的数据
    public List<Class> dayClassList = new ArrayList<>();
    public List<InterClassroom> interClassroomList = new ArrayList<>();
    public boolean interClassroomBoolean = false;

    public static String [] firstClassrooms={
            "101","102","103","104","105","106","107","108","109","110","111","112","113","114","115","116","117","118"
            };
    public static String [] secondClassrooms = {
            "201","202","203","204","205","206","207","208","209","210","211","212","213","214","215","216","217","218"
    };
    public static String [] thirdClassrooms={
            "301","302","303","304","305","306","307","308","309","310","311","312","313","314","315","316","317","318"
    };
    public static String [] forthClassrooms={
            "401","402","403","404","405","406","407","408","409","410","411","412","413","414","415","416","417","418"
    };
    public static String [] fifthClassrooms={
            "501","502","503","504","505","506","507","508","509","510","511","512","513","514","515","516","517","518"
    };

    String classDate = "";
    Integer classTime = 0;
    int hour = 0;
    int minute = 0;
    int prepare = 0;//数据准备情况
    public DataManager(){
        refresh();
    }
    public static String TAG = "DataManager";
    /**
     更新数据
     */
    public void refresh(){
        prepare=0;
        getDate();
        //查找数据
        BmobQuery<Classroom> classroomBmobQueryquery = new BmobQuery<Classroom>();
        classroomBmobQueryquery.findObjects(new FindListener<Classroom>() {
            @Override
            public void done(List<Classroom> list, BmobException e) {
                //查询教室人数数据，并把它存起来
                if (e==null) {
                    classroomList.clear();
                    classroomList.addAll(list);
                    prepare++;
                    if (prepare==2) {
                        sendOutMessage();
                    }
                    Log.e(TAG,"获取到了有人数 的教室"+String.valueOf(classroomList.size()));
                }else {
                    Log.e(TAG,"网络差");
                }
            }
        });

        //查询今天所有教室课程，并把它存起来
        BmobQuery<Class> classQuery = new BmobQuery<>();
        classQuery.addWhereEqualTo("classDate",classDate);
        Log.e("DataManager", classTime+" "+classDate);
        classQuery.setLimit(6*90);
        classQuery.findObjects(new FindListener<Class>() {
            @Override
            public void done(List<Class> list, BmobException e) {
                if (e==null) {
                    dayClassList.clear();
                    classList.clear();
                    dayClassList.addAll(list);
                    interClassroomList.clear();
                    for (int i = 0; i < list.size(); i++) {
                        if (list.get(i).getClassTime() == classTime) {
                            classList.add(list.get(i));
                        }
                    }
                    prepare++;
                    if (prepare == 2) {
                        sendOutMessage();
                    }
                    Log.e(TAG, "获取到有课程的教室"+String.valueOf(dayClassList.size()));
                }else {
                    Toast.makeText(MainActivity.mContext, "网络差", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    void sendOutMessage(){
        Message message = new Message();
        message.what = 0x0001;
        MainActivity.mainHandler.sendMessage(message);
        if (MainActivity.buildingFragment!=null) {
            if (MainActivity.buildingFragment.myCardHandler!=null) {
                Log.e(TAG, "sendOutMessage is ok");
            }
            else Log.e(TAG, "MainActivity.buildingFragment.myCardHandler is null");
        }
        else Log.e(TAG, "MainActivity.buildingFragment is null");
        Log.e(TAG, "I want to find where will the thread go");
    }
    /**
     获取当前时间
     */
    void getDate(){
        //时间 也 存起来
        //获取当前日期和时间
        Calendar ca = Calendar.getInstance();
        Integer year = ca.get(Calendar.YEAR);
        //不知什么原因，显示的month比真正的month少一个月
        Integer month = ca.get(Calendar.MONTH)+1;
        Integer day = ca.get(Calendar.DATE);
        String dateMonth;
        if(month>9)dateMonth=month.toString();
        else dateMonth = "0"+month.toString();
        String dateDay;
        if(day>9)dateDay = day.toString();
        else dateDay = "0"+ day.toString();
        classDate = year + dateMonth + dateDay;
        Integer hour = ca.get(Calendar.HOUR_OF_DAY);
        Integer minute = ca.get(Calendar.MINUTE);
        {
            //获取当前时间级别
            if(hour==8||(hour==9&&minute<=35))classTime=1;
            else if((hour==9&&minute>35)||hour==10||(hour==11&&minute<=30))classTime=2;
            else if((hour==13&&minute>=30)||hour==14||(hour==15&&minute<=5))classTime=3;
            else if((hour==15&&minute>=6)||hour==16)classTime=4;
            else if(hour==19||(hour==20&&minute<=35))classTime=5;
            else if((hour==20&&minute>35)||hour==21||(hour==22&&minute<=15))classTime=6;
            else classTime=0;
        }
        Log.e(TAG,"现在时间为"+classDate);
    }


    //获取课程，有就返回课程，否则返回 null
    public String getSubject(String classroom){
        if (classList==null||classList.size()==0){
            return null;
        }
        else {
            for (int i = 0; i<classList.size(); i++){
                if (classList.get(i).getClassroom().equals(classroom))
                    return classList.get(i).getSubjectName();
            }
            return null;
        }
    }
    //获取 最大人数，有就返回 数值， 否则返回 0
    public int getAllNum(String classroom){
        if (classroomList==null||classroomList.size()==0){
            return 0;
        }
        else {
            for (int i = 0; i< classroomList.size(); i++){
                if (classroomList.get(i).getNum() .equals(classroom))
                    return classroomList.get(i).getAllNum();
            }
            return  0;
        }
    }

    //获取 现有人数，有就返回 人数 ，否则返回 0
    public int getNowNum(String classroom){
        if (classroomList==null||classroomList.size()==0)
            return 0;
        else {
            for (int i =0; i<classroomList.size(); i++){
                if (classroomList.get(i).getNum().equals(classroom))
                    return classroomList.get(i).getNowNum();
            }
            return 0;
        }
    }

    //获取人数比
    public double getPercentage(String classroom){
        if (classroomList == null || classroomList.size() == 0)
            return 1;
        else {
            for (int i=0; i<classroomList.size(); i++){
                if (classroomList.get(i).getNum() .equals(classroom)){
                    int all = classroomList.get(i).getAllNum();
                    int now = classroomList.get(i).getNowNum();
                    return (double)(now) / (double)(all);
                }
            }
            return 1;
        }
    }
    // 获取有人数的 Classroom
    public Classroom getNumClassroom(String num){
        Classroom c = new Classroom();
        if (classroomList.size()!=0){
            for (int i=0; i<classroomList.size();i++)
                if (classroomList.get(i).getNum().equals(num)){
                    c.setNum(num);
                    c.setNowNum(classroomList.get(i).getNowNum());
                    c.setAllNum(classroomList.get(i).getAllNum());
                    c.setBuilding(classroomList.get(i).getBuilding());
                    return c;
                }
        }
        return null;
    }
    // 根据所得到的数据所进行的操作
    //获取相应教室课程的类，有就返回， 否则返回 null
    public Class getNumClass(String classroom){
        Class c = new Class();
        if (classList.size()!=0){
            for (int i=0; i<classList.size();i++)
                if (classList.get(i).getClassroom().equals(classroom)){
                    c.setClassroom(classroom);
                    c.setClassDate(classDate);
                    c.setClassTime(classTime);
                    c.setSubjectName(classList.get(i).getSubjectName());
                    c.setClassTeacher(classList.get(i).getClassTeacher());
                    return c;
                }
        }
        return null;
    }


    class InterClassroom implements Comparable<InterClassroom>{
        //中间教室变量
        //用来推荐教室
        /**
         * 用户自习体验优先，其次是教室能源节约
         * 分为白天跟晚上，白天用户自习体验优先，晚上教室节约能源优先
         *
         * 推荐教室规则
         * 1 优先推荐未来两个小时没有课程的教室
         *    1.1 现在是上课时间，推荐没课的             4400分
         *    1.2 现在是下课时间，推荐最接近的一节没课的   600分
         * 2 推荐人数未到达拥挤的教室                    2000分（白天）  1000分（晚上）
         * 3 优先推荐楼层低的教室                      1000分
         *
         */
        int score;
        String classroom;
        String building;

        public InterClassroom(String classroom){
            score = 0;
            this.classroom = classroom;
            if (getNumClassroom(classroom)!=null)
                this.building = getNumClassroom(classroom).getBuilding();
            else this.building = "";
            score+=InteClassroomGetClassroomScore(classroom)+InterClassroomGetClassScore(classroom)+InteClassroomGetNumberScore(classroom);
        }

        public String getBuilding(){
            return building;
        }

        public String getClassroom(){
            return classroom;
        }
        //分数越大的越在前面
        @Override
        public int compareTo(InterClassroom interClassroom){
            return interClassroom.score - score;
        }
    }

    /**
     * 计算因教室编号而得到的分数
     *
     */
    int InteClassroomGetClassroomScore(String classroom){
        int score = 0;
        score = 1000 - Integer.valueOf(classroom);
        return score;
    }
    /**
     * 通过教室名得到因人数而有的分数
     */
    int InteClassroomGetNumberScore(String classroom){
        int score = 0;
        for (int i= 0 ;i< classroomList.size(); i++){
            if (classroomList.get(i).getNum().equals(classroom))
                //如果时间小于21则比例占用的分数多
                if (hour<21)
                    score+=2000*(1-getPercentage(classroom));
                else {
                    score+=1000*(1-getPercentage(classroom));
                }
        }
        return score;
    }

    /**
     * 已知教室名，获得该教室现有分数
     */

    int InterClassroomGetClassScore(String classroom){
        int score = 0;
        if (classTime==1){
            for (int i = 0; i<classList.size(); i++){
                //教室相同
                if (classList.get(i).getClassroom().equals(classroom)&&classList.get(i).getClassTime().equals(classTime)&&classList.get(i).getSubjectName()==null)score+=4400;
                if (classList.get(i).getClassroom().equals(classroom)&&classList.get(i).getClassTime().equals(classTime+1)&&classList.get(i).getSubjectName()==null)score+=600;
            }
        }else if (classTime==2){
            for (int i = 0; i<classList.size(); i++){
                //教室相同
                if (classList.get(i).getClassroom().equals(classroom)&&classList.get(i).getClassTime().equals(classTime)&&classList.get(i).getSubjectName()==null)score+=4400;
            }
            score+=600;
        }else if (classTime==3){
            for (int i = 0; i<classList.size(); i++){
                //教室相同
                if (classList.get(i).getClassroom().equals(classroom)&&classList.get(i).getClassTime().equals(classTime)&&classList.get(i).getSubjectName()==null)score+=4400;
                if (classList.get(i).getClassroom().equals(classroom)&&classList.get(i).getClassTime().equals(classTime+1)&&classList.get(i).getSubjectName()==null)score+=600;
            }
        }else if (classTime==4){
            for (int i = 0; i<classList.size(); i++){
                //教室相同
                if (classList.get(i).getClassroom().equals(classroom)&&classList.get(i).getClassTime().equals(classTime)&&classList.get(i).getSubjectName()==null)score+=4400;
            }
            score+=600;
        }else if (classTime==5){
            for (int i = 0; i<classList.size(); i++){
                //教室相同
                if (classList.get(i).getClassroom().equals(classroom)&&classList.get(i).getClassTime().equals(classTime)&&classList.get(i).getSubjectName()==null)score+=4400;
            }
            score+=600;
        }else if (classTime==0){
            if (hour<8){
                for (int i = 0; i<classList.size(); i++){
                    //教室相同
                    if (classList.get(i).getClassroom().equals(classroom)&&classList.get(i).getClassTime().equals(1)&&classList.get(i).getSubjectName()==null)score+=4400;
                    if (classList.get(i).getClassroom().equals(classroom)&&classList.get(i).getClassTime().equals(2)&&classList.get(i).getSubjectName()==null)score+=600;
                }
            }else if (hour<14){
                for (int i = 0; i<classList.size(); i++){
                    //教室相同
                    if (classList.get(i).getClassroom().equals(classroom)&&classList.get(i).getClassTime().equals(3)&&classList.get(i).getSubjectName()==null)score+=4400;
                    if (classList.get(i).getClassroom().equals(classroom)&&classList.get(i).getClassTime().equals(4)&&classList.get(i).getSubjectName()==null)score+=600;
                }
            }else if (hour<19){
                for (int i = 0; i<classList.size(); i++){
                    //教室相同
                    if (classList.get(i).getClassroom().equals(classroom)&&classList.get(i).getClassTime().equals(5)&&classList.get(i).getSubjectName()==null)score+=4400;
                }
                score+=600;
            }else {
                /**
                 到了21：10之后体验就往绝大多数，肯定没有课
                 加不加5000无所谓，因为大家都没有课
                 *
                 */
                score+=5000;

            }
        }
        return score;
    }


    void InitInterClassroomList(List<String> classroomsName){
        interClassroomList.clear();
        if (classroomsName==null||classroomsName.size()==0)return;
        for (int i = 0; i<classroomsName.size(); i++){
            interClassroomList.add(new InterClassroom(classroomsName.get(i)));
        }
        Collections.sort(interClassroomList);
        Log.e(TAG, "InitInterClassroomList is ok");
    }
    //这里可用教室编号代替classroomsName
    public String getRecommend(List<String> classroomsName){
        String recommend = "";
        InitInterClassroomList(classroomsName);
        if (classroomList == null || classroomList.size() == 0)
            return null;
        else {
            for (int i = 0; i < 5&&i<classroomsName.size(); i++)
                recommend += interClassroomList.get(i).getBuilding()+":"+interClassroomList.get(i).getClassroom() + " \t";
        }
        return recommend;
    }

    public List<Classroom> getRecommendClassrooomList(List<String> classroomsName){
        List<Classroom> recommendList = new ArrayList<>();
        InitInterClassroomList(classroomsName);

        for (int i = 0; i< 5 && i<classroomsName.size(); i++)
            recommendList.add(getNumClassroom(interClassroomList.get(i).getClassroom()));
        return recommendList;
    }

    public List<Classroom> getRecommendClassrooomList(List<String> classroomsName, int num){
        List<Classroom> recommendList = new ArrayList<>();
        InitInterClassroomList(classroomsName);
        for (int i = 0; i< num && i<classroomsName.size(); i++)
            recommendList.add(getNumClassroom(interClassroomList.get(i).getClassroom()));
        return recommendList;
    }

    //获取某个教室的
    public String getRecommendClass(String classroom,Integer classTime){
        String recommend = "";
        for (int i = 0; i < dayClassList.size();i++){
            if (dayClassList.get(i).getClassroom().equals(classroom)&&dayClassList.get(i).getClassTime().equals(classTime))
                return dayClassList.get(i).getSubjectName();
        }
        return recommend;
    }
}