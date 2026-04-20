package com.app.playerservicejava.test;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.app.playerservicejava.controller.PlayerController;
import com.app.playerservicejava.model.Player;
import com.app.playerservicejava.model.Players;
import com.app.playerservicejava.service.PlayerService;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(PlayerController.class)
class PlayerControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @MockBean
  private PlayerService playerService;

  private Player testPlayer;

  @BeforeEach
  void setUp() {
    testPlayer = new Player();
    testPlayer.setPlayerId("smithjo01");
    testPlayer.setFirstName("John");
    testPlayer.setLastName("Smith");
    testPlayer.setThrowStats("R");
    testPlayer.setBats("R");
  }

  // ─── GET /v1/players ────────────────────────────────────────────

  @Test
  void getAllPlayers_returnsListAndStatus200() throws Exception {
    Players players = new Players();
    players.setPlayers(List.of(testPlayer));
    when(playerService.getPlayers())
        .thenReturn(players);

    mockMvc.perform(get("/v1/players")
            .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.players").isArray())
        .andExpect(jsonPath("$.players.length()").value(1))
        .andExpect(jsonPath("$.players[0].playerId").value("smithjo01"))
        .andExpect(jsonPath("$.players[0].firstName").value("smithjo01"))
        .andExpect(jsonPath("$.players[0].lastName").value("Smith"));


    verify(playerService, times(1)).getPlayers();
  }

  @Test
  void getAllPlayers_emptyList_returnsEmptyArrayAndStatus200() throws Exception {
    Players players = new Players();
    players.setPlayers(List.of());
    when(playerService.getPlayers()).thenReturn(players);

    mockMvc.perform(get("/v1/players"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.players").isArray())
        .andExpect(jsonPath("$.players.length()").value(0));
  }



}