#!/bin/bash

API_URL="http://localhost:8080/api"
TOKEN=""

echo "🧪 PDP Coding League API Testing Script"
echo "======================================="

# 1. Register a user
echo ""
echo "1️⃣ Registering a new user..."
REGISTER_RESPONSE=$(curl -s -X POST "$API_URL/auth/register" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@pdp.uz",
    "fullName": "Test User",
    "password": "password123"
  }')

TOKEN=$(echo $REGISTER_RESPONSE | jq -r '.token')
echo "✅ User registered successfully"
echo "Token: ${TOKEN:0:50}..."

# 2. Login
echo ""
echo "2️⃣ Logging in..."
LOGIN_RESPONSE=$(curl -s -X POST "$API_URL/auth/login" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "password123"
  }')

TOKEN=$(echo $LOGIN_RESPONSE | jq -r '.token')
echo "✅ Login successful"

# 3. Create a team
echo ""
echo "3️⃣ Creating a team..."
curl -s -X POST "$API_URL/teams" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "name": "Team Alpha",
    "points": 100,
    "wins": 5,
    "competitions": 10,
    "rankChange": 2,
    "description": "The best coding team",
    "members": ["John Doe", "Jane Smith", "Bob Johnson"]
  }' | jq

echo "✅ Team created successfully"

# 4. Get all teams
echo ""
echo "4️⃣ Getting all teams..."
curl -s -X GET "$API_URL/teams" \
  -H "Authorization: Bearer $TOKEN" | jq

# 5. Create a competition
echo ""
echo "5️⃣ Creating a competition..."
curl -s -X POST "$API_URL/competitions" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "name": "Spring Coding Challenge 2024",
    "location": "Tashkent, Uzbekistan",
    "date": "2024-12-15T10:00:00",
    "points": 50,
    "status": "UPCOMING",
    "description": "Annual spring coding competition",
    "teams": ["Team Alpha", "Team Beta"]
  }' | jq

echo "✅ Competition created successfully"

# 6. Get all competitions
echo ""
echo "6️⃣ Getting all competitions..."
curl -s -X GET "$API_URL/competitions" \
  -H "Authorization: Bearer $TOKEN" | jq

# 7. Create a schedule
echo ""
echo "7️⃣ Creating a schedule..."
curl -s -X POST "$API_URL/schedule" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "name": "Weekly Coding Session",
    "date": "2024-12-20T14:00:00",
    "location": "Online",
    "status": "UPCOMING",
    "description": "Regular weekly practice session",
    "participants": ["Team Alpha", "Team Beta", "Team Gamma"]
  }' | jq

echo "✅ Schedule created successfully"

# 8. Get all schedules
echo ""
echo "8️⃣ Getting all schedules..."
curl -s -X GET "$API_URL/schedule" \
  -H "Authorization: Bearer $TOKEN" | jq

# 9. Create a competition result
echo ""
echo "9️⃣ Creating a competition result..."
curl -s -X POST "$API_URL/results" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "competitionId": 1,
    "teamId": 1,
    "rank": 1,
    "pointsEarned": 50,
    "notes": "Winner of Spring Coding Challenge 2024"
  }' | jq

echo "✅ Competition result created successfully"

# 10. Get all competition results
echo ""
echo "🔟 Getting all competition results..."
curl -s -X GET "$API_URL/results" \
  -H "Authorization: Bearer $TOKEN" | jq

echo ""
echo "🎉 API testing completed!"
echo ""
echo "Note: You need to manually set the user role to ADMIN in the database"
echo "to test admin-only endpoints (POST, PUT, DELETE)."