package com.example.loginregisterapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class HomeListView extends AppCompatActivity {

    private EditText edtPostContent;
    private Button btnPost, btnFriend;
    private ListView lvPosts;
    private List<Post> postList;
    private PostAdapter adapter;
    private String userName;
    private boolean isSortAuthorAsc = true;
    private boolean isSortDateRecentFirst = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home_list_view);
        
        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        // Thiết lập Toolbar làm ActionBar
        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Feed");
            }
        }

        // Ánh xạ
        edtPostContent = findViewById(R.id.edtPostContent);
        btnPost = findViewById(R.id.btnPost);
        btnFriend = findViewById(R.id.btnFriend);
        lvPosts = findViewById(R.id.lvPosts);

        // Lấy tên người dùng
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        userName = sharedPreferences.getString("name", "Anonymous");

        // Khởi tạo danh sách bài post
        postList = new ArrayList<>();
        adapter = new PostAdapter(this, postList, userName != null && userName.equalsIgnoreCase("Admin"));
        lvPosts.setAdapter(adapter);

        // Đăng ký Context Menu cho ListView
        registerForContextMenu(lvPosts);

        if (btnPost != null) {
            btnPost.setOnClickListener(v -> {
                String content = edtPostContent.getText().toString().trim();
                if (content.isEmpty()) {
                    Toast.makeText(this, "Please enter some content", Toast.LENGTH_SHORT).show();
                    return;
                }

                String currentDate = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date());
                SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                String currentAvatar = prefs.getString("avatar_url", "");

                Post newPost = new Post(userName, currentDate, content, currentAvatar);
                postList.add(0, newPost);
                
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
                
                edtPostContent.setText("");
            });
        }

        if (btnFriend != null) {
            btnFriend.setOnClickListener(v -> {
                Intent intent = new Intent(HomeListView.this, FriendActivity.class);
                startActivity(intent);
            });
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (postList != null && adapter != null) {
            SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            String currentAvatar = sharedPreferences.getString("avatar_url", "");
            for (Post p : postList) {
                if (p.getAuthor().equals(userName)) {
                    p.setAvatarUrl(currentAvatar);
                }
            }
            adapter.notifyDataSetChanged();
        }
    }

    // --- Option Menu ---
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.home_options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_profile) {
            startActivity(new Intent(this, HomeAlice.class));
            return true;
        } else if (id == R.id.menu_sort_date) {
            Collections.sort(postList, (p1, p2) -> {
                int res = p2.getDate().compareTo(p1.getDate());
                return isSortDateRecentFirst ? res : -res;
            });
            isSortDateRecentFirst = !isSortDateRecentFirst;
            String msg = isSortDateRecentFirst ? "Sorted by oldest first" : "Sorted by newest first";
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
            adapter.notifyDataSetChanged();
            return true;
        } else if (id == R.id.menu_sort_author) {
            Collections.sort(postList, (p1, p2) -> {
                int res = p1.getAuthor().compareToIgnoreCase(p2.getAuthor());
                return isSortAuthorAsc ? res : -res;
            });
            isSortAuthorAsc = !isSortAuthorAsc;
            adapter.notifyDataSetChanged();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // --- Context Menu ---
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Post Options");
        menu.add(0, v.getId(), 0, "Detail");
        menu.add(0, v.getId(), 0, "Hide");
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        if (info == null || postList == null) return super.onContextItemSelected(item);

        Post selectedPost = postList.get(info.position);

        if (item.getTitle().equals("Detail")) {
            new AlertDialog.Builder(this)
                    .setTitle("Post Detail")
                    .setMessage("Author: " + selectedPost.getAuthor() + "\nDate: " + selectedPost.getDate() + "\n\nContent: " + selectedPost.getContent())
                    .setPositiveButton("OK", null)
                    .show();
            return true;
        } else if (item.getTitle().equals("Hide")) {
            selectedPost.setHidden(true);
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Post hidden", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }
}
