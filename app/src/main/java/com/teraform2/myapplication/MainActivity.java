package com.teraform2.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.teraform2.mylibrary.TimeTracker;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TimeTracker t;
    }
}