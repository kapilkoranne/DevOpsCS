package org.example.api.mycontroller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.testng.AssertJUnit.fail;

@WebMvcTest(controllers = HealthController.class)
@TestPropertySource(properties = {
        "app.version=1.0.0-test",
        "spring.profiles.active=test"
})
class HealthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getHealth_HappyPath_Returns200AndValidJson() throws Exception {
        mockMvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.version").value("1.0.0-test"))
                .andExpect(jsonPath("$.environment").value("test"));
    }

    @Test
    void getHealth_InvalidMethod_Returns405() throws Exception {
        mockMvc.perform(post("/health"))
                .andExpect(status().isMethodNotAllowed());
    }
}