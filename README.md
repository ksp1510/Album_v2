# Album API

A small Spring Boot REST API for photo albums: create, list, read, update and delete albums. Data is kept in memory (thread-safe; ids are never reused), so it resets when the app restarts.

## Stack

Java 21 · Spring Boot 4 (Web MVC, Validation) · JUnit 5 + MockMvc

## Endpoints

| Method | Path | Result |
| --- | --- | --- |
| `GET` | `/api/album` | A fixed sample album |
| `GET` | `/api/allAlbums` | All albums |
| `POST` | `/api/album` | Create (`201`); `name` is required, ≤ 60 characters |
| `GET` | `/api/album/{albumId}` | One album, or `404` |
| `PUT` | `/api/album/{albumId}` | Update, or `404` |
| `DELETE` | `/api/album?albumId=` | Delete and return the album, or `404` |

```bash
curl -X POST localhost:8080/api/album -H 'Content-Type: application/json' \
  -d '{"name":"Trips","description":"2022 road trips","coverPicUrl":"https://example.com/cover.jpg"}'
```

## Run and test

```bash
./mvnw spring-boot:run   # http://localhost:8080
./mvnw test
```
