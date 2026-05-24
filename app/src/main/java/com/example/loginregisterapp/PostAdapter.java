package com.example.loginregisterapp;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;

import java.util.List;

public class PostAdapter extends BaseAdapter {
    private Context context;
    private List<Post> postList;
    private boolean isHost;

    public PostAdapter(Context context, List<Post> postList, boolean isHost) {
        this.context = context;
        this.postList = postList;
        this.isHost = isHost;
    }

    @Override
    public int getCount() {
        return postList.size();
    }

    @Override
    public Object getItem(int position) {
        return postList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_post, parent, false);
        }

        Post post = postList.get(position);

        ImageView imgAvatar = convertView.findViewById(R.id.imgAvatar);
        TextView txtAuthor = convertView.findViewById(R.id.txtAuthor);
        TextView txtDate = convertView.findViewById(R.id.txtDate);
        TextView txtContent = convertView.findViewById(R.id.txtContent);

        // Hiển thị avatar bằng Glide
        if (post.getAvatarUrl() != null && !post.getAvatarUrl().isEmpty()) {
            Glide.with(context)
                    .load(post.getAvatarUrl())
                    .placeholder(android.R.drawable.sym_def_app_icon)
                    .error(android.R.drawable.sym_def_app_icon)
                    .circleCrop()
                    .into(imgAvatar);
        } else {
            imgAvatar.setImageResource(android.R.drawable.sym_def_app_icon);
        }

        txtAuthor.setText(post.getAuthor());
        txtDate.setText(post.getDate());

        // Xử lý ẩn nội dung
        if (post.isHidden() && !isHost) {
            txtContent.setText("--- This post has been hidden ---");
            txtContent.setAlpha(0.5f);
        } else {
            txtContent.setText(post.getContent());
            txtContent.setAlpha(1.0f);
        }

        // Sự kiện click vào avatar
        imgAvatar.setOnClickListener(v -> {
            Intent intent = new Intent(context, HomeAlice.class);
            context.startActivity(intent);
        });

        return convertView;
    }
}
