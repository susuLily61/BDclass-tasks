package com.bdhomework.bdclasstasks;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    // 和 LoginActivity 保存用户名用的 key 保持一致
    private static final String PREF_PROFILE = "user_profile";
    private static final String KEY_USERNAME = "username";

    private ImageView ivAvatar;
    private TextView tvUsername;
    private TextView tvWelcome;

    private LinearLayout rowProfileInfo;
    private LinearLayout rowFavorite;
    private LinearLayout rowHistory;
    private LinearLayout rowSetting;
    private LinearLayout rowAbout;
    private LinearLayout rowFeedback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // 1. 绑定控件
        ivAvatar = findViewById(R.id.iv_avatar);
        tvUsername = findViewById(R.id.tv_username_value);
        tvWelcome = findViewById(R.id.tv_welcome);

        rowProfileInfo = findViewById(R.id.row_profile_info);
        rowFavorite = findViewById(R.id.row_favorite);
        rowHistory = findViewById(R.id.row_history);
        rowSetting = findViewById(R.id.row_setting);
        rowAbout = findViewById(R.id.row_about);
        rowFeedback = findViewById(R.id.row_feedback);

        // 2. 从 SharedPreferences 里读用户名（在登录成功时已经保存）
        SharedPreferences sp = getSharedPreferences(PREF_PROFILE, MODE_PRIVATE);
        String username = sp.getString(KEY_USERNAME, "用户名");

        tvUsername.setText(username);
        if (tvWelcome != null) {
             tvWelcome.setText("欢迎你，" + username + "，来到信息App");
        }

        // 3. 各控件点击事件 —— 只做 Toast
        ivAvatar.setOnClickListener(v ->
                Toast.makeText(this, "点击了头像（可以扩展为更换头像）", Toast.LENGTH_SHORT).show()
        );

        rowProfileInfo.setOnClickListener(v ->
                Toast.makeText(this, "点击：个人信息", Toast.LENGTH_SHORT).show()
        );

        rowFavorite.setOnClickListener(v ->
                Toast.makeText(this, "点击：我的收藏", Toast.LENGTH_SHORT).show()
        );

        rowHistory.setOnClickListener(v ->
                Toast.makeText(this, "点击：浏览历史", Toast.LENGTH_SHORT).show()
        );

        rowSetting.setOnClickListener(v ->
                Toast.makeText(this, "点击：设置", Toast.LENGTH_SHORT).show()
        );

        rowAbout.setOnClickListener(v ->
                Toast.makeText(this, "点击：关于我们", Toast.LENGTH_SHORT).show()
        );

        rowFeedback.setOnClickListener(v ->
                Toast.makeText(this, "点击：意见反馈", Toast.LENGTH_SHORT).show()
        );
    }
}
