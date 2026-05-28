package com.webapi.restapi.controller.v1;

import com.webapi.restapi.controler.v1.UserController;
import com.webapi.restapi.dto.UserDTO;
import com.webapi.restapi.entity.User;
import com.webapi.restapi.service.UserService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private  MockMvc mockMvc;

    @MockBean
    private UserService userService;


    @Test
    void testRegisterUser_Success() throws Exception {
        UserDTO userDto = new UserDTO();
        userDto.username = "testuser";
        userDto.email = "test@example.com";
        userDto.password = "pass123";
        userDto.role = "ROLE_USER";

        User savedUser = new User();
        savedUser.setUserId(1L);
        savedUser.setUsername("testuser");

        Mockito.when(userService.createUser(Mockito.any())).thenReturn(savedUser);

        mockMvc.perform(post("/v1/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"testuser\", \"email\":\"test@example.com\", \"password\":\"pass123\", \"role\":\"ROLE_USER\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.userId").value(1L))
                .andExpect(jsonPath("$.username").value("testuser"));
    }
}
