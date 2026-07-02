package com.example.cuistar.test1.adapter;

import android.content.Context;
import android.nfc.Tag;
import android.os.Environment;
import android.support.design.widget.Snackbar;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.activity.ClassroomActivity;
import com.example.cuistar.test1.bean.Comment;

import java.io.File;
import java.util.List;

import cn.bmob.v3.datatype.BmobFile;
import cn.bmob.v3.exception.BmobException;
import cn.bmob.v3.listener.DownloadFileListener;
import cn.bmob.v3.listener.UpdateListener;

/**
 * Created by Cui Star on 2017/7/25.
 */

public class CommentAdapter extends RecyclerView.Adapter<CommentAdapter.ViewHolder> {
    //adapter里面有数据的 list表格
    private static Context mContext;

    private List<Comment> mCommentList;

    //设立一个ViewHolder，使得数据可以显示到正确的位置上
    static class ViewHolder extends RecyclerView.ViewHolder{
        CardView cardView;
        ImageView commentImage;
        TextView commentAuthor;
        TextView commentContent;
        TextView commentClassNum;
        TextView commentClassTime;
        TextView commentDelete;
        Button commentFold;
        boolean foldTrue;
        int lines;

        public ViewHolder(View view){
            super(view);
            cardView = (CardView)view;
            commentImage= (ImageView)view.findViewById(R.id.comment_image);
            commentAuthor = (TextView)view.findViewById(R.id.comment_author);
            commentContent = (TextView)view.findViewById(R.id.comment_content);

            commentClassNum = (TextView)view.findViewById(R.id.comment_classNum);
            commentClassTime = (TextView)view.findViewById(R.id.comment_time);
            commentDelete = (TextView)view.findViewById(R.id.comment_delete);
            commentFold = (Button)view.findViewById(R.id.comment_fold);
            foldTrue = false;
            lines = 0;
        }
    }
    //他的构造函数就是把数据加入这里
    public CommentAdapter(List<Comment> commentList){
        mCommentList = commentList;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        if(mContext == null)
            mContext = parent.getContext();
        View view = LayoutInflater.from(mContext).inflate(R.layout.comment_item, parent, false);
        return new ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(final ViewHolder holder, int position){
        final Comment comment = mCommentList.get(position);
        try {//下载用户头像
            String path = Environment.getExternalStorageDirectory().getPath()+"/User";
            File imagePath = new File(path);
            if (!imagePath.exists()){
                imagePath.mkdir();
            }

            BmobFile image = comment.getAuthor().getUserImage();
            final File imageFile = new File(path, comment.getAuthor().getObjectId() + image.getFilename());
            //文件之前有下载就不重复下载，节约流量
            if(imageFile.exists()){
                Glide.with(mContext)
                        .load(imageFile)
                        .into(holder.commentImage);
            }else {
                image.download(imageFile, new DownloadFileListener() {
                    @Override
                    public void done(String s, BmobException e) {
                        if(e==null){
                            Glide.with(mContext)
                                    .load(imageFile)
                                    .into(holder.commentImage);
                        }else{
                            Log.e("CommentAdapter","image.download");
                        }
                    }

                    @Override
                    public void onProgress(Integer integer, long l) {
                    }
                });
            }

        }catch (Exception e){}
        try {
            holder.commentAuthor.setText(comment.getAuthor().getUsername());
        }catch (Exception e){}
        try {
            holder.commentContent.setText(comment.getContent());
        }catch (Exception e){}
        try{
            holder.commentClassNum.setText(comment.getClassNum());
        }catch (Exception e){}
        try {
            holder.commentClassTime.setText(comment.getCreatedAt());
        }catch (Exception e){}
//设置删除按钮的可见性
        if (MainActivity.user!=null&&MainActivity.user.getObjectId()!=null&&comment.getAuthor()!=null&&comment.getAuthor().getObjectId()!=null&&comment.getAuthor().getObjectId().equals(MainActivity.user.getObjectId())) {
            //可见
            holder.commentDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(final View v) {
                    Comment c = new Comment();
                    c.setObjectId(comment.getObjectId());
                    c.delete(new UpdateListener() {
                        @Override
                        public void done(BmobException e) {
                            if (e==null){
                                mCommentList.remove(holder.getLayoutPosition());
                                notifyItemRemoved(holder.getLayoutPosition());

                                Snackbar.make(v, "删除成功", Snackbar.LENGTH_SHORT)
                                        .show();
                            }else {
                                Snackbar.make(v, "删除失败", Snackbar.LENGTH_SHORT)
                                        .show();
                            }
                        }
                    });
                }
            });
        }else {
            //不可见
            holder.commentDelete.setVisibility(View.INVISIBLE);
            holder.commentDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(ClassroomActivity.mContext, "你点击了按钮", Toast.LENGTH_SHORT).show();
                }
            });


        }
        holder.commentFold.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (holder.foldTrue==true){
                    //展开了
                    holder.foldTrue = false;
                    holder.commentContent.setMaxLines(10);
                    holder.commentFold.setText("展开");
                }else {
                    //没展开
                    holder.foldTrue = true;
                    holder.commentContent.setMaxLines(holder.commentContent.getLineCount()+1);
                    holder.commentFold.setText("收起");
                }
            }
        });

    }
    @Override
    public int getItemCount(){
        return mCommentList.size();
    }

}
