package com.example.Album.repository;

import com.example.Album.model.Album;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicInteger;

/** In-memory, thread-safe album store. Ids are never reused, even after a delete. */
@Repository
public class AlbumRepository {

    private final Map<Integer, Album> albums = new ConcurrentSkipListMap<>();
    private final AtomicInteger nextId = new AtomicInteger(1);

    public Album sampleAlbum() {
        return new Album("MyPictures", "My Personal Images", "myPic.com");
    }

    public Album create(Album album) {
        album.setAlbumId(nextId.getAndIncrement());
        albums.put(album.getAlbumId(), album);
        return album;
    }

    public List<Album> findAll() {
        return new ArrayList<>(albums.values());
    }

    public Optional<Album> findById(int albumId) {
        return Optional.ofNullable(albums.get(albumId));
    }

    public Optional<Album> update(int albumId, Album changes) {
        return Optional.ofNullable(albums.computeIfPresent(albumId, (id, existing) -> {
            existing.setName(changes.getName());
            existing.setDescription(changes.getDescription());
            existing.setCoverPicUrl(changes.getCoverPicUrl());
            return existing;
        }));
    }

    public Optional<Album> delete(int albumId) {
        return Optional.ofNullable(albums.remove(albumId));
    }
}
