#!/bin/bash

# --- Configuration ---
BASE_URL="http://localhost:8080/v1"
ITEM_ID=1
AUCTION_ID=1
USER_ID=3
BID_AMOUNT=1500.00

# Colors for output
GREEN='\033[0;32m'
RED='\033[0;31m'
CYAN='\033[0;36m'
NC='\033[0m' # No Color

echo -e "${CYAN}🚀 Starting Auction App Test Suite...${NC}\n"

# 1. Check if Server is Alive
echo -e "Checking connectivity..."
STATUS=$(curl -s -o /dev/null -w "%{http_code}" $BASE_URL/items)
if [ $STATUS -eq 200 ]; then
    echo -e "${GREEN}✅ Server is UP and running.${NC}\n"
else
    echo -e "${RED}❌ Server is DOWN (Status: $STATUS). Please start Spring Boot.${NC}"
    exit 1
fi

# 2. Test Burst Load (To trigger Rate Limiter)
echo -e "${CYAN}🧪 Test 1: Burst Load (Sending 70 rapid requests)${NC}"
echo "Expected: first 60 OK, last 10 should be 429"
COUNT_200=0
COUNT_429=0

for i in {1..70}
do
    CODE=$(curl -s -o /dev/null -w "%{http_code}" $BASE_URL/items)
    if [ $CODE -eq 200 ]; then ((COUNT_200++)); fi
    if [ $CODE -eq 429 ]; then ((COUNT_429++)); fi
done

echo -e "Results: ${GREEN}$COUNT_200 Successes${NC}, ${RED}$COUNT_429 Rate Limited (429)${NC}"
if [ $COUNT_429 -gt 0 ]; then
    echo -e "✅ Rate Limiter is WORKING.\n"
else
    echo -e "❌ Rate Limiter NOT triggering.\n"
fi

# 3. Test Sustained Load (Within Limit)
echo -e "${CYAN}🧪 Test 2: Sustained Load (1 req/sec for 5 seconds)${NC}"
echo "This should stay within the rate limit."
for i in {1..5}
do
    CODE=$(curl -s -o /dev/null -w "%{http_code}" $BASE_URL/items)
    echo -e "Request $i: Status $CODE"
    sleep 1
done
echo -e "✅ Sustained load test complete.\n"

# 4. Test Functional Bidding
echo -e "${CYAN}🧪 Test 3: Functional Bidding Test${NC}"
echo "Placing a bid of \$$BID_AMOUNT..."
RESPONSE=$(curl -s -X POST $BASE_URL/bids/place \
    -H "Content-Type: application/json" \
    -d "{\"auctionId\": $AUCTION_ID, \"userId\": $USER_ID, \"amount\": $BID_AMOUNT}")

if [[ $RESPONSE == *"bidId"* ]]; then
    echo -e "${GREEN}✅ Bid placed successfully!${NC}"
else
    echo -e "${RED}❌ Bid failed. Response: $RESPONSE${NC}"
fi

echo -e "\n${CYAN}✨ All tests completed!${NC}"
