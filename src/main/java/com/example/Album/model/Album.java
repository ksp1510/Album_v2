package com.example.Album.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Album {

    private int albumId;
    @NotBlank
    @Size(max = 60)
    private String name;
    @Size(max = 500)
    private String description;
    private String coverPicUrl;

    public Album() {
    }

    public Album(String name, String description, String coverPicUrl) {
        this.name = name;
        this.description = description;
        this.coverPicUrl = coverPicUrl;
    }

    public int getAlbumId() {
        return albumId;
    }

    public void setAlbumId(int albumId) {
        this.albumId = albumId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCoverPicUrl() {
        return coverPicUrl;
    }

    public void setCoverPicUrl(String coverPicUrl) {
        this.coverPicUrl = coverPicUrl;
    }
}
