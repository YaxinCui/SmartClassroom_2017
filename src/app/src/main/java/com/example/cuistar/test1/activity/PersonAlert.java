package com.example.cuistar.test1.activity;

import android.content.Context;
import android.os.Environment;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.bean.User;

import java.io.File;

import cn.bmob.v3.datatype.BmobFile;
import cn.bmob.v3.exception.BmobException;
import cn.bmob.v3.listener.DownloadFileListener;
import cn.bmob.v3.listener.UpdateListener;
import de.hdodenhof.circleimageview.CircleImageView;

public class PersonAlert extends AppCompatActivity {

    private Context mContext;

    private ImageView personAlertImage;
    private EditText personAlertMajor;
    private EditText personAlertSpecial;
    private EditText personAlertIntroduce;
    private EditText personAlertUserName;
    private Button   personAlertOk;

    private void initView(){
        personAlertImage = (ImageView)findViewById(R.id.person_alert_image);
        personAlertUserName = (EditText)findViewById(R.id.person_alertUserName);
        personAlertMajor = (EditText)findViewById(R.id.person_alertMajor);
        personAlertSpecial = (EditText)findViewById(R.id.person_alertSpecial);
        personAlertIntroduce = (EditText)findViewById(R.id.person_alertIntroduction);
    }

    /**
     * 初始化与show的顺序是从上到下的（在activity_person_alert里面）
     */
    //将用户信息展示到 view上
    private void showUserInfo(){

        if (MainActivity.user!=null && MainActivity.user.getUsername()!=null)
            personAlertUserName.setText(MainActivity.user.getUsername());
        if (MainActivity.user!=null && MainActivity.user.getMajor()!=null)
            personAlertMajor.setText(MainActivity.user.getMajor());
        if (MainActivity.user!=null && MainActivity.user.getSpecial()!=null)
            personAlertSpecial.setText(MainActivity.user.getSpecial());
        if (MainActivity.user!=null && MainActivity.user.getIntroduce()!=null)
            personAlertIntroduce.setText(MainActivity.user.getIntroduce());
        if (MainActivity.user!=null && MainActivity.user.getUserImage()!=null);
        setImageView();
    }

    private void setImageView(){
        final ImageView imageView= (ImageView) findViewById(R.id.person_alert_image);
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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_person_alert);
        mContext = this;

        initView();
        showUserInfo();

        personAlertOk = (Button)findViewById(R.id.person_alert_ok);
        personAlertOk.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                final String alertIntroduce = personAlertIntroduce.getText().toString();
                final String alertMajor = personAlertMajor.getText().toString();
                final String alertSpecial = personAlertSpecial.getText().toString();
                final String alertUserName = personAlertUserName.getText().toString();

                User tryUser = MainActivity.user;

                tryUser.setIntroduce(alertIntroduce);
                tryUser.setMajor(alertMajor);
                tryUser.setSpecial(alertSpecial);
                tryUser.setUsername(alertUserName);
                tryUser.update(tryUser.getObjectId(), new UpdateListener() {
                    @Override
                    public void done(BmobException e) {
                        if(e==null){//更新成功
                            Toast.makeText(PersonalPage.mContext, "更新成功", Toast.LENGTH_SHORT).show();
                            setResult(RESULT_OK);
                            finish();
                        }else {//更新失败
                            Toast.makeText(mContext, e.getMessage() ,Toast.LENGTH_SHORT).show();
                        }
                    }
                });
            }
        });

    }
}
