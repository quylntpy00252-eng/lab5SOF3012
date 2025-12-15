package com.poly.entity;


import java.util.Date;

public class Log {
    private Long id;
    private String url;
    private Date time;
    private String username;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    public Date getTime() { return time; }
    public void setTime(Date time) { this.time = time; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}