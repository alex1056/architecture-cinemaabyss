# Temperature API

## Prerequisites

- Docker

## Getting Started

### Start
```bash
docker build -t cinemaabyss-proxy-service-img . 
docker run --name cinemaabyss-proxy-service -p 8000:8000 cinemaabyss-proxy-service-img
```

### Restart
```bash
docker rm cinemaabyss-proxy-service && docker run --name cinemaabyss-proxy-service -p 8000:8000 cinemaabyss-proxy-service-img
```

### Stop
```bash
docker stop cinemaabyss-proxy-service
```

### Start docker compose с удалением старых контейнеров
```bash
docker compose up -d --build --force-recreate --remove-orphans
```


## API Endpoints

- `!!GET /temperature/:id` - получение случайной температуры по локации
- `!!GET /temperature?location={location}` - получение случайной температуры по локации