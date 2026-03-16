package com.example.pressureulcerapp03;
import android.graphics.Bitmap;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
public class BitmapUtils {
    // 把 Bitmap 转成 Base64 字符串
    public static String bitmapToBase64(Bitmap bitmap) {
        // 把图片缩到 480x640，大幅减小体积
        Bitmap resizedBitmap = Bitmap.createScaledBitmap(bitmap, 480, 640, true);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        // 压缩质量降到 20，进一步减小体积
        resizedBitmap.compress(Bitmap.CompressFormat.JPEG, 10, baos);
        byte[] bytes = baos.toByteArray();
        return Base64.encodeToString(bytes, Base64.NO_WRAP);
    }
}
