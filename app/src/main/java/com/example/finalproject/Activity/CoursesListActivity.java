package com.example.finalproject.Activity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finalproject.Adapter.CoursesAdapter;
import com.example.finalproject.Domain.CoursesDomain;
import com.example.finalproject.R;

import java.util.ArrayList;

public class CoursesListActivity extends AppCompatActivity {
    private RecyclerView.Adapter adapterCourseList;
    private RecyclerView recyclerViewCourse;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_courseslist);

        
        initRecyclerView();
    }

    private void initRecyclerView() {
        ArrayList<CoursesDomain> items=new ArrayList<>();
        items.add(new CoursesDomain("Advanced certification program in AI",169.0,"ic_1"));
        items.add(new CoursesDomain("Google Cloud Platform Architecture",69.0,"ic_2"));
        items.add(new CoursesDomain("Fundamental of java Programming",150.0,"ic_3"));
        items.add(new CoursesDomain("Introduction to UI design history",79.0,"ic_4"));
        items.add(new CoursesDomain("PG Program in Big Data Engineering",49.0,"ic_5"));
        items.add(new CoursesDomain("高级人工智能认证项目",100.0,"ic_1"));
        items.add(new CoursesDomain("谷歌云平台架构",419.0,"ic_2"));


        recyclerViewCourse=findViewById(R.id.view);
        recyclerViewCourse.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.VERTICAL, false));

        adapterCourseList=new CoursesAdapter(items);
        recyclerViewCourse.setAdapter(adapterCourseList);

        

    }
}