package com.gamedomain.backend.progress;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;
import java.util.Map;
import java.time.Instant;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "player_saves")
public class PlayerSave {
  @Id
  @Column(name = "player_id")
  private UUID playerId;

  @JdbcTypeCode(SqlTypes.JSON)
  @Column(name = "save_data")
  private Map<String, Object> saveData;

  @UpdateTimestamp
  @Column(name = "updated_at")
  private Instant updatedAt;

  protected PlayerSave() {}

  public PlayerSave(UUID playerId, Map<String, Object> saveData) {
    this.playerId = playerId;
    this.saveData = saveData;
  }

  public UUID getPlayerId() {
    return playerId;
  }

  public Map<String, Object> getSaveData() {
    return saveData;
  }

  public void setSaveData(Map<String, Object> saveData) {
    this.saveData = saveData;
  }

  public Instant getUpdatedAt() {
    return updatedAt;
  }

}
