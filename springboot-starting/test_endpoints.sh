#!/bin/bash

# Base URL for the API
BASE_URL="http://localhost:8080/api"

echo "Starting Hotel Management System API Tests..."

# Initialize variables
HOTEL_ID=""
ROOM_ID=""

echo ""
echo "=== Hotel Management Tests ==="

# 1. Create a new hotel
echo "1. Creating a new hotel..."
HOTEL_RESPONSE=$(curl -s -X POST -H "Content-Type: application/json" -d '{
    "name": "Grand Plaza Hotel",
    "address": "123 Main Street",
    "state": "NY",
    "city": "New York"
}' "$BASE_URL/hotels")

echo "$HOTEL_RESPONSE"
HOTEL_ID=$(echo "$HOTEL_RESPONSE" | grep -o '"id":[0-9]*' | cut -d':' -f2)
echo "Created Hotel ID: $HOTEL_ID"

# 2. Get all hotels
echo ""
echo "2. Getting all hotels..."
curl -s "$BASE_URL/hotels"

# 3. Get hotel by ID
echo ""
echo "3. Getting hotel by ID..."
curl -s "$BASE_URL/hotels/$HOTEL_ID"

# 4. Update a hotel
echo ""
echo "4. Updating a hotel..."
curl -s -X PUT -H "Content-Type: application/json" -d '{
    "name": "Grand Plaza Hotel Updated",
    "address": "123 Main Street",
    "state": "NY",
    "city": "New York"
}' "$BASE_URL/hotels/$HOTEL_ID"

# 5. Get hotels by city
echo ""
echo "6. Getting hotels by city..."
curl -s "$BASE_URL/hotels/city/New York"

echo ""
echo "=== Room Management Tests ==="

# 6. Create a new room
echo "7. Creating a new room..."
ROOM_RESPONSE=$(curl -s -X POST -H "Content-Type: application/json" -d '{
    "hotelId": '"$HOTEL_ID"',
    "roomnumber": "101",
    "price": 150.00,
    "pricepernight": "150.00",
    "available": true,
    "roomtype": "Deluxe"
}' "$BASE_URL/rooms")

echo "$ROOM_RESPONSE"
ROOM_ID=$(echo "$ROOM_RESPONSE" | grep -o '"id":[0-9]*' | cut -d':' -f2)
echo "Created Room ID: $ROOM_ID"

# 7. Get all rooms
echo ""
echo "8. Getting all rooms..."
curl -s "$BASE_URL/rooms"

# 8. Get room by ID
echo ""
echo "9. Getting room by ID..."
if [ -n "$ROOM_ID" ]; then
    curl -s "$BASE_URL/rooms/$ROOM_ID"
else
    echo "Room ID is null, skipping..."
fi

# 9. Update a room
echo ""
echo "10. Updating a room..."
if [ -n "$ROOM_ID" ]; then
    curl -s -X PUT -H "Content-Type: application/json" -d '{
        "hotelId": '"$HOTEL_ID"',
        "roomnumber": "101",
        "price": 180.00,
        "pricepernight": "180.00",
        "available": true,
        "roomtype": "Deluxe Suite"
    }' "$BASE_URL/rooms/$ROOM_ID"
else
    echo "Room ID is null, skipping..."
fi

# 10. Get available rooms in a city
echo ""
echo "12. Getting available rooms in a city..."
curl -s "$BASE_URL/rooms/available/New York"

# 11. Get rooms by hotel ID
echo ""
echo "13. Getting rooms by hotel ID..."
curl -s "$BASE_URL/rooms/hotel/$HOTEL_ID"

# Cleanup
echo ""
echo "Cleanup: Deleting room and hotel..."
if [ -n "$ROOM_ID" ]; then
    curl -s -X DELETE "$BASE_URL/rooms/$ROOM_ID"
    echo "Room deleted"
else
    echo "Room ID is null, skipping room deletion..."
fi

if [ -n "$HOTEL_ID" ]; then
    curl -s -X DELETE "$BASE_URL/hotels/$HOTEL_ID"
    echo "Hotel deleted"
else
    echo "Hotel ID is null, skipping hotel deletion..."
fi

echo ""
echo "All tests completed!"