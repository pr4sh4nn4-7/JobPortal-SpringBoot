#!/usr/bin/env bash
BASE="${BASE:-http://localhost:8081/api/v1/auth}"
EMAIL="test1234567@gmail.com"
PASSWORD="Passw0rd@12345"

JAR=$(mktemp)
BODY=$(mktemp)
trap 'rm -f "$JAR" "$BODY"' EXIT
FAILED=0

check() { # name expected actual
  if [ "$2" = "$3" ]; then
    echo "PASS  $1 (HTTP $3)"
  else
    echo "FAIL  $1 (expected $2, got $3)"
    cat "$BODY"
    echo
    FAILED=1
  fi
}

req() {
  : >"$BODY"
  curl -s -o "$BODY" -w '%{http_code}' "$@"
}

token() { awk '$6=="refresh-token"{print $7}' "$JAR"; }

login() {
  : >"$JAR"
  code=$(req -c "$JAR" -X POST "$BASE/login" -H "Content-Type: application/json" \
    -d "{\"email\":\"$EMAIL\",\"password\":\"$PASSWORD\"}")
  check "login" 200 "$code"
  if [ -z "$(token)" ]; then
    echo "No refresh token received. Is the app running and the user valid?"
    exit 1
  fi
}

code=$(req -X POST "$BASE/register" -H "Content-Type: application/json" \
  -d "{\"fullName\":\"Test User\",\"email\":\"$EMAIL\",\"password\":\"$PASSWORD\",\"phone\":\"+9779812345678\",\"role\":\"ROLE_JOB_SEEKER\"}")
echo "INFO  register (HTTP $code)"

login
OLD=$(token)
check "logout" 204 "$(req -b "$JAR" -c "$JAR" -X POST "$BASE/logout")"
check "refresh with revoked token is rejected" 400 "$(req "$BASE/refresh" -H "Cookie: refresh-token=$OLD")"

login
OLD=$(token)
check "refresh" 200 "$(req -b "$JAR" -c "$JAR" "$BASE/refresh")"
check "refresh with rotated token is rejected" 400 "$(req "$BASE/refresh" -H "Cookie: refresh-token=$OLD")"

req -b "$JAR" -X POST "$BASE/logout" >/dev/null

[ "$FAILED" = 0 ] && echo "ALL TESTS PASSED" || echo "SOME TESTS FAILED"
exit "$FAILED"
