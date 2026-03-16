package com.example.pressureulcerapp03;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class ui {
    private final View rootView;
    private final TextView tvname;
    private final ImageView tvimageView;
    private final Button tvbutton;
    private final TextView tvtextView;
    private final TextView tvresult;

public ui(Context context){
// 加载布局文件
    rootView = LayoutInflater.from(context).inflate(R.layout.home_page, null);
// 找到所有控件
    tvname = rootView.findViewById(R.id.name);
    tvimageView = rootView.findViewById(R.id.imageView);
    tvbutton = rootView.findViewById(R.id.button);
    tvtextView = rootView.findViewById(R.id.textView);
    tvresult = rootView.findViewById(R.id.result);

}
    // 获取整个UI的根视图，用于在Activity中显示
    public View getRootView() {
        return rootView;
    }
    // 设置结果文本的方法，供外部调用
    public void setResultText(String result) {
        tvresult.setText(result);
    }
    // 设置拍照按钮点击事件的方法
    public void setOnTakePhotoClickListener(View.OnClickListener listener) {
        tvbutton.setOnClickListener(listener);

    }


}
