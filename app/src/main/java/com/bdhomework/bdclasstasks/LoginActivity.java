package com.bdhomework.bdclasstasks;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername;
    private EditText etPassword;
    private Button btnLogin;
    private LinearLayout btnWechat;
    private LinearLayout btnApple;

    private UserDbHelper dbHelper;

    private static final String PREF_PROFILE = "user_profile";
    private static final String KEY_NICKNAME = "nickname";
    private static final String KEY_SIGNATURE = "signature";
    private static final String KEY_USERNAME = "username";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = new UserDbHelper(this);

        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        btnLogin = findViewById(R.id.btn_login);
        btnWechat = findViewById(R.id.btn_wechat_login);
        btnApple = findViewById(R.id.btn_apple_login);

        btnLogin.setOnClickListener(v -> doLogin());

        btnWechat.setOnClickListener(v ->
                Toast.makeText(this, "微信登录点击了（仅展示 Toast）", Toast.LENGTH_SHORT).show()
        );

        btnApple.setOnClickListener(v ->
                Toast.makeText(this, "Apple 登录点击了（仅展示 Toast）", Toast.LENGTH_SHORT).show()
        );
    }

    private void doLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (TextUtils.isEmpty(username)) {
            Toast.makeText(this, "请输入用户名", Toast.LENGTH_SHORT).show();
            return;
        }
        if (TextUtils.isEmpty(password)) {
            Toast.makeText(this, "请输入密码", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean valid = dbHelper.checkUser(username, password);
        if (!valid) {
            Toast.makeText(this, "账号或密码错误（预埋账号：admin / 123456）", Toast.LENGTH_SHORT).show();
            return;
        }

        // 登录成功：初始化 / 更新用户信息到 SharedPreferences
        SharedPreferences sp = getSharedPreferences(PREF_PROFILE, MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putString(KEY_USERNAME, username);

        // 如果之前没设置过昵称/签名，就给默认值
        if (!sp.contains(KEY_NICKNAME)) {
            editor.putString(KEY_NICKNAME, username); // 默认昵称 = 用户名
        }
        if (!sp.contains(KEY_SIGNATURE)) {
            editor.putString(KEY_SIGNATURE, "这个人很懒，什么签名都没写。");
        }
        editor.apply();

        // 跳转到个人中心
        Intent intent = new Intent(this, ProfileActivity.class);
        startActivity(intent);

        finish();
    }
}