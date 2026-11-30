package com.gamedomain.backend.player;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

interface PlayerRepository extends JpaRepository<Player, UUID> {
}
