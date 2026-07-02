package com.example.cuistar.test1.fragments;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.cuistar.test1.R;

/**
 * Created by Cui Star on 2017/7/29.
 */

public class TabFragment extends Fragment{

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.tab, container, false);
        Button button = (Button)view.findViewById(R.id.nowtab);
        button.setText("TAB");
        return view;

    }
}
