package com.example.Album;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class AlbumApplicationTests {

    @Autowired
    private MockMvc mvc;

    private void create(String name) throws Exception {
        mvc.perform(post("/api/album").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"" + name + "\",\"description\":\"d\",\"coverPicUrl\":\"c\"}"))
                .andExpect(status().isCreated());
    }

    @Test
    void createReadUpdateDelete() throws Exception {
        create("Trips");
        mvc.perform(get("/api/album/1")).andExpect(status().isOk()).andExpect(jsonPath("$.name").value("Trips"));

        mvc.perform(put("/api/album/1").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"Holidays\"}"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.name").value("Holidays"));

        mvc.perform(delete("/api/album").param("albumId", "1")).andExpect(status().isOk());
        mvc.perform(get("/api/album/1")).andExpect(status().isNotFound());
    }

    @Test
    void idsAreNotReusedAfterADelete() throws Exception {
        create("A");
        create("B");
        mvc.perform(delete("/api/album").param("albumId", "1")).andExpect(status().isOk());
        create("C");
        mvc.perform(get("/api/allAlbums"))
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[1].albumId").value(3));
    }

    @Test
    void rejectsAnAlbumWithoutAName() throws Exception {
        mvc.perform(post("/api/album").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void unknownAlbumsAreNotFound() throws Exception {
        mvc.perform(get("/api/album/99")).andExpect(status().isNotFound());
        mvc.perform(put("/api/album/99").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"x\"}"))
                .andExpect(status().isNotFound());
        mvc.perform(delete("/api/album").param("albumId", "99")).andExpect(status().isNotFound());
    }

    @Test
    void sampleAlbumIsServed() throws Exception {
        mvc.perform(get("/api/album")).andExpect(status().isOk()).andExpect(jsonPath("$.name").value("MyPictures"));
    }
}
