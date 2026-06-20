package com.example.pressureulcerapp03;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.example.pressureulcerapp03.api.DoubaoApiService;
import com.example.pressureulcerapp03.model.response.ArkResponse;
import com.google.gson.Gson;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {
    private ui ui;
    // 控件声明（Java 标准写法）
    // 仅保留拍照相关控件
    private Button btnCamera;
    private ImageView ivImage;

    // 请求码
    private static final int REQUEST_CAMERA = 100;
    private static final int REQUEST_CAMERA_PERMISSION = 102;

    // 存储拍照后的图片
    private Bitmap mBitmap;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 初始化ui类（传入Context）
        ui = new ui(this);
        // 加载ui的根视图到Activity
        setContentView(ui.getRootView());

        // 绑定控件
        btnCamera = findViewById(R.id.button);
        ivImage = findViewById(R.id.imageView);
        // 设置拍照按钮点击事件
        ui.setOnTakePhotoClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 这里写你的拍照逻辑
                if (checkCameraPermission()) {
                    // 有权限 → 直接打开相机
                    takePhoto();
                } else {
                    // 无权限 → 申请权限
                    requestCameraPermission();
                }
            }
        });
    }


    // 检查相机权限
    private boolean checkCameraPermission() {
        return ContextCompat.checkSelfPermission(this, android.Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED;
    }

    // 申请相机权限
    private void requestCameraPermission() {
        ActivityCompat.requestPermissions(this,
                new String[]{android.Manifest.permission.CAMERA},
                REQUEST_CAMERA_PERMISSION);
    }


    // 拍照方法示例（可替换为你的相机逻辑）
    private void takePhoto() {
        // 第一步：检查相机权限
        if (ContextCompat.checkSelfPermission(this, android.Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            // 没权限 → 申请权限
            ActivityCompat.requestPermissions(this,
                    new String[]{android.Manifest.permission.CAMERA},
                    REQUEST_CAMERA_PERMISSION);
            return; // 等权限回调后再继续
        }

        // 第二步：有权限 → 打开系统相机
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        startActivityForResult(intent, REQUEST_CAMERA);

    }
    // 权限申请结果回调
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // 权限通过 → 打开相机
                takePhoto();
            } else {
                Toast.makeText(this, "Camera permission denied, unable to take photos", Toast.LENGTH_SHORT).show();
            }
        }
    }
        // 拍照结果回调
        @Override
        protected void onActivityResult ( int requestCode, int resultCode, Intent data){
            super.onActivityResult(requestCode, resultCode, data);
            if (resultCode == RESULT_OK && requestCode == REQUEST_CAMERA) {
                // 获取拍照返回的缩略图 Bitmap
                mBitmap = (Bitmap) data.getExtras().get("data");
                String base64Image = BitmapUtils.bitmapToBase64(mBitmap);
// 拼接成 data URL 格式（很多模型要求这种格式）
                String imageUrl = "data:image/jpeg;base64," + base64Image;
                String question = "这是一张压疮部位的照片，请判断该压力性损伤的分期，并直接给出结果,结果直接用英文显示";
                Properties properties = new Properties();
                try {
                    FileInputStream fis = new FileInputStream(new File(getFilesDir().getParent(), "local.properties"));
                    properties.load(fis);
                    fis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                    // 如果读不到，可以从系统环境变量或 BuildConfig 读取
                }
                String apiKey = properties.getProperty("API_KEY");

                DoubaoApiService service = DoubaoApiService.builder()
                        .apiKey(apiKey)
                        .build();

                new Thread(() -> {
                    TextView tvResult = findViewById(R.id.result);
                    if (tvResult == null) {
                        Toast.makeText(MainActivity.this, "找不到结果显示控件", Toast.LENGTH_LONG).show();
                        return;
                    }
                    try {
                        ArkResponse response = service.analyzePressureSore(imageUrl, question);
                        Log.d("API_RESPONSE", new Gson().toJson(response));
                        runOnUiThread(() -> {
                            try {
                                if (response.getOutput() != null && !response.getOutput().isEmpty()) {
                                    // 遍历 output，找到 type="message" 的那条
                                    for (ArkResponse.Output output : response.getOutput()) {
                                        if ("message".equals(output.getType()) && output.getContent() != null && !output.getContent().isEmpty()) {
                                            // 拿到最终识别结果文本
                                            String result = output.getContent().get(0).getText();
                                            tvResult.setText("Identification result：" + result);
                                            return;
                                        }
                                    }
                                    tvResult.setText("No identification result found, please try again");
                                } else {
                                    tvResult.setText("No pressure ulcer features detected, please try again");
                                }
                            } catch (Exception e) {
                                tvResult.setText("Analysis result failed：" + e.getMessage());
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                        runOnUiThread(() -> {
                            // TextView tvResult = findViewById(R.id.result);
                            tvResult.setText("Request failed: " + e.getMessage());
                        });
                    }
                }).start();
                // 显示在界面上
                ivImage.setImageBitmap(mBitmap);
                Toast.makeText(this, "The photo has been taken.Identification can be performed.", Toast.LENGTH_SHORT).show();
            }
        }
    }

