package com.example.b4.adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.b4.R;
import com.example.b4.model.SinhVien;

import java.util.ArrayList;

public class SinhVienAdapter extends BaseAdapter {
    Context context;
    ArrayList<SinhVien> list;

    public SinhVienAdapter() {
    }

    public SinhVienAdapter(Context context, ArrayList<SinhVien> list) {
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
    public View getView(int position, View view, ViewGroup parent) {

        LayoutInflater a = ((Activity)context).getLayoutInflater();
        view = a.inflate(R.layout.item_home,parent,false);
        TextView txttencs = view.findViewById(R.id.txttencs);
        TextView txthoten = view.findViewById(R.id.txthoten);
        TextView txtdiachi = view.findViewById(R.id.txtdiachi);
        Button btnupdate = view.findViewById(R.id.btnupdate);
        Button btndelete = view.findViewById(R.id.btndelete);

        txttencs.setText(list.get(position).getTencs());
        txthoten.setText(list.get(position).getHoten());
        txtdiachi.setText(list.get(position).getDiachi());
        btndelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                list.remove(position);
                notifyDataSetChanged();
            }
        });
        SinhVien sv = list.get(position);
        btnupdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDialog(sv);
            }
        });
        return view;
    }
    public  void  openDialog(SinhVien sv) {

        AlertDialog.Builder builder=new AlertDialog.Builder(context);
        LayoutInflater inflater=((Activity)context).getLayoutInflater();
        View view=inflater.inflate(R.layout.item_update,  null);
        builder.setView(view);
        Dialog dialog=builder.create();
        dialog.show();
        EditText txtcs = view.findViewById(R.id.txttencs);
        EditText txthoten = view.findViewById(R.id.txthoten);
        EditText txtdiachi = view.findViewById(R.id.txtdiachi);
        Button btnsua=view.findViewById(R.id.btnsua);
        txtcs.setText(sv.getTencs());
        txthoten.setText(sv.getHoten());
        txtdiachi.setText(sv.getDiachi());
        btnsua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sv.setTencs(txtcs.getText().toString().trim());
                sv.setHoten(txthoten.getText().toString().trim());
                sv.setDiachi(txtdiachi.getText().toString().trim());
                notifyDataSetChanged();
                dialog.dismiss();
            }
        });

    }
}
