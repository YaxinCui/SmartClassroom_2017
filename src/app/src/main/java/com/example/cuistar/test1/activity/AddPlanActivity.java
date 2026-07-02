package com.example.cuistar.test1.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.example.cuistar.test1.Manager.MyTime;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.bean.PlanItem;

import org.litepal.crud.DataSupport;

import java.util.List;

public class AddPlanActivity extends AppCompatActivity {
    Context mContext;
    private static final String TAG = "AddPlanActivity";
    /**
     * 这里planItem应该得到今天的计划
     */
    PlanItem planItem;
    EditText editText1;
    EditText editText2;
    EditText editText3;
    EditText editText4;
    EditText editText5;
    Button accomplish;
    Button rubbish;
    Button finish;

    public static void actionStart(Context context){
        Intent intent = new Intent(context, AddPlanActivity.class);
        context.startActivity(intent);
    }
    private void initView(){
        accomplish = (Button)findViewById(R.id.add_plan_complate);
        rubbish = (Button)findViewById(R.id.add_plan_rubbish);
        editText1 = (EditText)findViewById(R.id.add_plan_first);
        if (planItem.getContent1()!=null)
        editText1.setText(planItem.getContent1());
        editText2 = (EditText)findViewById(R.id.add_plan_second);
        if (planItem.getContent2()!=null)
        editText2.setText(planItem.getContent2());
        editText3 = (EditText)findViewById(R.id.add_plan_third);
        if (planItem.getContent3()!=null)
        editText3.setText(planItem.getContent3());
        editText4 = (EditText)findViewById(R.id.add_plan_forth);
        if (planItem.getContent4()!=null)
        editText4.setText(planItem.getContent4());
        editText5 = (EditText)findViewById(R.id.add_plan_fifth);
        if (planItem.getContent5()!=null)
        editText5.setText(planItem.getContent5());
        finish = (Button)findViewById(R.id.add_plan_finish);
    }

    private void addListener(){
        rubbish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                planItem.clear();
                planItem.save();
                Toast.makeText(mContext, "已清空",Toast.LENGTH_SHORT).show();
            }
        });
        accomplish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String first = editText1.getText().toString();
                String second = editText2.getText().toString();
                String third = editText3.getText().toString();
                String forth = editText4.getText().toString();
                String fifth = editText5.getText().toString();

                planItem.setContent1(first);
                planItem.setContent2(second);
                planItem.setContent3(third);
                planItem.setContent4(forth);
                planItem.setContent5(fifth);
                planItem.save();
                Toast.makeText(mContext, "设置成功",Toast.LENGTH_SHORT).show();
                finish();
            }
        });
        finish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //这里代表已经完成了任务，应该弹出一个评分表
                View view = View.inflate(mContext,R.layout.add_plan_score, null);
                final EditText score = (EditText)view.findViewById(R.id.add_plan_score_editText);
                AlertDialog.Builder builder = new AlertDialog.Builder(mContext)
                        .setTitle("评分标准如下")
                        .setView(view)
                        .setPositiveButton("确定", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    String first = editText1.getText().toString();
                                    String second = editText2.getText().toString();
                                    String third = editText3.getText().toString();
                                    String forth = editText4.getText().toString();
                                    String fifth = editText5.getText().toString();

                                    planItem.setContent1(first);
                                    planItem.setContent2(second);
                                    planItem.setContent3(third);
                                    planItem.setContent4(forth);
                                    planItem.setContent5(fifth);
                                    planItem.save();
                                    planItem.setScore(Integer.valueOf(score.getText().toString()));
                                    planItem.save();
                                    Toast.makeText(mContext, "打分完毕", Toast.LENGTH_SHORT).show();
                                    finish();
                                }
                            });
                    builder.create()
                            .show();
            }
        });
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_plan);
        mContext = this;
        Log.e(TAG, "onCreate");
        List<PlanItem> last = DataSupport.where("date = ?",MyTime.getStringTime(0)).find(PlanItem.class);
        PlanItem lastPlan = DataSupport.findLast(PlanItem.class);
        if (lastPlan!=null&&!lastPlan.getDate().equals(MyTime.getStringTime(0))&&lastPlan.getScore()==-1)
            lastPlan.setScore(3);
        if (last!=null && last.size()!=0)
            planItem = last.get(0);
        else {
            planItem = new PlanItem();
            planItem.save();
        }
        initView();
        addListener();
    }
}