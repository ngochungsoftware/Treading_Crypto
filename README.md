# Treading (Spring Boot)

A Spring Boot 3.5 application (Java 17) for crypto trading features.


## Features
- User authentication (signup, signin) with JWT
- Optional two-factor authentication (OTP)
- Password reset via OTP
- User profile management
- Wallet: view balance, deposit, pay orders, wallet-to-wallet transfer
- Orders and payments (Stripe/Razorpay integration hooks)
- Assets and watchlists
- Transactions history
- Withdrawals (user requests and admin processing)
- Market data integration for coins (search, top 50, charts, details)

## Architecture Overview
- Spring Boot application with layered structure:
  - `controller`: REST endpoints
  - `service`: business logic
  - `repository`: data access using Spring Data JPA
  - `modal` (entities/models)
  - `config`: security and JWT
- Stateless authentication with JWT; `/api/**` requires authentication, others are public
- MySQL as primary datastore

## Tech Stack
- Spring Boot (Web, Security, Data JPA, Mail)
- MySQL 8
- JWT (jjwt)
- Payment SDKs: Stripe, Razorpay
- Maven

## Prerequisites
- Docker and Docker Compose

## Configuration
The app reads default properties from `src/main/resources/application.properties`.

Key properties:
- `server.port` (default `5455`)
- `spring.datasource.url` (defaults to `jdbc:mysql://${MYSQL_HOST:localhost}:3306/yt_treading`)
- `spring.datasource.username`, `spring.datasource.password`
- Payment keys: `stripe.api.key`, `razorpay.api.key`, `razorpay.api.secret`

You can override via environment variables when running the container. Examples used below.

## Quick Start with Docker Compose
Build and run the app with MySQL using Docker Compose.

```bash
# From the project root
docker compose up -d --build
```

- App: `http://localhost:5455`
- MySQL exposed on `localhost:3306` (DB `yt_treading`)

Environment in `docker-compose.yml`:
- App connects to DB `db` host via `jdbc:mysql://db:3306/yt_treading`
- Credentials: `app` / `app_password` for app user; root password `example_123`

To view logs:
```bash
docker compose logs -f app
```

Stop and remove containers:
```bash
docker compose down -v
```

## Build Docker Image Manually
If you prefer manual steps:

```bash
# Build image
docker build -t treading-app:latest .

# Run MySQL
docker run -d --name treading-mysql \
  -e MYSQL_DATABASE=yt_treading \
  -e MYSQL_ROOT_PASSWORD=example_123 \
  -e MYSQL_USER=app \
  -e MYSQL_PASSWORD=app_password \
  -p 3306:3306 \
  mysql:8.4

# Run app
docker run -d --name treading-app --link treading-mysql:db \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://db:3306/yt_treading \
  -e SPRING_DATASOURCE_USERNAME=app \
  -e SPRING_DATASOURCE_PASSWORD=app_password \
  -e SERVER_PORT=5455 \
  -p 5455:5455 \
  treading-app:latest
```

## Local Development (without Docker)
```bash
./mvnw spring-boot:run
```
Make sure MySQL is running locally and `application.properties` matches your credentials.

## Environment Variables Mapping
- `SPRING_DATASOURCE_URL` → `spring.datasource.url`
- `SPRING_DATASOURCE_USERNAME` → `spring.datasource.username`
- `SPRING_DATASOURCE_PASSWORD` → `spring.datasource.password`
- `SERVER_PORT` → `server.port`
- `SPRING_JPA_HIBERNATE_DDL_AUTO` → `spring.jpa.hibernate.ddl-auto`
- `STRIPE_API_KEY` → `stripe.api.key`
- `RAZORPAY_API_KEY` → `razorpay.api.key`
- `RAZORPAY_API_SECRET` → `razorpay.api.secret`

## Notes
- The Dockerfile uses a multi-stage build with Maven and a JRE base image.
- The app jar is copied from `target/*.jar`. Maven packaging occurs during the image build.
- Adjust memory via `JAVA_OPTS` if needed.


