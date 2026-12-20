package de.anna.core.dialog;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class DialogControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void answersWithFakeAdapters() throws Exception {
        mvc.perform(post("/api/v1/dialog/turns")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"deviceId":"dev-1","text":"Hallo Anna, was steht heute an?"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.conversationId").isNotEmpty())
                .andExpect(jsonPath("$.replyText").value(org.hamcrest.Matchers.containsString("was steht heute an")))
                .andExpect(jsonPath("$.audioUrl").doesNotExist());
    }

    @Test
    void rejectsBlankText() throws Exception {
        mvc.perform(post("/api/v1/dialog/turns")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"deviceId":"dev-1","text":"  "}
                                """))
                .andExpect(status().isBadRequest());
    }
}
