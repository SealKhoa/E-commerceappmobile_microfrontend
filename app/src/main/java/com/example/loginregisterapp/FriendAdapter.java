package com.example.loginregisterapp;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

public class FriendAdapter extends BaseAdapter {
    private Context context;
    private List<Friend> friendList;
    private Runnable onStateChangedListener;

    public FriendAdapter(Context context, List<Friend> friendList) {
        this.context = context;
        this.friendList = friendList;
    }

    public void setOnStateChangedListener(Runnable listener) {
        this.onStateChangedListener = listener;
    }

    @Override
    public int getCount() {
        return friendList.size();
    }

    @Override
    public Object getItem(int position) {
        return friendList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_friend, parent, false);
        }

        Friend friend = friendList.get(position);

        TextView txtName = convertView.findViewById(R.id.txtFriendName);
        TextView txtPhone = convertView.findViewById(R.id.txtFriendPhone);
        Button btnConnect = convertView.findViewById(R.id.btnConnect);

        txtName.setText(friend.getName());
        txtPhone.setText(friend.getPhoneNumber());

        // Update UI based on Friend's state
        if (!friend.isSuggested()) {
            btnConnect.setText("Bạn bè");
            btnConnect.setEnabled(false);
            btnConnect.setAlpha(0.6f);
        } else if (friend.isPending()) {
            btnConnect.setText("Đang chờ");
            btnConnect.setEnabled(false);
            btnConnect.setAlpha(0.8f);
        } else {
            btnConnect.setText("Add");
            btnConnect.setEnabled(true);
            btnConnect.setAlpha(1.0f);
        }

        // Click listener for the Add button
        btnConnect.setOnClickListener(v -> {
            if (friend.isSuggested() && !friend.isPending()) {
                friend.setPending(true);
                Toast.makeText(context, "Đã gửi lời mời đến " + friend.getName(), Toast.LENGTH_SHORT).show();
                notifyDataSetChanged();

                // Mock logic: Automatically "accept" friend request after 2 seconds
                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                    friend.setPending(false);
                    friend.setSuggested(false); // Now officially a friend
                    Toast.makeText(context, friend.getName() + " đã chấp nhận kết bạn!", Toast.LENGTH_SHORT).show();
                    
                    if (onStateChangedListener != null) {
                        onStateChangedListener.run();
                    } else {
                        notifyDataSetChanged();
                    }
                }, 2000);
            }
        });

        return convertView;
    }
}
