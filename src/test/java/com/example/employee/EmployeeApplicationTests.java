package com.example.employee;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@AutoConfigureMockMvc	
class EmployeeApplicationTests {

	

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnEmployeeList() throws Exception {

        mockMvc.perform(get("/api/employees"))
               .andExpect(status().isOk());
    }
}

}
