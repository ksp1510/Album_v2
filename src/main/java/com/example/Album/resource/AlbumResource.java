package com.example.Album.resource;

import com.example.Album.model.Album;
import com.example.Album.service.AlbumService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api")
public class AlbumResource {

    private final AlbumService albums;

    public AlbumResource(AlbumService albums) {
        this.albums = albums;
    }

    /** A fixed example album, handy for checking the service is up. */
    @GetMapping("/album")
    public Album getSampleAlbum() {
        return albums.getSampleAlbum();
    }

    @GetMapping("/allAlbums")
    public List<Album> getAllAlbums() {
        return albums.getAllAlbums();
    }

    @PostMapping("/album")
    @ResponseStatus(HttpStatus.CREATED)
    public Album createAlbum(@Valid @RequestBody Album album) {
        return albums.createAlbum(album);
    }

    @GetMapping("/album/{albumId}")
    public Album getAlbumById(@PathVariable int albumId) {
        return albums.getAlbumById(albumId);
    }

    @PutMapping("/album/{albumId}")
    public Album updateAlbumById(@PathVariable int albumId, @Valid @RequestBody Album album) {
        return albums.updateAlbumById(albumId, album);
    }

    @DeleteMapping("/album")
    public Album deleteAlbum(@RequestParam int albumId) {
        return albums.deleteAlbum(albumId);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ProblemDetail notFound(NoSuchElementException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }
}
