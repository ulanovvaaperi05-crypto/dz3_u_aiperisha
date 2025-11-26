package com.example.dz3_u_aiperisha;

import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import org.jspecify.annotations.NonNull;

public class BagViewHolder extends RecyclerView.ViewHolder {

    TextView tv_name;

    public BagViewHolder(@NonNull View itemView) {
        super(itemView);
        int bag;
        tv_name=itemView.findViewById(R.id.tv_name);
    }
    public void bind(String bag){
        tv_name.setText(bag);
    }
}

