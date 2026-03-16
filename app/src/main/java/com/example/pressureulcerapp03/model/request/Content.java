package com.example.pressureulcerapp03.model.request;

public class Content {
    private String type;
    private String image_url;
    private String text;

    // 合并成一个构造器，通过 type 区分是图片还是文本
    public Content(String type, String value) {
        this.type = type;
        if ("input_image".equals(type)) {
            this.image_url = value;
            this.text = null;
        } else if ("input_text".equals(type)) {
            this.text = value;
            this.image_url = null;
        }
    }

    // Getter 方法（必须保留）
    public String getType() { return type; }
    public String getImage_url() { return image_url; }
    public String getText() { return text; }
}
