package com.example.pressureulcerapp03.content;

public class ImageContent {
    private String imageUrl;

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final ImageContent instance = new ImageContent();

        public Builder imageUrl(String imageUrl) {
            instance.imageUrl = imageUrl;
            return this;
        }

        public ImageContent build() {
            return instance;
        }
    }
}
