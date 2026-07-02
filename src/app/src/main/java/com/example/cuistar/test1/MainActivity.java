package com.example.cuistar.test1;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;

import com.example.cuistar.test1.Manager.DataManager;
import com.example.cuistar.test1.bean.User;
import com.example.cuistar.test1.floor.FloorFifthFragment;
import com.example.cuistar.test1.floor.FloorFirstFragment;
import com.example.cuistar.test1.floor.FloorForthFragment;
import com.example.cuistar.test1.floor.FloorSecondFragment;
import com.example.cuistar.test1.floor.FloorThirdFragment;
import com.example.cuistar.test1.fragments.BuildingFragment;
import com.example.cuistar.test1.fragments.MeFragment;
import com.example.cuistar.test1.fragments.MyCircleFragment;

import cn.bmob.v3.Bmob;
/**
 * 数据，侧边，fragment分别初始化
 */
public class MainActivity extends AppCompatActivity
        implements View.OnClickListener{
    static String TAG = "MainActivity";

    public static int preferSize = 1;

    public static int preferFloor = 1;

    public static User user= new User();
    public static Context mContext ;
    public static DataManager dataManager ;


    ImageButton classroom;
    ImageButton mycircle;
    ImageButton me;
    public static BuildingFragment buildingFragment;
    public static MyCircleFragment myCircleFragment;
    public static MeFragment meFragment;

    public static Handler mainHandler = new Handler(){
        @Override
        public void handleMessage(Message msg){
            switch (msg.what){
                case 0x0001:
                    /**
                     * 可以由主函数发送消息，也可以由DataManager发送
                     */
                    Message myCardHandlerMessage = new Message();
                    myCardHandlerMessage.what=0x3001;
                    MyCardHandler.myCardHandler.sendMessage(myCardHandlerMessage);

                    //收到消息，发送给FirstFloorFragment
                    Log.e(TAG, "主函数已经获取到了消息");
                    Message msg1 = new Message();
                    msg1.what = 0x1101;
                    FloorFirstFragment.firstFloorHnadler.sendMessage(msg1);
                    Message msg2 = new Message();
                    msg2.what = 0x1102;
                    FloorSecondFragment.secondFloorHnadler.sendMessage(msg2);

                    Message msg3 = new Message();
                    msg3.what = 0x1103;
                    FloorThirdFragment.thirdFloorHnadler.sendMessage(msg3);

                    Message msg4 = new Message();
                    msg4.what = 0x1104;
                    FloorForthFragment.forthFloorHnadler.sendMessage(msg4);

                    Message msg5 = new Message();
                    msg5.what = 0x1105;
                    FloorFifthFragment.fifthFloorHnadler.sendMessage(msg5);
                    Log.e(TAG, "消息已经发送成功");
                    break;
                default:
                    break;
            }
        }
    };

    private void dataInit(){
        mContext = this;
        dataManager = new DataManager();
    }
    private void fragmentInit(){
        classroom = (ImageButton)findViewById(R.id.classroom);
        mycircle = (ImageButton)findViewById(R.id.my_circle);
        me = (ImageButton)findViewById(R.id.me);

        classroom.setOnClickListener(this);
        mycircle.setOnClickListener(this);
        me.setOnClickListener(this);

    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Bmob.initialize(this, "dc8d2a953204bc06ba2ebbabda208eae");

        dataInit();
        fragmentInit();


        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();

        if (savedInstanceState==null) {
            //切换页面
            buildingFragment = new BuildingFragment();
            myCircleFragment = new MyCircleFragment();
            meFragment = new MeFragment();
            transaction.add(R.id.content_fragment, meFragment, "meFragment")
                    .add(R.id.content_fragment, myCircleFragment, "myCircleFragment")
                    .add(R.id.content_fragment, buildingFragment, "buildingFragment");
        }else {
            meFragment = (MeFragment)fragmentManager.findFragmentByTag("meFragment");
            myCircleFragment = (MyCircleFragment)fragmentManager.findFragmentByTag("myCircleFragment");
            buildingFragment = (BuildingFragment)fragmentManager.findFragmentByTag("buildingFragment");
        }
        transaction.hide(meFragment)
                .hide(myCircleFragment)
                .commit();
        classroom.setImageResource(R.drawable.ic_building_blue);
    }

    //返回登陆成功与否

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data){
        Log.e(TAG, "onActivityResult");
    }


    //切换界面
    @Override
    public void onClick(View v){
        switch (v.getId()){
            case R.id.classroom:
                ButtonUIChange(R.id.classroom);
                classroom.setImageResource(R.drawable.ic_building_blue);
                getSupportFragmentManager().beginTransaction().hide(meFragment)
                        .hide(myCircleFragment)
                        .show(buildingFragment)
                        .commit();
                break;

            case R.id.my_circle:
                ButtonUIChange(R.id.my_circle);
                mycircle.setImageResource(R.drawable.ic_mycircle_blue);
                getSupportFragmentManager().beginTransaction().hide(buildingFragment)
                        .hide(meFragment)
                        .show(myCircleFragment)
                        .commit();
                break;

            case R.id.me:
                ButtonUIChange(R.id.me);
                me.setImageResource(R.drawable.ic_me_blue);
                getSupportFragmentManager().beginTransaction().hide(buildingFragment)
                        .hide(myCircleFragment)
                        .show(meFragment)
                        .commit();
                break;

            default:
                break;
        }
    }


    private void ButtonUIChange(int id){
        if(id!=R.id.classroom)
            classroom.setImageResource(R.drawable.ic_building_gray);
        if(id!=R.id.my_circle)
            mycircle.setImageResource(R.drawable.ic_mycircle_gray);
        if(id!=R.id.me)
            me.setImageResource(R.drawable.ic_me_gray);
    }

    @Override
    public void onBackPressed(){
        super.onBackPressed();
        Log.e(TAG, "onBackPressed");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.e(TAG, "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.e(TAG, "onResume");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.e(TAG, "onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.e(TAG, "onDestroy");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.e(TAG, "onStop");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.e(TAG, "onPause");
    }
}
