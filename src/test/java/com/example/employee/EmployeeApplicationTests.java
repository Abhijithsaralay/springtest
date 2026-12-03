package com.example.employee;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@AutoConfigureMockMvc	
class EmployeeApplicationTests {

	

    @Autowired
    private MockMvc mockMvc;

	  @Test
       void testAddEmployee() throws Exception {

        mockMvc.perform(post("/api/add")
                .contentType("text/plain")
                .content("Abhijith"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                    "Employee added successfully: Abhijith"));
    }

    @Test
    void shouldReturnEmployeeList() throws Exception {

        mockMvc.perform(get("/api/employees"))
               .andExpect(status().isOk());
    }
}

}
