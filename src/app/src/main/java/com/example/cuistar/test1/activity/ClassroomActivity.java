package com.example.cuistar.test1.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.design.widget.CollapsingToolbarLayout;
import android.support.design.widget.FloatingActionButton;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.adapter.CommentAdapter;
import com.example.cuistar.test1.bean.Class;
import com.example.cuistar.test1.bean.Comment;

import org.opencv.android.OpenCVLoader;
import org.opencv.android.Utils;
import org.opencv.core.Core;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.core.MatOfRect;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;
import org.opencv.objdetect.CascadeClassifier;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import cn.bmob.v3.BmobQuery;
import cn.bmob.v3.exception.BmobException;
import cn.bmob.v3.listener.FindListener;
/**
 * 思想，按照从上往下的顺序初始化
 * 并分别绑定事件
 */
public class ClassroomActivity extends AppCompatActivity implements SwipeRefreshLayout.OnRefreshListener{

    static public String TAG = "ClassroomActivity";
//极其有可能是这里出问题了
    public static final String CLASSROOM_NUM="num";
    public static final String CLASSROOM_ALLNUM="allNum";
    public static final String CLASSROOM_NOWNUM="nowNum";
    public static final String CLASSROOM_IMAGE="classroomImage";
    public static String accessToken = "at.9j58s67tbihtvbkc206zmr503wpkkl2u-1osnicjm99-1hm8yau-k6wxtlhev";
    public static String uuid = "106311018";
    //bug uuid 应该从互联网上获取
    public String picUrl = null;



    CascadeClassifier classifier;
    private double max_size = 1024;
    private int PICK_IMAGE_REQUEST = 1;

    private Bitmap selectbp;


    public void ToastMsg(String msg){
        Toast.makeText(mContext, msg, Toast.LENGTH_SHORT).show();
    }
    //一开始就要初始化的
    public static Context mContext = null;
    Intent intent;
    String classNum;
    String building;
    GridLayoutManager layoutManager;

    //初始化的顺序，从上到下
    TextView textAllNum;
    TextView textNowNum;
    TextView firstClass;
    TextView secondClass;
    TextView thirdClass;
    TextView forthClass;

    //有关刷新及其评论的
    private SwipeRefreshLayout swipeRefresh;
    private List<Comment> commentList = new ArrayList<>();
    CommentAdapter adapter;
    RecyclerView recyclerView ;
    ImageView classImageView;
    public Handler classroomActivityHandler = new Handler(){
        @Override
        public void handleMessage(Message msg){
            switch (msg.what){
                case 0x0001:
                    setClassImage();
                    Log.e(TAG, "消息已经发送成功");
                    break;
                case 0x0002:
                    classImageView.setImageBitmap(selectbp);
                    break;
                default:
                    break;
            }
        }
    };

