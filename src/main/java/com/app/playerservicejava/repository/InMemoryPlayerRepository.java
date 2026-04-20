package com.app.playerservicejava.repository;

import com.app.playerservicejava.model.Player;
import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Resource
public class InMemoryPlayerRepository implements MyPlayerRepository{

  private Map<String, Player> playerMap = new HashMap<>();


  @Override
  public Player save(Player player) {
    return playerMap.put(player.getPlayerId(), player);
  }

  @Override
  public List<Player> findAll() {
    Collection<Player> playerCollectoin = playerMap.values();
    return new ArrayList<>(playerCollectoin);
  }

  @Override
  public Optional<Player> findById(String playerId) {
    return Optional.ofNullable(playerMap.get(playerId));
  }

  @Override
  public void update(Player player) {
    playerMap.put(player.getPlayerId(), player);
  }

  @Override
  public void delete(Player player) {
    playerMap.remove(player.getPlayerId(), player);
  }

  @Override
  public boolean existsById(String playerId) {
    return playerMap.containsKey(playerId);
  }
}
