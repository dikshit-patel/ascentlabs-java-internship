package in.ascentlabs.campusevent;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

@SpringBootTest
class EventControllerTests {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    void listEventsReturnsSeededEvents() throws Exception {
        mockMvc.perform(get("/api/events"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(2))));
    }

    @Test
    void createAndRegisterLifecycleAndEdgeCases() throws Exception {
        String createBody = """
                {
                  "title": "AI Study Jam",
                  "venue": "Seminar Hall 2",
                  "eventDate": "2026-12-20",
                  "capacity": 1
                }
                """;

        MvcResult createResult = mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("AI Study Jam"))
                .andExpect(jsonPath("$.capacity").value(1))
                .andExpect(jsonPath("$.availableSeats").value(1))
                .andReturn();

        String responseJson = createResult.getResponse().getContentAsString();
        String idValue = responseJson.replaceAll(".*\"id\":(\\d+).*", "$1");

        String registerOne = """
                {
                  "studentName": "Dikshit Patel",
                  "studentEmail": "dikshit@college.edu"
                }
                """;

        mockMvc.perform(post("/api/events/" + idValue + "/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerOne))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.registeredCount").value(1))
                .andExpect(jsonPath("$.availableSeats").value(0));

        mockMvc.perform(post("/api/events/" + idValue + "/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerOne))
                .andExpect(status().isConflict());

        String registerTwo = """
                {
                  "studentName": "Aarav Sharma",
                  "studentEmail": "aarav@college.edu"
                }
                """;

        mockMvc.perform(post("/api/events/" + idValue + "/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerTwo))
                .andExpect(status().isConflict());

        mockMvc.perform(post("/api/events/99999/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerTwo))
                .andExpect(status().isNotFound());
    }

    @Test
    void createEventRejectsInvalidPayload() throws Exception {
        String invalidBody = """
                {
                  "title": "",
                  "venue": "Hall 1",
                  "eventDate": "2026-12-20",
                  "capacity": 0
                }
                """;

        mockMvc.perform(post("/api/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidBody))
                .andExpect(status().isBadRequest());
    }
}