## Security & Authentication
- JWT is expected in the `Authorization` header as `Bearer <token>`
- Token contains `email` and `authorities`; 24h expiration
- Security config requires authentication for all `/api/**` routes; others are permitted
- Two-factor OTP endpoints allow enabling and verifying 2FA

## API Overview (high-level)

Public/auth endpoints:
- `POST /auth/signup` — register user
- `POST /auth/signin` — login and receive JWT
- `POST /auth/two-factor/otp/{otp}` — verify 2FA during signin
- `POST /auth/users/reset-password/send-otp` — request password reset OTP

User endpoints (JWT required: add `Authorization: Bearer <token>`):
- `GET /api/users/profile` — get current user profile
- `POST /api/users/verification/{verificationType}/send-otp` — send OTP for email/mobile
- `PATCH /api/users/enable-two-factor/verify-otp/{otp}` — enable 2FA
- `PATCH /api/users/reset-password/verify-otp` — reset password with OTP

Wallet & Transactions (JWT):
- `GET /api/wallet` — get wallet
- `PUT /api/wallet/{walletId}/transfer` — wallet-to-wallet transfer
- `PUT /api/wallet/order/{orderId}/pay` — pay order from wallet
- `PUT /api/wallet/deposit` — deposit into wallet
- `GET /api/transactions` — list wallet transactions

Orders & Payments (JWT unless noted by controller-level mapping):
- `POST /api/orders/pay` — create order payment
- `GET /api/orders/{orderId}` — get order by id
- `POST /api/payment/{paymentMethod}/amount/{amount}` — initiate payment

Payment details (JWT):
- `POST /api/payment-details` — add payment details
- `GET /api/payment-details` — get user's payment details

Assets & Watchlist (JWT):
- `GET /api/asset` — list user assets
- `GET /api/asset/{assetId}` — get asset by id
- `GET /api/asset/coin/{coinId}/user` — get asset by coin for current user
- `GET /api/watchlist/user` — get user's watchlist
- `POST /api/watchlist/create` — create watchlist
- `GET /api/watchlist/{watchlistId}` — get by id
- `PATCH /api/watchlist/add/coin/{coinId}` — add coin to watchlist

Withdrawals:
- `POST /api/withdrawal/{amount}` — request withdrawal (JWT)
- `GET /api/withdrawal` — user's withdrawal history (JWT)
- `PATCH /api/admin/withdrawal/{id}/proceed/{accept}` — admin process a withdrawal
- `GET /api/admin/withdrawal` — admin list all withdrawal requests

Coins (public):
- `GET /coins/search?q=...` — search coins
- `GET /coins/top50` — top 50 by market rank
- `GET /coins/{coinId}/chart?days=N` — market chart
- `GET /coins/details/{coinId}` — coin details
- `GET /coins/treading` — trending coins

Note: Some endpoints may apply additional validation/authorization within services.

## Data Model (selected entities)
- `User`, `Wallet`, `WalletTransaction`
- `Order`, `OrderItem`, `PaymentOrder`, `PaymentDetails`
- `Asset`, `Coin`, `Watchlist`
- `Withdrawal`, `TwoFactorOTP`, `VerificationCode`, `ForgotPasswordToken`

## Configuration Details
- Database: set `spring.datasource.url`, `spring.datasource.username`, `spring.datasource.password`
- JPA/Hibernate: `spring.jpa.hibernate.ddl-auto` (default `update`)
- Payments: set `stripe.api.key`, `razorpay.api.key`, `razorpay.api.secret`
- Security: JWT secret is currently hard-coded in `config.JwtConstant.SECRET_KEY` — for production, externalize via env/secret management
- CORS: `AppConfig.corsconfigurationSource()` is not configured; adjust for your frontend

## Build & Test
```bash
# Run tests
./mvnw -q -DskipTests=false test

# Package jar
./mvnw -q -DskipTests package
```

## Troubleshooting
- Database connection errors: ensure MySQL is reachable and credentials match env/properties
- 401 Unauthorized on `/api/**`: include `Authorization: Bearer <token>` header
- Payment errors: verify API keys; check gateway dashboards
- Port conflicts: change `SERVER_PORT` or container port mapping
- Docker on Apple Silicon: MySQL 8.4 image supports arm64; if issues, try `mysql:8`
