package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AppAdapter extends RecyclerView.Adapter<AppAdapter.ViewHolder> {

    ArrayList<AppModel> list;

    public AppAdapter(ArrayList<AppModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_row, parent, false);

        int height = parent.getMeasuredHeight() / 7;
        ViewGroup.LayoutParams lp = view.getLayoutParams();
        lp.height = height;
        view.setLayoutParams(lp);

//        view.setBackgroundColor(0xFFFF0000); // أحمر
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AppModel model = list.get(position);

        holder.name.setText(model.getName());
        holder.icon.setImageResource(model.getIcon());

        holder.rank.setText(String.valueOf(position + 1));

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView icon;
        TextView name, details, rank; // أضفناهم هنا

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            icon = itemView.findViewById(R.id.appIcon);
            name = itemView.findViewById(R.id.appName);
            details = itemView.findViewById(R.id.appDetails); // ربطنا التفاصيل
            rank = itemView.findViewById(R.id.tvRank); // ربطنا الرقم
        }
    }
}