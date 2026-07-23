#!/usr/bin/env sh
set -eu

docker compose up --build -d

echo "Frontend: http://localhost:4200"
echo "Backend:  http://localhost:8080"
echo "DB:        localhost:3307"

