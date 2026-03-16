package com.example.pressureulcerapp03.model.request;
import java.util.List;
public class Message {
    private List<Content> content;
    private String role;

    public List<Content> getContent() { return content; }
    public void setContent(List<Content> content) { this.content = content; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
