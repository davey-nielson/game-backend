package com.gamedomain.backend.player;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


import java.util.UUID;
@Service 
public class PlayerService {

    final private PlayerRepository playerRepository;

    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    public Player createPlayer(String displayName) {
      Player newPlayer = new Player(displayName);
      return playerRepository.save(newPlayer);
    }

    public Player getPlayer(UUID id) {
        return playerRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Player not found: " + id));
    }

    @Transactional 
    public Player renamePlayer(UUID id, String newName) {
      Player player = getPlayer(id);
      player.setDisplayName(newName);
      return player;
    }
}
