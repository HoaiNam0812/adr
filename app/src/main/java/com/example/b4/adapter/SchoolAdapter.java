package com.example.b4.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.b4.R;
import com.example.b4.model.School;

import java.util.ArrayList;

public class SchoolAdapter extends BaseAdapter {
    private  final Context context;
    private final ArrayList<School> list;

    public SchoolAdapter(Context context, ArrayList<School> list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int i, View view, ViewGroup parent) {
        LayoutInflater a = ((Activity)context).getLayoutInflater();
        view = a.inflate(R.layout.item_spinner1,parent,false);
        ImageView ima = view.findViewById(R.id.imagehinh);
        TextView tv = view.findViewById(R.id.txtanh);
        ima.setImageResource(list.get(i).getHinh());
        tv.setText(list.get(i).getTen());

        return view;
    }
}
