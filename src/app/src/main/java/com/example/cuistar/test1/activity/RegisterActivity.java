package com.example.cuistar.test1.activity;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.support.v4.app.ActivityCompat;
import android.support.v4.content.ContextCompat;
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
import com.zzti.fengyongge.imagepicker.PhotoSelectorActivity;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.jar.Manifest;

import cn.bmob.v3.BmobSMS;
import cn.bmob.v3.datatype.BmobFile;
import cn.bmob.v3.exception.BmobException;
import cn.bmob.v3.listener.QueryListener;
import cn.bmob.v3.listener.SaveListener;

public class RegisterActivity extends AppCompatActivity {


    User user;
    Context mContext;

    ImageView imageView;
    EditText editPhone;
    EditText editName;
    EditText editPassword;
    EditText reEditPassword;
    EditText receive;
    Button smsreceive;
    Button register;
    String imagepath = "";

    private static final String TAG = "RegisterActivity";

    public static void actionStart(Context context) {
        Intent intent = new Intent(context, RegisterActivity.class);
        context.startActivity(intent);
    }

    /**
     * 按 activity_register 的空间顺序从上到下写完
     */
    private void initView(){
        Log.e(TAG, "initeView");
        user = new User();
        imageView = (ImageView) findViewById(R.id.register_image);
        editPhone = (EditText) findViewById(R.id.userPhone);
        editName = (EditText) findViewById(R.id.userNick);
        editPassword = (EditText) findViewById(R.id.userPassword);
        reEditPassword = (EditText) findViewById(R.id.reUserPassword);
        receive = (EditText) findViewById(R.id.phoneReceive);
        smsreceive = (Button) findViewById(R.id.receive);
        register = (Button) findViewById(R.id.register);
    }

