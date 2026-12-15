package com.example.Album.service;

import com.example.Album.model.Album;
import com.example.Album.repository.AlbumRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class AlbumService {

    private final AlbumRepository albums;

    public AlbumService(AlbumRepository albums) {
        this.albums = albums;
    }

    public Album getSampleAlbum() {
        return albums.sampleAlbum();
    }

    public Album createAlbum(Album album) {
        return albums.create(album);
    }

    public List<Album> getAllAlbums() {
        return albums.findAll();
    }

    public Album getAlbumById(int albumId) {
        return albums.findById(albumId).orElseThrow(() -> notFound(albumId));
    }

    public Album updateAlbumById(int albumId, Album album) {
        return albums.update(albumId, album).orElseThrow(() -> notFound(albumId));
    }

    public Album deleteAlbum(int albumId) {
        return albums.delete(albumId).orElseThrow(() -> notFound(albumId));
    }

    private static NoSuchElementException notFound(int albumId) {
        return new NoSuchElementException("Album " + albumId + " not found");
    }
}
