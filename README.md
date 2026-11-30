# Game Backend

A Java backend for an iOS game. Right now it can create players, look them up,
and rename them. Player data is stored in a PostgreSQL database.

This is also a practice project for setting up a clean backend architecture.

## How it works

A request travels through three layers:

```
iOS app  ->  Controller  ->  Service  ->  Repository  ->  Database
```

- **Controller**: receives the HTTP request and sends back JSON.
- **Service**: holds the rules, like "a missing player is a 404".
- **Repository**: reads and writes the database.

The JSON going in and out uses small **DTO** classes, so the API doesn't
expose the database table directly.

The database tables are created by **Flyway** from the SQL files in
`src/main/resources/db/migration`.

## Tech

- Java 27, Spring Boot 4, Maven
- PostgreSQL 18, running in Docker
- Flyway for database migrations

## Running it

You need Java 27 and Docker installed.

**1. Create a `.env` file** in the project root:

```
DB_PASSWORD=choose-a-password
```

This file is git-ignored, so your password stays on your machine.

**2. Start the database:**

```
docker compose up -d
```

**3. Start the app:**

```
./mvnw spring-boot:run
```

The app runs at `http://localhost:8080`. Check it's up with:

```
curl localhost:8080/actuator/health
```

## Endpoints

**Create a player**

```
curl -X POST localhost:8080/players \
  -H "Content-Type: application/json" \
  -d '{"displayName":"Bob"}'
```

This returns the new player, including its `id`.

**Get a player**

```
curl localhost:8080/players/{id}
```

**Rename a player**

```
curl -X PATCH localhost:8080/players/{id} \
  -H "Content-Type: application/json" \
  -d '{"displayName":"Alice"}'
```

Replace `{id}` with a real player id. An unknown id returns `404`.

Example response:

```json
{
  "id": "3f2a9c1e-8b7d-4e2a-9f1c-1a2b3c4d5e6f",
  "displayName": "Bob",
  "createdAt": "2026-11-25T18:30:00Z"
}
```

## Project layout

```
src/main/java/com/gamedomain/backend/
└── player/
    ├── Player.java             database entity
    ├── PlayerRepository.java   database access
    ├── PlayerService.java      business rules
    ├── controllers/            HTTP endpoints
    └── dto/                    request and response shapes
```

## Coming next

- Guest login with tokens, so players can only see their own data
- Game save data
- Leaderboards
- Tests and API docs for generating a Swift client
