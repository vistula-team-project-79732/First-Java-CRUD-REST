package pl.vistula.crud;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class CustomerApiTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void returnsAllCustomers() throws Exception {
        mvc.perform(get("/api/customers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)));
    }

    @Test
    void returnsCustomerById() throws Exception {
        mvc.perform(get("/api/customers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("John"));
    }

    @Test
    void returns404ForMissingCustomer() throws Exception {
        mvc.perform(get("/api/customers/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void createsCustomer() throws Exception {
        mvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"email\":\"jane.doe@example.com\"}"))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/customers/4"))
                .andExpect(jsonPath("$.id").value(4));
    }

    @Test
    void rejectsInvalidCustomer() throws Exception {
        mvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"\",\"lastName\":\"Doe\",\"email\":\"not-an-email\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.details", hasSize(2)));
    }

    @Test
    void updatesCustomer() throws Exception {
        mvc.perform(put("/api/customers/2").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"Anna\",\"lastName\":\"Nowak\",\"email\":\"anna.nowak@example.com\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lastName").value("Nowak"));
    }

    @Test
    void updateOfMissingCustomerReturns404() throws Exception {
        mvc.perform(put("/api/customers/999").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"firstName\":\"A\",\"lastName\":\"B\",\"email\":\"a@b.com\"}"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deletesCustomer() throws Exception {
        mvc.perform(delete("/api/customers/3")).andExpect(status().isNoContent());
        mvc.perform(get("/api/customers/3")).andExpect(status().isNotFound());
    }

    @Test
    void filtersCustomersByName() throws Exception {
        mvc.perform(get("/api/customers").param("name", "john"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void returnsApplicationInfo() throws Exception {
        mvc.perform(get("/api/info"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentId").value("79732"))
                .andExpect(jsonPath("$.applicationName").value("First-Java-CRUD-REST"))
                .andExpect(jsonPath("$.version").value("1.0.0"));
    }
}
