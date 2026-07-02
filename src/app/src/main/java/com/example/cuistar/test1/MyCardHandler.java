package com.example.cuistar.test1;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.crazysunj.cardslideview.CardHandler;
import com.crazysunj.cardslideview.CardViewPager;
import com.crazysunj.cardslideview.ElasticCardView;
import com.example.cuistar.test1.activity.JiaoxuelouActivity;
import com.example.cuistar.test1.activity.MinzulouActivity;
import com.example.cuistar.test1.bean.Building;

/**
 * Created by Cui Star on 2017/9/24.
 */

public class MyCardHandler implements CardHandler<Building> {
    private static final String TAG = "MyCardHandler";

    public static Handler myCardHandler = new Handler(){
        @Override
        public void handleMessage(Message message){
            switch (message.what){
                case 0x3001:
                    Log.e(TAG, "myCardHandler 已经收到消息");
                    // refreshRecommend();
                    break;

                default:

                    break;
            }
        }
    };



    @Override
    public View onBind(final Context context, final Building data, final int position, @CardViewPager.TransformerMode final int mode){

        View view = View.inflate(context, R.layout.test_building_item, null);
        //只初始化一次，节约资源

        ElasticCardView cardView = (ElasticCardView)view.findViewById(R.id.building_item_cardView);
        ImageView imageView = (ImageView)view.findViewById(R.id.building_item_imageView);
        TextView buildingName = (TextView)view.findViewById(R.id.building_item_buildingName);


        Log.e(TAG, "MyCardHandler is started "+ String.valueOf(position));

        boolean isCard = mode==CardViewPager.MODE_CARD;

        cardView.setPreventCornerOverlap(isCard);
        cardView.setUseCompatPadding(isCard);

        String name = data.getName();
        int id = data.getId();
        Glide.with(context)
                .load(id)
                .into(imageView);
        buildingName.setText(name);

        view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (data.getArray()==0){
                    Toast.makeText(context,"请打开其他项", Toast.LENGTH_SHORT).show();
                }else if (data.getArray()==1)
                    JiaoxuelouActivity.startIntent(context);
                else  if (data.getArray()==2){
                    MinzulouActivity.startIntent(context);
                }
                else{
                    Toast.makeText(context, "待开发...", Toast.LENGTH_SHORT).show();
                }
            }
        });


        return view;
    }
}
