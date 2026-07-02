package com.example.cuistar.test1.bean;

import java.io.File;

import cn.bmob.v3.BmobObject;

/**
 * Created by Cui Star on 2017/7/31.
 */

public class SchoolNotice extends BmobObject {
/*
一个通知要有
1，图片
2，说明
3，跳转网址
*/
    public String url;
    public File image;
    public String content;

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public File getImage() {
        return image;
    }

    public void setImage(File image) {
        this.image = image;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
