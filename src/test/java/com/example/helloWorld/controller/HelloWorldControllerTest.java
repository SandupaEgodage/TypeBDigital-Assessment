package com.example.helloWorld.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class HelloWorldControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Test
  void validName_alice_returns200WithMessage() throws Exception {
    mockMvc.perform(get("/hello-world").param("name", "alice"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.message").value("Hello Alice"));
  }

  @Test
  void validName_uppercase_returns200WithMessage() throws Exception {
    mockMvc.perform(get("/hello-world").param("name", "Alice"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.message").value("Hello Alice"));
  }

  @Test
  void boundaryValid_mark_returns200() throws Exception {
    mockMvc.perform(get("/hello-world").param("name", "mark"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.message").value("Hello Mark"));
  }

  @Test
  void boundaryInvalid_nina_returns400() throws Exception {
    mockMvc.perform(get("/hello-world").param("name", "nina"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.error").value("Invalid Input"));
  }

  @Test
  void invalidName_nancy_returns400() throws Exception {
    mockMvc.perform(get("/hello-world").param("name", "Nancy"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.error").value("Invalid Input"));
  }

  @Test
  void invalidName_zebra_returns400() throws Exception {
    mockMvc.perform(get("/hello-world").param("name", "zebra"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.error").value("Invalid Input"));
  }

  @Test
  void missingName_returns400() throws Exception {
    mockMvc.perform(get("/hello-world"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.error").value("Invalid Input"));
  }

  @Test
  void nameStartingWithNumber_returns400() throws Exception {
    mockMvc.perform(get("/hello-world").param("name", "1lice"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.error").value("Invalid Input"));
  }

  @Test
  void emptyName_returns400() throws Exception {
    mockMvc.perform(get("/hello-world").param("name", ""))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.error").value("Invalid Input"));
  }
}
