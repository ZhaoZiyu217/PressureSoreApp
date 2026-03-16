package com.example.pressureulcerapp03.model.request;
import com.google.gson.annotations.SerializedName;

import java.util.List;
public class ArkRequest {
    private String model;
    private List<InputItem> input; // 顶层是 input 数组

    public ArkRequest(String model, List<InputItem> input) {
        this.model = model;
        this.input = input;
    }

    public String getModel() {
        return model;
    }

    public List<InputItem> getInput() {
        return input;
    }

    // input 数组里的单条消息
    public static class InputItem {
        private String role;
        private List<Content> content;

        public InputItem(String role, List<Content> content) {
            this.role = role;
            this.content = content;
        }

        public String getRole() {
            return role;
        }

        public List<Content> getContent() {
            return content;
        }
    }
}
