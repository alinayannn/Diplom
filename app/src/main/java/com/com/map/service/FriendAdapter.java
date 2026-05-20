package com.com.map.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.com.map.R;
import com.com.map.model.dto.DTOFriends;

import java.util.ArrayList;
import java.util.List;

public class FriendAdapter extends RecyclerView.Adapter<FriendAdapter.MyViewHolder> {
    private Context context;
    private List<DTOFriends> friends;

    public FriendAdapter(Context context, List<DTOFriends> friends){
        this.context = context;
        this.friends = friends;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.friend_list, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        DTOFriends friend = friends.get(position);

        @SuppressLint("DefaultLocale") String info = String.format(
                "Дос %d\nAты: %s %s\nТелефону: %s\nEmail: %s\nУнаа: %s (%s)\nЛокациясы: %s\nСтатусу: %s",
                (position + 1),
                friend.getName(),
                friend.getSurname(),
                friend.getPhone(),
                friend.getEmail(),
                friend.getMarkCar(),
                friend.getNumberCar(),
                friend.getGeoLocation(),
                friend.getStatus()
        );

        holder.textView.setText(info);
    }

    @Override
    public int getItemCount() {
        return friends.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView textView;
        public MyViewHolder(View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.textView13);
        }
    }
}
