package com.gamedomain.backend.player.dto;
import java.time.Instant;
import java.util.UUID;

import com.gamedomain.backend.player.Player;

public record PlayerDTO(UUID id, String displayName, Instant createdAt) {
  public static PlayerDTO from(Player player) {
    return new PlayerDTO(player.getId(), player.getDisplayName(), player.getCreatedAt());
  }
}
