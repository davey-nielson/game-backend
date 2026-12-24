package com.gamedomain.backend.progress.dto;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

import com.gamedomain.backend.progress.PlayerSave;

public record PlayerSaveDTO(UUID playerId, Map<String, Object> saveData, Instant updatedAt) {
  public static PlayerSaveDTO from(PlayerSave playerSave) {
    return new PlayerSaveDTO(playerSave.getPlayerId(), playerSave.getSaveData(), playerSave.getUpdatedAt());
  }
}
