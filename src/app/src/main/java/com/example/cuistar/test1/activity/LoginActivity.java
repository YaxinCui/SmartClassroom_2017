package com.example.cuistar.test1.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Message;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.bean.User;

import cn.bmob.v3.exception.BmobException;
import cn.bmob.v3.listener.LogInListener;

/**
 * A login screen that offers login via email/password.
 */
public class LoginActivity extends AppCompatActivity {

    static Context mContext;
    public static void actionStart(Context context){
        Intent intent = new Intent(context, LoginActivity.class);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        mContext = this;
        Button loginLogin = (Button)findViewById(R.id.log_in_button);
        Button loginRegister = (Button)findViewById(R.id.register);
        Button loginFindKey = (Button)findViewById(R.id.login_find_key);
        TextView prefer = (TextView)findViewById(R.id.activity_login_prefer);


        loginLogin.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                EditText logPhone = (EditText)findViewById(R.id.userPhone);
                EditText logPassword = (EditText)findViewById(R.id.userPassword);
                String phone = logPhone.getText().toString();
                final String password = logPassword.getText().toString();
                if(password==null||password.equals("")||phone==null||phone.equals("")||password.length()<6||phone.length()!=11){
                    Toast.makeText(mContext, "手机号或密码格式错误", Toast.LENGTH_SHORT).show();
                }else{//密码，手机格式不正确
                    User.loginByAccount(phone, password, new LogInListener<User>() {
                        @Override
                        public void done(User user, BmobException e) {
                            if(user!=null){
                                Toast.makeText(MainActivity.mContext,"登录成功", Toast.LENGTH_SHORT).show();
                                MainActivity.user = user;

                                Message message = new Message();
                                message.what = 0x2001;
                                MainActivity.meFragment.meHandler.sendMessage(message);
                                finish();
                            }else{
                                Toast.makeText(mContext, "账号或密码错误", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });

                }
            }
        });




        prefer.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                View view = View.inflate(mContext, R.layout.login_activity_prefer,null);
                final RadioGroup size = (RadioGroup)view.findViewById(R.id.login_activity_prefer_size);
                final RadioGroup floor = (RadioGroup)view.findViewById(R.id.login_activity_prefer_floor);
                AlertDialog.Builder builder = new AlertDialog.Builder(mContext)
                        .setTitle("设置你的偏好")
                        .setView(view)
                        .setPositiveButton("确定", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                switch (size.getCheckedRadioButtonId()){
                                    case R.id.prefer_big_size:
                                        MainActivity.preferSize = 3;
                                        break;
                                    case R.id.prefer_middle_size:
                                        MainActivity.preferSize = 2;
                                        break;
                                    case R.id.prefer_small_size:
                                        MainActivity.preferSize = 1;
                                        break;
                                    default:
                                        break;
                                }
                                switch (floor.getCheckedRadioButtonId()){
                                    case R.id.prefer_first_floor:
                                        MainActivity.preferFloor=1;
                                        break;
                                    case R.id.prefer_second_floor:
                                        MainActivity.preferFloor=2;
                                        break;
                                    case R.id.prefer_third_floor:
                                        MainActivity.preferFloor=3;
                                        break;
                                    default:
                                        break;
                                }
                            }
                        })
                        .setNegativeButton("取消", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {

                            }
                        });
                builder.create()
                        .show();

            }
        });

        loginRegister.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                RegisterActivity.actionStart(mContext);
            }
        });

        loginFindKey.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(mContext,"找回密码请重新注册，不会丢失以往信息",Toast.LENGTH_SHORT).show();
            }
        });

    }


}

