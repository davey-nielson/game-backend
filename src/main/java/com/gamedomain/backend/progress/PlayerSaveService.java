package com.gamedomain.backend.progress;

import java.util.Map;
import java.util.UUID;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

import com.gamedomain.backend.player.PlayerService;

@Service
public class PlayerSaveService {

  private final PlayerSaveRepository playerSaveRepository;
  private final PlayerService playerService;

  public PlayerSaveService(PlayerSaveRepository playerSaveRepository, PlayerService playerService) {
    this.playerSaveRepository = playerSaveRepository;
    this.playerService = playerService;
  }

  public PlayerSave getPlayerSave(UUID playerId) {
    return playerSaveRepository.findById(playerId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Player save not found: " + playerId));
  }

  @Transactional
  public PlayerSave savePlayer(UUID playerId, Map<String, Object> playerSaveData) {

    playerService.getPlayer(playerId);

    Optional<PlayerSave> existingSave = playerSaveRepository.findById(playerId);
    if (existingSave.isPresent()) {
      existingSave.get().setSaveData(playerSaveData);
      return existingSave.get();
    }
    return playerSaveRepository.save(new PlayerSave(playerId, playerSaveData));
  }
}
