ADMIN_TOKEN=$(curl -s -X POST "http://localhost:8080/realms/master/protocol/openid-connect/token" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "client_id=admin-cli" \
  -d "grant_type=password" \
  -d "username=admin" \
  -d "password=admin" | jq -r '.access_token')

for (( i=0; i<1000; i++ ))
do
  RAND="$RANDOM$RANDOM"
  USERNAME="loadtest_$RAND"

  curl -X POST "http://localhost:8080/admin/realms/lab4/users" \
    -H "Authorization: Bearer $ADMIN_TOKEN" \
    -H "Content-Type: application/json" \
    -d "{
      \"username\": \"$USERNAME\",
      \"enabled\": true,
      \"emailVerified\": true,
      \"credentials\": [
        {
          \"type\": \"password\",
          \"value\": \"pass\",
          \"temporary\": false
        }
      ]
    }"

  echo "$USERNAME,pass" >> users.csv
done
