package com.app.playerservicejava.controller;

import static org.springframework.http.ResponseEntity.ok;

import com.app.playerservicejava.model.Player;
import com.app.playerservicejava.model.Players;
import com.app.playerservicejava.service.PlayerService;
import com.app.playerservicejava.service.chat.ChatClientService;
import jakarta.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "v1/players", produces = { MediaType.APPLICATION_JSON_VALUE })
public class PlayerController {
    @Resource
    private PlayerService playerService;

    @Resource
    private ChatClientService chatClientService;

    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<Players> getPlayers(@RequestParam(name="page", defaultValue="0") int pageNo,@RequestParam(name="size", defaultValue="10") int size) {
        //size=10
        //pageNo = 5
        Players players = playerService.getPlayers(pageNo, size);
        return ok(players);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Player> getPlayerById(@PathVariable("id") String id) {
        Optional<Player> player = playerService.getPlayerById(id);

        if (player.isPresent()) {
            return new ResponseEntity<>(player.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/{id}/nickname")
    public ResponseEntity<String> generatePlayerNickName(@PathVariable("id") String id) {
        Optional<Player> player = playerService.getPlayerById(id);

        if (player.isPresent()) {
          try {
            String nickname = chatClientService.nickname(player.get());
            return new ResponseEntity<>(nickname, HttpStatus.OK);
          } catch (Exception e) {
              return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
          }

        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<Players> getPlayerByBirthYear(@RequestParam(name="year", defaultValue="0") String year) {
        Players players = playerService.getPlayersByBirthYear(year);
        return ok(players);
    }


    @GetMapping("/{id}/exists")
    public ResponseEntity<Map<String, Object>> isPlayerExists(@PathVariable("id") String id) {
        boolean isPlayerExists = playerService.isPlayerExists(id);
        Map<String, Object> result = new HashMap<>();
        result.put("playerId", id);
        result.put("playerId", isPlayerExists);
        if (isPlayerExists) {
            return new ResponseEntity<>(result, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(result, HttpStatus.OK);
        }
    }

    @PostMapping("/{id}")
    public ResponseEntity<Player> savePlayer(Player player) {
         Player createdPlayer = playerService.savePlayer(player);
        return new ResponseEntity<>(createdPlayer, HttpStatus.OK);
    }
}
