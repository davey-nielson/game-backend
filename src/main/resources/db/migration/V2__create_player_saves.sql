CREATE TABLE player_saves (
    player_id UUID PRIMARY KEY REFERENCES players(id) ON DELETE CASCADE,
    save_data JSONB NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
);