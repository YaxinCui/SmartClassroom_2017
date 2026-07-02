package com.example.cuistar.test1.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.support.design.widget.TabLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import android.support.v4.view.ViewPager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;


import com.bumptech.glide.Glide;
import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.activity.AboutActivity;
import com.example.cuistar.test1.activity.LoginActivity;
import com.example.cuistar.test1.activity.PersonalPage;
import com.example.cuistar.test1.activity.PlanActivity;
import com.example.cuistar.test1.bean.User;
import com.nostra13.universalimageloader.utils.L;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import cn.bmob.v3.BmobQuery;
import cn.bmob.v3.BmobUser;
import cn.bmob.v3.datatype.BmobFile;
import cn.bmob.v3.exception.BmobException;
import cn.bmob.v3.listener.DownloadFileListener;
import cn.bmob.v3.listener.QueryListener;
import de.hdodenhof.circleimageview.CircleImageView;

import static android.app.Activity.RESULT_OK;

/**
 * Created by Cui Star on 2017/7/23.
 */

    /*
            me_user_image
            me_login_button
            me_user_goods
            me_user_name
            me_show_special
            me_show_userName
            me_person_page
            me_about
            myTestTabLayout
            myTestViewPager
            */
public class MeFragment extends Fragment {

    private Context mContext;
    private static final String TAG = "MeFragment";

    CircleImageView meUserImage;
    Button meLogin;
    TextView meUserName;
    TextView meUserGoods;
    TextView meShowSpecial;
    TextView meShowUserName;
    Button mePersonPage;
    Button meAbout;
    Button mePlan;
    private TabLayout tabLayout;
    private ViewPager viewPager;

    public MyTestFragment myTestFragment;
    public TestListFragment testListFragment;

