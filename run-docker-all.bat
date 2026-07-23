@echo off
setlocal

REM Compila/crea imágenes y levanta todo en Docker Compose
docker compose up --build -d

echo.
echo Contenedores levantados.
echo - Frontend: http://localhost:4200
echo - Backend:  http://localhost:8080
echo - DB:        localhost:3307