    private void addListener(){
        //头像  这里有错误
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ContextCompat.checkSelfPermission(RegisterActivity.this, android.Manifest.permission.WRITE_EXTERNAL_STORAGE)!=PackageManager.PERMISSION_GRANTED){
                    ActivityCompat.requestPermissions(RegisterActivity.this, new String[]{android.Manifest.permission.WRITE_EXTERNAL_STORAGE},1);
                }
                else openAlbum();
                //取得相片后返回本画面
            }
        });

        //短信接受验证码
        smsreceive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String phone = editPhone.getText().toString();
                String userName = editName.getText().toString();
                String password = editPassword.getText().toString();
                String rePassword = reEditPassword.getText().toString();

                if (password == null || password.equals("") || phone == null || phone.equals("") || password.length() < 6 || userName == null || userName.equals("") || !(rePassword.equals(password))) {
                    Toast.makeText(mContext, "手机号错误\n密码或账号不能为空\n密码至少为六位数\n密码不一致", Toast.LENGTH_SHORT).show();
                } else {
                    BmobSMS.requestSMSCode(phone, "test", new QueryListener<Integer>() {
                        @Override
                        public void done(Integer smsId, BmobException ex) {
                            if (ex == null) {//验证码发送成功
                                Toast.makeText(mContext, "短信已发送", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(mContext, "网络不好"+ ex.getMessage(), Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
                }

            }
        });

        //注册
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String phone = editPhone.getText().toString();
                String userName = editName.getText().toString();
                String password = editPassword.getText().toString();
                String stringReceive = receive.getText().toString();
                BmobFile imageBmobFile = null;
                if (imagepath.equals(""))
                    imageBmobFile = new BmobFile(new File(imagepath));

                if (password == null || password.equals("") || phone == null || phone.equals("") || password.length() < 6 || userName == null || userName.equals("")) {
                    Toast.makeText(mContext, "手机号错误\n密码或账号不能为空\n密码至少为六位数", Toast.LENGTH_SHORT).show();
                } else {
                    user.setMobilePhoneNumber(phone);//设置手机号码（必填）
                    if (userName == null || userName.equals(""))
                        user.setUsername(phone);                  //设置用户名，如果没有传用户名，则默认为手机号码
                    else
                        user.setUsername(userName);
                    user.setPassword(password);                  //设置用户密码
                    if (imageBmobFile!=null)
                        user.setUserImage(imageBmobFile);
                    user.signOrLogin(stringReceive, new SaveListener<User>() {
                        @Override
                        public void done(User user, BmobException e) {
                            if (e == null) {
                                MainActivity.user = user;
                                Toast.makeText(LoginActivity.mContext, "注册成功", Toast.LENGTH_SHORT).show();
                                finish();
                            } else {
                                Toast.makeText(mContext, "验证码错误" + e.getMessage(), Toast.LENGTH_SHORT).show();
                            }

                        }

                    });
                }

            }
        });


    }
    @Override
    protected void onCreate(final Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        mContext = this;

        initView();
        addListener();

    }

    private void openAlbum() {

        Intent intent = new Intent(mContext, PhotoSelectorActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
        intent.putExtra("limit", 1 );//number是选择图片的数量
        startActivityForResult(intent, 0);
    }
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        switch (requestCode) {
            case 1:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)
                    openAlbum();
                else {
                    Toast.makeText(this, "请给予权限", Toast.LENGTH_SHORT).show();
                }
                break;
            default:
        }

        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
            switch (requestCode){
                case 0:
                    Log.e(TAG, "requestCode"+ String.valueOf(0));
                    List<String> paths = (List<String>) data.getExtras().getSerializable("photos");//path是选择拍照或者图片的地址数组
                    imagepath = paths.get(0);
                    Log.e(TAG, "path"+imagepath);
                    try {
                        Bitmap b = imageView.getDrawingCache();
                        Log.e(TAG, "b.isRecycled()" + String.valueOf(b.isRecycled()));
                        if (b!=null && !b.isRecycled()) b.recycle();
                    }catch (Exception e){
                        Log.e(TAG, e.getMessage());
                    }

                    try{
                        Bitmap bitmap = BitmapFactory.decodeFile(imagepath);
                        imageView.setImageBitmap(bitmap);
                    }catch (Exception e){
                        Log.e(TAG, e.getMessage(), e);
                    }
                    break;
                default:
                    break;
            }

 /*       switch (requestCode) {
            case 2:
                if (requestCode == RESULT_OK) {

                    if (Build.VERSION.SDK_INT >= 19) {
                        //4.4及以上使用这个方法处理权限
                        handleImageOnKitKat(data);
                    }
                    //4.4以下使用这个方法处理权限
                    else {
                        handleImageBeforeKitKat(data);
                    }
                } else {
                    Toast.makeText(this, "图片没找到", Toast.LENGTH_SHORT).show();
                }
                break;
            default:
                break;
        }*/
    }



    private void displayImage(String imagePath) {
        if (imagePath != null) {
            File imageFile = new File(imagePath);
            Glide.with(mContext)
                    .load(imageFile)
                    .into(imageView);
            user.setUserImage(new BmobFile(imageFile));
            Toast.makeText(this, "设置头像成功", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(mContext, "没有路径", Toast.LENGTH_SHORT).show();
        }


    }

    private String getPicsFromPhone() {

        Uri mImgUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        String dirPath = new String();
        ContentResolver cr = this.getContentResolver();
        Cursor cursor = cr.query(mImgUri, null, MediaStore.Images.Media.MIME_TYPE + "=?+ or" + MediaStore.Images.Media.MIME_TYPE + "=?", new String[]{"image/jpeg", "image/png"}, MediaStore.Images.Media.DATE_MODIFIED);
        while (cursor.moveToNext()) {
            String path = cursor.getString(cursor.getColumnIndex(MediaStore.Images.Media.DATA));//图片路径 
            File parentFile = new File(path).getParentFile();//图片所在文件
            if (parentFile == null) {
                continue;
            }
            dirPath = parentFile.getAbsolutePath();//文件路径

//接下来可以对图片或图片文件进行操作啦
        }
        return dirPath;
    }
}