    private List<Fragment>list;
    private TestAdapter testAdapter;
    private String[] titles={"我的考试","考试清单"};
    public Handler meHandler = new Handler(){
        @Override
        public void handleMessage(Message msg){
            Log.e(TAG, "receive message"+ msg.what);
            switch (msg.what){
                case 0x2001:
                    Log.e(TAG, "receive message 0x2001");
                    hasLogin();
                    break;
                default:
                    break;
            }
        }
    };
    private void initView(View view){
        meUserImage = (CircleImageView)view.findViewById(R.id.me_user_image);
        meLogin = (Button)view.findViewById(R.id.me_login_button);
        meUserName = (TextView)view.findViewById(R.id.me_user_name);
        meUserGoods = (TextView)view.findViewById(R.id.me_user_goods);
        meShowSpecial = (TextView)view.findViewById(R.id.me_show_special);
        meShowUserName = (TextView)view.findViewById(R.id.me_show_userName);
        mePersonPage = (Button)view.findViewById(R.id.me_person_page);
        meAbout = (Button)view.findViewById(R.id.me_about);
        mePlan = (Button)view.findViewById(R.id.me_plan);
        viewPager=(ViewPager)view.findViewById(R.id.myTestViewPager);
        tabLayout=(TabLayout)view.findViewById(R.id.myTestTabLayout);
    }
    @Override
    public void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        mContext=getActivity();
    }
    @Override
    public View onCreateView(LayoutInflater inflater,ViewGroup container,Bundle savedInstanceState){
        View view=inflater.inflate(R.layout.me_fragment,container,false);
        initView(view);
        //页面数,添加fragment
        //hasLogin()，如果有登陆，就记录账号
        hasLogin();

        upInit();



        list=new ArrayList<>();
        myTestFragment = new MyTestFragment();
        testListFragment = new TestListFragment();
        list.add(myTestFragment);
        list.add(testListFragment);

        //viewPager 的适配器
        testAdapter=new TestAdapter(getChildFragmentManager());
        viewPager.setAdapter(testAdapter);
        tabLayout.setupWithViewPager(viewPager);

        return view;
    }

    private void upInit(){
        Log.e(TAG, "upInit");


        meLogin.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                if(MainActivity.user==null||MainActivity.user.getObjectId()==null){
                    Intent intent = new Intent(mContext, LoginActivity.class);
                    startActivityForResult(intent, 1);
                }
                else {
                    willLogout();
                }
            }
        });
        mePersonPage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(MainActivity.user!=null&&MainActivity.user.getObjectId()!=null){
                    Intent intent = new Intent(mContext, PersonalPage.class);
                    startActivity(intent);
                }else {
                    Toast.makeText(mContext, "请先登录", Toast.LENGTH_SHORT).show();
                }
            }
        });

        meAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(mContext, AboutActivity.class);
                startActivity(intent);
            }
        });

        mePlan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PlanActivity.actionStart(mContext);
            }
        });
    }
    private void willLogout(){
        Log.e(TAG,"willLogout");
        //即将或已经注销了
        //已经登陆要把他注销掉
        BmobUser.logOut();   //清除缓存用户对象
        MainActivity.user.setNull();
        meLogin.setText("登录");
        //这里可能出问题
        meShowSpecial.setText("");
        meShowUserName.setText("");
        if (meUserImage != null)
            releaseImage();

    }
    private void hasLogin(){
        Log.e(TAG, "hasLogin");
        //已经成功登陆了
        if(BmobUser.getCurrentUser()!=null){
            Log.e(TAG, "getCurrentUser()!=null");
            if (MainActivity.user==null || MainActivity.user.getObjectId()==null) {
                Log.e(TAG, "if");
                //第一次登陆为空
                BmobQuery<User> bmobQuery = new BmobQuery<User>();
                bmobQuery.getObject(BmobUser.getCurrentUser().getObjectId(), new QueryListener<User>() {
                    @Override
                    public void done(User user, BmobException e) {
                        if (e == null) {
                            MainActivity.user = user;
                            setUserInfo();
                        } else {
                            Toast.makeText(mContext, "您的网络不好", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
            }
            else {
                setUserInfo();
            }
        }
    }

    private void setUserInfo(){
        meLogin.setText("注销");
        meShowSpecial.setText(MainActivity.user.getSpecial());
        meShowUserName.setText(MainActivity.user.getUsername());
        setCircleImageView();
    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Log.e(TAG, "onActivityResult");
        if (resultCode==RESULT_OK){
            switch (requestCode){
                case 1:
                    hasLogin();
                    break;

                default:
                    break;
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    private void releaseImage(){
        Log.e(TAG, "releaseImage");

        Glide.with(mContext)
                .load(R.drawable.icons)
                .into(meUserImage);
    }
    /**
     * 目前 bug
     * 1 头像，loginActivity的上传头像功能，PersonAlert PersonalPage
     * 2 各个评论功能的评论一下全拔下来了，数据过多，还有一下全部显示了，要设置分页显示
     * 3
     */


    private void setCircleImageView(){
        try{
            String path = Environment.getExternalStorageDirectory().getPath()+"/Comment";
            File imagePath = new File(path);
            if (!imagePath.exists()){
                imagePath.mkdir();
            }
            BmobFile image = MainActivity.user.getUserImage();
            final File imageFile = new File(path, MainActivity.user.getObjectId() + image.getFilename());
            //文件之前有下载就不重复下载，节约流量
            if(imageFile.exists()){
                Glide.with(mContext)
                        .load(imageFile)
                        .into(meUserImage);
            }else {
                image.download(imageFile, new DownloadFileListener() {
                    @Override
                    public void done(String s, BmobException e) {
                        if(e==null){
                            Glide.with(mContext)
                                    .load(imageFile)
                                    .into(meUserImage);
                        }else{
                            Log.e("CommentAdapter","image.download");
                        }
                    }

                    @Override
                    public void onProgress(Integer integer, long l) {

                    }
                });
            }
        }catch (Exception e){
            Log.e(TAG,"缓存用户头像失败");
        }
    }

    class TestAdapter extends FragmentPagerAdapter{

        public TestAdapter (FragmentManager fm){super(fm);}
        @Override
        public Fragment getItem(int position){return list.get(position);}
        @Override
        public int getCount(){return list.size();}
        @Override
        public CharSequence getPageTitle(int position){return titles[position];}
    }

}
