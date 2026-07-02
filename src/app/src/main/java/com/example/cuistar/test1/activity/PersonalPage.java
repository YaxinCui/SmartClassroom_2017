package com.example.cuistar.test1.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Environment;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.R;

import java.io.File;

import cn.bmob.v3.datatype.BmobFile;
import cn.bmob.v3.exception.BmobException;
import cn.bmob.v3.listener.DownloadFileListener;
import de.hdodenhof.circleimageview.CircleImageView;

public class PersonalPage extends AppCompatActivity {
    /**
     * 个人主页，显示头像，专业，特长及个人简介
     */
    public static Context mContext;
    TextView personMajor;
    TextView personSpecial;
    TextView personIntroduce;
    Button personName;
    Button personAlert;
    ImageView imageView;
    private static final String TAG = "PersonalPage";
    public void actionStart(Context context){
        Intent intent = new Intent(context, PersonalPage.class);
        startActivity(intent);
    }

    private void init(){
        personAlert = (Button) findViewById(R.id.person_alert);
        imageView = (ImageView) findViewById(R.id.person_image);
        personName = (Button) findViewById(R.id.person_name);
        personMajor = (TextView) findViewById(R.id.person_major);
        personSpecial = (TextView) findViewById(R.id.person_special);
        personIntroduce = (TextView) findViewById(R.id.person_introduction);
    }
    private void setView(){
        personName.setText(MainActivity.user.getUsername());
        personMajor.setText(MainActivity.user.getMajor());
        personIntroduce.setText(MainActivity.user.getIntroduce());
        personSpecial.setText(MainActivity.user.getSpecial());
        if (MainActivity.user!=null && MainActivity.user.getUserImage()!=null) {
            Log.e(TAG, "setUserImage");
            setImageView();
        }
    }

    private void setImageView(){
        final ImageView imageView = (ImageView)findViewById(R.id.person_image);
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
                        .into(imageView);
            }else {
                image.download(imageFile, new DownloadFileListener() {
                    @Override
                    public void done(String s, BmobException e) {
                        if(e==null){
                            Glide.with(mContext)
                                    .load(imageFile)
                                    .into(imageView);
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
            Toast.makeText(mContext, "缓存用户头像失败", Toast.LENGTH_SHORT).show();
        }
    }

    private void setListener(){
        personAlert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(mContext, PersonAlert.class);
                startActivityForResult(intent, 1);
            }
        });
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal_page);
        mContext = this;

        init();
        setView();
        setListener();
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        switch (requestCode){
            case 1:
                if(resultCode == RESULT_OK){
                    //
                    personMajor.setText(MainActivity.user.getMajor());
                    personIntroduce.setText(MainActivity.user.getIntroduce());
                    personSpecial.setText(MainActivity.user.getSpecial());
                    personName.setText(MainActivity.user.getUsername());
                }
                break;

            default:
                break;
        }
    }
}
