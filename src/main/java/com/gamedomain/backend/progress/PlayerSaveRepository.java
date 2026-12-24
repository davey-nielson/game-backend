package com.gamedomain.backend.progress;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

interface PlayerSaveRepository extends JpaRepository<PlayerSave, UUID> {}
