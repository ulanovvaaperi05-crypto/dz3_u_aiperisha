package com.example.dz3_u_aiperisha;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class BagAdapter extends RecyclerView.Adapter<BagViewHolder> {

    private ArrayList<String> bagList;

    public BagAdapter(ArrayList<String> bagList) {
        this.bagList= bagList;
    }

    @NonNull
    @Override
    public BagViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new BagViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_bag,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull BagViewHolder holder, int position) {
        holder.bind(bagList.get(position));
    }

    @Override
    public int getItemCount() {
        return bagList.size();
    }
}
