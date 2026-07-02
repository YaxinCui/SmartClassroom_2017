package com.example.cuistar.test1.bean;

import cn.bmob.v3.BmobUser;
import cn.bmob.v3.datatype.BmobFile;

/**
 * Created by Cui Star on 2017/7/25.
 */

public class User extends BmobUser {
    private BmobFile userImage;
    private String major;
    private String introduce;
    private String special;
    private String imageUrl;

    public User(String username, BmobFile image){
        this.setUsername(username);
        this.userImage = image;
    }
    public void setNull(){
        setUsername(null);
        setPassword(null);
        setEmail(null);
        setMobilePhoneNumber(null);
        setMobilePhoneNumberVerified(null);
        setObjectId(null);
        setCreatedAt(null);
        userImage = null;
        major = null;
        introduce = null;
        special = null;
        imageUrl = null;
    }
    public User(){
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getIntroduce() {
        return introduce;
    }

    public void setIntroduce(String introduce) {
        this.introduce = introduce;
    }

    public String getSpecial() {
        return special;
    }

    public void setSpecial(String special) {
        this.special = special;
    }

    public BmobFile getUserImage() {
        return userImage;
    }

    public void setUserImage(BmobFile userImage) {
        this.userImage = userImage;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
