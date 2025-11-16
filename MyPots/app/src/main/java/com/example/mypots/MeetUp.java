package com.example.mypots;

import java.util.List;
import java.util.Map;

public class Meetup {
    private String title;
    private String description;
    private String hostId;
    private String startAt;
    private String endAt;
    private String createdAt;
    private String status;
    private int minSize;
    private int maxSize;
    private int currentSize;
    private List<String> tags;
    private Map<String, Double> location; // _lat, _long
    private String addressText;
    private String geohash;
    private List<String> images;

    // ✅ Firestore 변환용 기본 생성자
    public Meetup() {}

    // ✅ 내가 직접 만들 때 쓸 생성자
    public Meetup(String title, String description, String hostId,
                  String startAt, String endAt, String createdAt,
                  String status, int minSize, int maxSize, int currentSize,
                  List<String> tags, Map<String, Double> location,
                  String addressText, String geohash, List<String> images) {
        this.title = title;
        this.description = description;
        this.hostId = hostId;
        this.startAt = startAt;
        this.endAt = endAt;
        this.createdAt = createdAt;
        this.status = status;
        this.minSize = minSize;
        this.maxSize = maxSize;
        this.currentSize = currentSize;
        this.tags = tags;
        this.location = location;
        this.addressText = addressText;
        this.geohash = geohash;
        this.images = images;
    }

    // ✅ Getter & Setter
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getHostId() { return hostId; }
    public void setHostId(String hostId) { this.hostId = hostId; }

    public String getStartAt() { return startAt; }
    public void setStartAt(String startAt) { this.startAt = startAt; }

    public String getEndAt() { return endAt; }
    public void setEndAt(String endAt) { this.endAt = endAt; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getMinSize() { return minSize; }
    public void setMinSize(int minSize) { this.minSize = minSize; }

    public int getMaxSize() { return maxSize; }
    public void setMaxSize(int maxSize) { this.maxSize = maxSize; }

    public int getCurrentSize() { return currentSize; }
    public void setCurrentSize(int currentSize) { this.currentSize = currentSize; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }

    public Map<String, Double> getLocation() { return location; }
    public void setLocation(Map<String, Double> location) { this.location = location; }

    public String getAddressText() { return addressText; }
    public void setAddressText(String addressText) { this.addressText = addressText; }

    public String getGeohash() { return geohash; }
    public void setGeohash(String geohash) { this.geohash = geohash; }

    public List<String> getImages() { return images; }
    public void setImages(List<String> images) { this.images = images; }
}
