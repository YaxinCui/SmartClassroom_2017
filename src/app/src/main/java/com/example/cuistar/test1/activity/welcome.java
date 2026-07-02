package com.example.cuistar.test1.activity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.RequiresApi;
import android.support.v7.app.AppCompatActivity;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.SimpleTarget;
import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.R;

import static com.zzti.fengyongge.imagepicker.util.FileUtils.init;

/**
 * Created by Cui Star on 2017/10/4.
 */


public class welcome extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState){

        super.onCreate(savedInstanceState);
        setContentView(R.layout.welcome);

        final ImageView imageView=(ImageView)findViewById(R.id.loadImage);
        AlphaAnimation animation=new AlphaAnimation(0.1f,1.0f);


        animation.setDuration(1500);

        imageView.setAnimation(animation);


        Glide.with(this)
                .load(R.drawable.welcome_01)
                .into(new SimpleTarget<GlideDrawable>() {
                    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
                    @Override
                    public void onResourceReady(GlideDrawable resource, GlideAnimation<? super GlideDrawable> glideAnimation) {
                        imageView.setBackground(resource);
                    }
                });
        animation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
                init();
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                Intent intent=new Intent(welcome.this,MainActivity.class);
                startActivity(intent);
                finish();
            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }
        });

    }
}


