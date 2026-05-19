# API

## Game Server

### GET /health
Response: OK

### POST /player/state
Request:
```json
{
  "playerId": "player_001",
  "x": 1.0,
  "y": 2.0,
  "z": 3.0
}
```
Response:
```json
{
  "success": true
}
```

### GET /world/state
Response:
```json
{
  "timeOfDay": "morning",
  "weather": "clear",
  "nearbyBlocks": ["GRASS", "DIRT", "STONE"]
}
```

### POST /npc/decision
Request:
```json
{
  "npcId": "npc_001",
  "playerId": "player_001",
  "playerMessage": "Bạn có bán gỗ không?"
}
```
Response:
```json
{
  "npcId": "npc_001",
  "action": "talk",
  "message": "Tôi có vài khúc gỗ. Bạn muốn đổi bằng đá không?",
  "target": "player_001",
  "reason": "Người chơi hỏi giao dịch gỗ"
}
```

## AI Server

### GET /health
Response: OK

### POST /ai/npc/decision
Request:
```json
{
  "npcId": "npc_001",
  "npcName": "Borin",
  "personality": "Thương nhân cẩn thận, thích trao đổi tài nguyên",
  "goal": "Kiếm tài nguyên và giao dịch với người chơi",
  "memory": "Người chơi từng hỏi mua gỗ.",
  "worldState": {
    "timeOfDay": "morning",
    "weather": "clear",
    "nearbyBlocks": ["GRASS", "WOOD", "STONE"],
    "nearbyPlayer": true
  },
  "playerMessage": "Bạn có bán gỗ không?"
}
```
Response:
```json
{
  "npcId": "npc_001",
  "action": "talk",
  "message": "Tôi có gỗ. Nếu bạn có đá, chúng ta có thể trao đổi.",
  "target": "player",
  "reason": "NPC là thương nhân và player hỏi mua gỗ"
}
```
