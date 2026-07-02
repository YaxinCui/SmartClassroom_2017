package com.example.cuistar.test1.activity;

import android.content.Context;
import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.bean.Comment;

import cn.bmob.v3.exception.BmobException;
import cn.bmob.v3.listener.SaveListener;

public class WriteComment extends AppCompatActivity {

    Context mContext;
    String classroom;

    public static void actionStart(Context context, String classroom){
        Intent intent = new Intent(context, WriteComment.class);
        intent.putExtra("classroom",classroom);
        context.startActivity(intent);
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_write_comment);
        mContext = this;
        Intent intent = getIntent();
        classroom = intent.getStringExtra("classroom");

        final Button finish = (Button)findViewById(R.id.finish);
        Button publish = (Button)findViewById(R.id.publish);
        final EditText publishCommentContent = (EditText)findViewById(R.id.publish_comment_content);

        finish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //取消
                finish();
            }
        });

        publish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(MainActivity.user==null){
                    Toast.makeText(mContext, "请登录后再评论",Toast.LENGTH_SHORT).show();
                }
                else{
                    String publishContent = publishCommentContent.getText().toString();
                    String publishClassroom= classroom;
                    Comment comment = new Comment();
                    comment.setClassNum(publishClassroom);
                    comment.setContent(publishContent);
                    comment.setAuthor(MainActivity.user);
                    comment.save(new SaveListener<String>() {
                        @Override
                        public void done(String s, BmobException e) {
                            if(e==null){
                                Toast.makeText(ClassroomActivity.mContext,"发布成功",Toast.LENGTH_SHORT).show();
                                finish();
                            }else{
                                Toast.makeText(ClassroomActivity.mContext, "发布失败", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });

                }
            }
        });

    }
}
