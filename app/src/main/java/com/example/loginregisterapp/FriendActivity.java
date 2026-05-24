package com.example.loginregisterapp;

import android.Manifest;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class FriendActivity extends AppCompatActivity {

    private static final int PERMISSIONS_REQUEST_READ_CONTACTS = 100;
    private ListView lvFriends;
    private List<Friend> fullList; // Chứa tất cả dữ liệu
    private List<Friend> displayList; // Dữ liệu lọc để hiển thị
    private FriendAdapter adapter;
    private Button btnFilterAll, btnFilterFriends;
    private TextView txtHeader;
    private boolean isShowingSuggestions = true; // Lưu trạng thái tab hiện tại

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_friend);

        // Xử lý Padding cho giao diện tràn viền
        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        Toolbar toolbar = findViewById(R.id.toolbarFriend);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Danh sách bạn bè");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        lvFriends = findViewById(R.id.lvFriends);
        btnFilterAll = findViewById(R.id.btnFilterAll);
        btnFilterFriends = findViewById(R.id.btnFilterFriends);
        txtHeader = findViewById(R.id.txtSuggestionHeader);

        fullList = new ArrayList<>();
        displayList = new ArrayList<>();
        adapter = new FriendAdapter(this, displayList);
        
        // QUAN TRỌNG: Lắng nghe sự thay đổi trạng thái từ Adapter để lọc lại danh sách
        adapter.setOnStateChangedListener(() -> {
            filterList(isShowingSuggestions);
        });
        
        lvFriends.setAdapter(adapter);

        // Nút "Kết bạn" hiển thị gợi ý
        btnFilterAll.setOnClickListener(v -> filterList(true)); 
        // Nút "Bạn bè" hiển thị danh sách đã kết nối
        btnFilterFriends.setOnClickListener(v -> filterList(false)); 

        checkPermissionAndLoadFriends();
    }

    private void filterList(boolean showSuggestions) {
        this.isShowingSuggestions = showSuggestions;
        displayList.clear();
        for (Friend f : fullList) {
            if (f.isSuggested() == showSuggestions) {
                displayList.add(f);
            }
        }
        
        if (showSuggestions) {
            txtHeader.setText("Gợi ý kết bạn (Từ danh bạ & Hệ thống)");
            btnFilterAll.setAlpha(1.0f);
            btnFilterFriends.setAlpha(0.5f);
        } else {
            txtHeader.setText("Danh sách bạn bè đã kết nối");
            btnFilterAll.setAlpha(0.5f);
            btnFilterFriends.setAlpha(1.0f);
        }
        
        adapter.notifyDataSetChanged();
    }

    private void checkPermissionAndLoadFriends() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.READ_CONTACTS},
                    PERMISSIONS_REQUEST_READ_CONTACTS);
        } else {
            loadData();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSIONS_REQUEST_READ_CONTACTS) {
            loadData();
        }
    }

    private void loadData() {
        fullList.clear();
        // 1. Load danh bạ thật trước (Sẽ hiện lên đầu ở tab Gợi ý)
        loadRealContacts();
        // 2. Load dữ liệu mẫu
        loadMockData();
        // Mặc định hiện tab gợi ý
        filterList(true);
    }

    private void loadRealContacts() {
        try {
            Cursor cursor = getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                    null, null, null, null);

            if (cursor != null) {
                int nameIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME);
                int numberIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER);

                int count = 0;
                while (cursor.moveToNext() && count < 10) { 
                    String name = cursor.getString(nameIndex);
                    String number = cursor.getString(numberIndex);
                    fullList.add(new Friend(name + " (Từ danh bạ)", number, true));
                    count++;
                }
                cursor.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadMockData() {
        fullList.add(new Friend("Alice Johnson", "0987123456", true));
        fullList.add(new Friend("Bob Smith", "0912345678", true));
        fullList.add(new Friend("David Wilson", "0945678901", true));
        fullList.add(new Friend("Eva Green", "0956789012", true));
        
        fullList.add(new Friend("Charlie Brown", "0934567890", false));
        fullList.add(new Friend("Frank Miller", "0967890123", false));
        fullList.add(new Friend("Jack Sparrow", "0901234567", false));
        fullList.add(new Friend("Grace Hopper", "0978901234", false));
        fullList.add(new Friend("Hank Pym", "0989012345", false));
        fullList.add(new Friend("Ivy Queen", "0990123456", false));
        fullList.add(new Friend("Kevin Hart", "0911223344", false));
        fullList.add(new Friend("Lara Croft", "0922334455", false));
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