    public void setClassImage(){
        new Thread(new Runnable() {
            @Override
            public void run() {
                Log.e(TAG, "setClassImage: "+"start" );
                if (classImageView!=null && picUrl !=null && picUrl.length()>0) {
         //           Glide.with(mContext).load(picUrl).into(classImageView);
                    URL url;
                    HttpURLConnection connection = null;
                    try{
                        url = new URL(picUrl);
                        connection = (HttpURLConnection)url.openConnection();
                        connection.setConnectTimeout(6000);
                        connection.setDoInput(true);
                        connection.setUseCaches(false);
                        InputStream inputStream = connection.getInputStream();
                        selectbp = BitmapFactory.decodeStream(inputStream);
                        inputStream.close();
                        initClassifier();
                        face_Detection();
                        Message msg = new Message();
                        msg.what = 0x0002;
                        classroomActivityHandler.sendMessage(msg);
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
                Log.e(TAG, "setClassImage: "+ "end" );
            }
        }).start();
    }

    public static void actionStart(Context context, String building,String classroomNum){

        Log.e(TAG, "classroomActivity 已经被打开");

        Intent intent = new Intent(context, ClassroomActivity.class);
        intent.putExtra("classNum",classroomNum);
        intent.putExtra("building",building);
        context.startActivity(intent);
    }

    //OpenCV库静态加载并初始化
    private void staticLoadCVLibraries(){

        boolean load = OpenCVLoader.initDebug();
        if(load) {
            Log.i("CV", "Open CV Libraries loaded...");
        }
    }
    private void upInit(){

        Log.e(TAG, "upInit");
        int id = R.drawable.classroom_back;
        final CollapsingToolbarLayout collapsingToolbar = (CollapsingToolbarLayout)findViewById(R.id.collapsing_toolbar);
        classImageView = (ImageView) findViewById(R.id.class_image_view);
        Glide.with(this).load(id).into(classImageView);

        collapsingToolbar.setTitleEnabled(false);
    }
    private void middleInit(){
        Log.e(TAG, "middleInit");
        //中
        firstClass = (TextView)findViewById(R.id.classroom_first_class);
        secondClass= (TextView)findViewById(R.id.classroom_second_class);
        thirdClass = (TextView)findViewById(R.id.classroom_third_class);
        forthClass = (TextView)findViewById(R.id.classroom_forth_class);
        textAllNum = (TextView)findViewById(R.id.activity_classroom_allNum);
        textNowNum = (TextView)findViewById(R.id.activity_classroom_nowNum);

        textAllNum.setText(String.valueOf(MainActivity.dataManager.getAllNum(classNum)));
        textNowNum.setText(String.valueOf(MainActivity.dataManager.getNowNum(classNum)));
        if (MainActivity.dataManager.dayClassList!=null && MainActivity.dataManager.dayClassList.size()!=0){
            List<Class> list = MainActivity.dataManager.dayClassList;
            for (int i = 0; i < list.size(); i++){
                if (list.get(i).getClassroom().equals(classNum)){
                    if (list.get(i).getClassTime().equals(Integer.valueOf(1)))
                        firstClass.setText(list.get(i).getSubjectName());

                    if (list.get(i).getClassTime().equals(Integer.valueOf(2)))
                        secondClass.setText(list.get(i).getSubjectName());

                    if (list.get(i).getClassTime().equals(Integer.valueOf(3)))
                        thirdClass.setText(list.get(i).getSubjectName());

                    if (list.get(i).getClassTime().equals(Integer.valueOf(4)))
                        forthClass.setText(list.get(i).getSubjectName());
                }
            }
        }
    }

    private void lowInit(){
        Log.e(TAG, "lowInit");
        //下
        layoutManager = new GridLayoutManager(mContext, 1);
        recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        swipeRefresh = (SwipeRefreshLayout) findViewById(R.id.swipe_refresh);

        swipeRefresh.setColorSchemeResources(R.color.colorPrimary);
        swipeRefresh.setOnRefreshListener(this);
        recyclerView.setLayoutManager(layoutManager);
        adapter = new CommentAdapter(commentList);

        recyclerView.setAdapter(adapter);
        onRefresh();

        FloatingActionButton fab = (FloatingActionButton)findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (MainActivity.user==null||MainActivity.user.getObjectId()==null){
                    ToastMsg("登录才能发表评论");
                }else {
                    WriteComment.actionStart(mContext, classNum);
                }
            }
        });
    }
    Boolean isFirst;
    private void IsThisFirst(){
        final SharedPreferences.Editor editor = getSharedPreferences("data", MODE_PRIVATE).edit();
        SharedPreferences pref = getSharedPreferences("data", MODE_PRIVATE);
        isFirst = pref.getBoolean("ClassroomActivity",true);
        if (isFirst){
            AlertDialog.Builder builder = new AlertDialog.Builder(mContext)
                    .setTitle("你会使用吗")
                    .setMessage("这里显示教室人数\n教室一天的课程\n点击加号可添加你的感想")
                    .setPositiveButton("我学会了", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            isFirst=false;
                            editor.putBoolean("ClassroomActivity",isFirst);
                            editor.apply();
                        }
                    })
                    .setNegativeButton("我还不会使用", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            Toast.makeText(mContext, "点击他们试试看", Toast.LENGTH_SHORT).show();
                        }
                    });
            builder.create()
                    .show();
        }
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        staticLoadCVLibraries();

        setContentView(R.layout.activity_classroom);
        Log.e(TAG,"onCreate");
        intent = getIntent();
        mContext = this;
        classNum = intent.getStringExtra("classNum");
        building = intent.getStringExtra("building");
        picUrl = new String();


        //图片
        upInit();
        middleInit();
        lowInit();
        IsThisFirst();
    }

    public void onRefresh(){
        Log.e(TAG,"onRefresh");
        BmobQuery<Comment> query = new BmobQuery<Comment>();
        query.include("author");
        query.order("-createdAt");
        query.addWhereEqualTo("classNum",classNum);


        final SharedPreferences.Editor editor = getSharedPreferences("data", MODE_PRIVATE).edit();
        SharedPreferences pref = getSharedPreferences("data", MODE_PRIVATE);
        //测试到底onRefresh()了几次
        int ci;
        ci = pref.getInt("ci",0);
        Log.e(TAG, "ci"+String.valueOf(ci));

        editor.putInt("ci",ci);
        editor.apply();


        Log.e(TAG,"query.findObjects");

        query.findObjects(new FindListener<Comment>() {
            @Override
            public void done(List<Comment> list, BmobException e) {
                if(e==null){
                    ToastMsg("更新成功");
                    commentList.clear();
                    commentList.addAll(list);
                    Log.e(TAG, "runOnUiThread");

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Log.e(TAG, "run");
                            adapter.notifyDataSetChanged();
                            swipeRefresh.setRefreshing(false);

                        }
                    });
                }else {
                    ToastMsg("网络差");
                }
            }});


        new Thread(new Runnable() {
            @Override
            public void run() {
                Map<String, String> params = new HashMap<>();
                params.put("accessToken",accessToken);
                params.put("deviceSerial",uuid);
                params.put("channelNo","1");
                post("https://open.ys7.com/api/lapp/device/capture",params);
            }
        }).start();
    }
    public String get(String urlPath) {
        HttpURLConnection connection = null;
        InputStream is = null;
        try {
            URL url = new URL(urlPath);
            //获得URL对象
            connection = (HttpURLConnection) url.openConnection();
            //获得HttpURLConnection对象
            connection.setRequestMethod("GET");
            // 默认为GET
            connection.setUseCaches(false);
            //不使用缓存
            connection.setConnectTimeout(10000);
            //设置超时时间
            connection.setReadTimeout(10000);
            //设置读取超时时间
            connection.setDoInput(true);
            //设置是否从httpUrlConnection读入，默认情况下是true;
            if (connection.getResponseCode() == HttpURLConnection.HTTP_OK) {
                //相应码是否为200
                is = connection.getInputStream();
                //获得输入流
                BufferedReader reader = new BufferedReader(new InputStreamReader(is));
                //包装字节流为字符流
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
                return response.toString();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (connection != null) {
                connection.disconnect();
                connection = null;
            }
            if (is != null) {
                try {
                    is.close();
                    is = null;
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }
    private String post(String urlPath, Map<String, String> params) {
        Log.e(TAG, "post: start");

        if (params == null || params.size() == 0) {
            return get(urlPath);
        }
        OutputStream os = null;
        InputStream is = null;
        HttpURLConnection connection = null;
        StringBuffer body = getParamString(params);
        byte[] data = body.toString().getBytes();
        try {
            URL url = new URL(urlPath);
            //获得URL对象
            connection = (HttpURLConnection) url.openConnection();
            //获得HttpURLConnection对象
            connection.setRequestMethod("POST");
            // 设置请求方法为post
            connection.setUseCaches(false);
            //不使用缓存
            connection.setConnectTimeout(10000);
            //设置超时时间
            connection.setReadTimeout(10000);
            //设置读取超时时间
            connection.setDoInput(true);
            //设置是否从httpUrlConnection读入，默认情况下是true;
            connection.setDoOutput(true);
            //设置为true后才能写入参数
            connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            connection.setRequestProperty("Content-Length", String.valueOf(data.length));
            os = connection.getOutputStream();
            os.write(data);
            //写入参数
            Log.e(TAG, "post: connection.getResponseCode");
            if (connection.getResponseCode() == HttpURLConnection.HTTP_OK) {
                //相应码是否为200

                is = connection.getInputStream();

                //获得输入流
                BufferedReader reader = new BufferedReader(new InputStreamReader(is));
                //包装字节流为字符流
                StringBuilder response = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                    if (line.indexOf("picUrl")>0) {
                        picUrl = line.substring(line.indexOf("http"), line.indexOf(".jpg")+4);
                        Log.e(TAG, "post: "+picUrl );
                        Message msg = new Message();
                        msg.what = 0x0001;
                        classroomActivityHandler.sendMessage(msg);
                    }
                }
                Log.e(TAG, "post: "+response);
                return response.toString();
            }else {
                Log.e(TAG, "post 发送请求失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            //关闭
            if (os != null) {
                try {
                    os.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (is != null) {
                try {
                    is.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (connection != null) {
                connection.disconnect();
                connection = null;
            }
        }
        Log.e(TAG, "post: end" );
        return null;
    }

    private StringBuffer getParamString(Map<String, String> params) {
        StringBuffer result = new StringBuffer();
        Iterator<Map.Entry<String, String>> iterator = params.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, String> param = iterator.next();
            String key = param.getKey();
            String value = param.getValue();
            result.append(key).append('=').append(value);
            if (iterator.hasNext()) {
                result.append('&');
            }
        }
        return result;
    }

//分类器
    private void initClassifier() {
        try {
//分类器
            InputStream is = getResources()
                    .openRawResource(R.raw.haarcascade_upperbody);
            File cascadeDir = getDir("haarcascade_upperbody.xml", Context.MODE_PRIVATE);
            File cascadeFile = new File(cascadeDir, "haarcascade_upperbody.xml");
            FileOutputStream os = new FileOutputStream(cascadeFile);
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = is.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
            is.close();
            os.close();

            classifier = new CascadeClassifier(cascadeFile.getAbsolutePath());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void face_Detection() {
        Mat src = new Mat();
        Mat temp = new Mat();
        Mat dst = new Mat();
        Utils.bitmapToMat(selectbp, src);
        Imgproc.cvtColor(src, temp, Imgproc.COLOR_BGRA2BGR);
        Log.i("CV", "image type:" + (temp.type() == CvType.CV_8UC3));
        Imgproc.cvtColor(temp, dst, Imgproc.COLOR_BGR2GRAY);
        int mAbsoluteFaceSize=0;
        float mRelativeFaceSize = 0.2f;
        if (mAbsoluteFaceSize == 0) {
            int height = dst.rows();
            if (Math.round(height * mRelativeFaceSize) > 0) {
                mAbsoluteFaceSize = Math.round(height * mRelativeFaceSize);
            }
        }

        MatOfRect faces = new MatOfRect();
        if (classifier != null)
            classifier.detectMultiScale(dst, faces, 1.1, 3, 2,
                    new Size(mAbsoluteFaceSize, mAbsoluteFaceSize), new Size());
        Rect[] facesArray = faces.toArray();
        Scalar faceRectColor = new Scalar(0, 255, 0, 255);
        for (Rect faceRect : facesArray)
            Imgproc.rectangle(src, faceRect.tl(), faceRect.br(), faceRectColor, 3);
        Utils.matToBitmap(src, selectbp);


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
