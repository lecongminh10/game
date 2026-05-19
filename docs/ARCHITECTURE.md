# Architecture

## Overview
The system is split into three Java modules and a Docker stack:
- game-client: jMonkeyEngine 3D client.
- game-server: Spring Boot REST API for players, world, and NPC decisions.
- ai-server: Spring Boot REST API that talks to Ollama for NPC decisions.
- postgres and ollama: infrastructure services managed by Docker Compose.

## Data Flow
1. game-client sends POST /npc/decision to game-server.
2. game-server calls ai-server POST /ai/npc/decision.
3. ai-server builds a prompt and calls Ollama /api/generate.
4. ai-server parses JSON, or uses fallback on error.
5. game-server returns the final NPC action to the client.

## Failure Handling
- ai-server uses a fallback decision when Ollama is unavailable.
- game-server returns a fallback action if ai-server fails.

## MVP Scope
- REST API only.
- In-memory services, no DB wiring.
- Simple voxel render without mesh optimization.
