package com.example.pressureulcerapp03.content;

public class TextContent {
    private String text;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final TextContent instance = new TextContent();

        public Builder text(String text) {
            instance.text = text;
            return this;
        }

        public TextContent build() {
            return instance;
        }
    }
}
