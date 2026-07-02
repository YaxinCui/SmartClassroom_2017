package com.example.cuistar.test1.activity;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.icu.util.Calendar;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.support.annotation.RequiresApi;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import com.example.cuistar.test1.MainActivity;
import com.example.cuistar.test1.Manager.DayLeft;
import com.example.cuistar.test1.R;
import com.example.cuistar.test1.adapter.ExamAdapter;
import com.example.cuistar.test1.bean.Exam;
import com.example.cuistar.test1.fragments.MyTestFragment;

import org.litepal.crud.DataSupport;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by xiaoqi on 2017/9/21.
 */

public class Add_Exam extends AppCompatActivity {

    private static final String TAG = "Add_Exam";
    private Context mContext;
    EditText test_name;
    Button test_time;
    EditText test_location;
    EditText test_tag;

    Button cancel;
    Button create;
    RecyclerView recyclerView;
    ExamAdapter examAdapter;
    List<Exam>examList=new ArrayList<>();

    Exam exam = new Exam();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.exam_creator);
        mContext = this;

        test_name = (EditText) findViewById(R.id.test_name);
        test_time = (Button) findViewById(R.id.test_time);
        test_location = (EditText) findViewById(R.id.test_location);
        test_tag = (EditText) findViewById(R.id.test_tag);
        cancel=(Button)findViewById(R.id.cancel);

        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        create=(Button)findViewById(R.id.create);
        create.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClick(View v) {
                exam.setExamName(test_name.getText().toString());
                exam.setExamLocation(test_location.getText().toString());
                exam.setExamTime(test_time.getText().toString());
                exam.setExamTag(test_tag.getText().toString());
                if (test_name.getText()==null||test_name.getText().toString().equals(""))
                    Toast.makeText(mContext, "请输入考试名称", Toast.LENGTH_SHORT).show();
                else if (test_time.getText().toString().equals(""))
                    Toast.makeText(mContext, "请输入考试时间", Toast.LENGTH_SHORT).show();
                else {
                    exam.save();
                    Message message = new Message();
                    message.what = 0x1301;
                    MainActivity.meFragment.myTestFragment.myTestHandler.sendMessage(message);

                    finish();
                }
                /**
                 * bug
                 * 待测试，
                 */
            }
        });


        test_time.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClick(View view) {
                showTimeSelectDialog((TextView)view);
            }
        });
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    public void showTimeSelectDialog(final TextView view){

        final StringBuffer time=new StringBuffer();
        final Calendar calendar=Calendar.getInstance();
        final int year=calendar.get(Calendar.YEAR);
        final int month=calendar.get(Calendar.MONTH);
        final int day=calendar.get(Calendar.DAY_OF_MONTH);
        int hour=calendar.get(Calendar.AM);
        int minute=calendar.get(Calendar.MINUTE);


        final TimePickerDialog timePickerDialog=new TimePickerDialog(Add_Exam.this, new TimePickerDialog.OnTimeSetListener() {
            @Override
            public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                time.append(" "+hourOfDay+":"+minute);
                exam.setHour(hourOfDay);
                exam.setMinute(minute);
                test_time.setText(time);
            }
        },hour,minute,true);
        DatePickerDialog datePickerDialog=new DatePickerDialog(Add_Exam.this, new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                month=month+1;
                time.append(year+"年"+month+"月"+day+"日");
                test_time.setText(time);
                exam.setYear(year);
                exam.setMonth(month);
                exam.setDay(day);
                Log.e(TAG,exam.toString());
                timePickerDialog.show();
            }
        },year,month,day);
        datePickerDialog.show();
    }

}
