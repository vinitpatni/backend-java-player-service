package com.app.playerservicejava.service;

import com.app.playerservicejava.model.Player;
import com.app.playerservicejava.model.Players;
import com.app.playerservicejava.repository.MyPlayerRepository;
import com.app.playerservicejava.repository.PlayerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PlayerService {
    private static final Logger LOGGER = LoggerFactory.getLogger(PlayerService.class);

    @Autowired
    private PlayerRepository playerRepository;

    public Players getPlayers() {
        Players players = new Players();
        playerRepository.findAll()
                .forEach(players.getPlayers()::add);
        return players;
    }

    public Players getPlayers(int pageNo, int pageSize) {
        Players players = new Players();
        PageRequest pagerequest = PageRequest.of(pageNo, pageSize);
        Pageable page = null;
        playerRepository.findAll(pagerequest)
            .forEach(players.getPlayers()::add);
        return players;
    }

    public Players getPlayersByBirthYear(String birthYear) {
        Players players = new Players();

        playerRepository.findAllByBirthYear(birthYear)
            .forEach(players.getPlayers()::add);
        return players;
    }


    public Optional<Player> getPlayerById(String playerId) {
        Optional<Player> player = null;

        /* simulated network delay */
        try {
            player = playerRepository.findById(playerId);
            Thread.sleep((long)(Math.random() * 2000));
        } catch (Exception e) {
            LOGGER.error("message=Exception in getPlayerById; exception={}", e.toString());
            return Optional.empty();
        }
        return player;
    }

    public boolean isPlayerExists(String playerId) {
        boolean exists = false;
        try {
            exists = playerRepository.existsById(playerId);
        } catch (Exception e) {
            LOGGER.error("message=Exception in isPlayerExists; exception={}", e.toString());
            return false;
        }
        return exists;
    }
    public Player savePlayer(Player player) {
        return playerRepository.save(player);
    }

}
