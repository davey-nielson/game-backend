package com.gamedomain.backend.player.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.gamedomain.backend.player.PlayerService;
import com.gamedomain.backend.player.dto.CreatePlayerDTO;
import com.gamedomain.backend.player.dto.PlayerDTO;
import com.gamedomain.backend.player.dto.RenamePlayerDTO;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController 
@RequestMapping("/players")
public class PlayerController {

  private final PlayerService playerService;
  public PlayerController(PlayerService playerService) {
    this.playerService = playerService;
  }

  @GetMapping("/{id}")
  public PlayerDTO getPlayer(@PathVariable UUID id) {
    return PlayerDTO.from(playerService.getPlayer(id));
  }

  @PostMapping()
  @ResponseStatus(HttpStatus.CREATED)
  public PlayerDTO createPlayer(@RequestBody CreatePlayerDTO dto) {
    return PlayerDTO.from(playerService.createPlayer(dto.displayName()));
  }
  
  @PatchMapping("/{id}")
  public PlayerDTO renamePlayer(@PathVariable UUID id, @RequestBody RenamePlayerDTO request) {
      return PlayerDTO.from(playerService.renamePlayer(id, request.displayName()));
  }
}
