package com.gamedomain.backend.progress.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gamedomain.backend.progress.PlayerSaveService;
import com.gamedomain.backend.progress.dto.PlayerSaveDTO;
import com.gamedomain.backend.progress.dto.UpdatePlayerSaveDTO;

import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/players/{playerId}/save")
public class PlayerSaveController {
  private final PlayerSaveService playerSaveService;

  //Constructor injection of PlayerSaveService
  public PlayerSaveController(PlayerSaveService playerSaveService) {
    this.playerSaveService = playerSaveService;
  }

  @GetMapping
  public PlayerSaveDTO getSave(@PathVariable UUID playerId) {
    return PlayerSaveDTO.from(playerSaveService.getPlayerSave(playerId));
  }

  @PutMapping
  public PlayerSaveDTO updatePlayerSave(@PathVariable UUID playerId, @RequestBody UpdatePlayerSaveDTO dto) {
    return PlayerSaveDTO.from(playerSaveService.savePlayer(playerId, dto.saveData()));
  }
  
}
