# E-Commerce Platform - Backend

Spring Boot backend for Bags and Cleaning Mops E-Commerce Platform.

## Tech Stack

- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Database**: PostgreSQL 15
- **ORM**: Spring Data JPA / Hibernate
- **Migrations**: Flyway
- **Security**: Spring Security + JWT
- **Payment**: Stripe
- **Documentation**: OpenAPI 3.0 (Swagger)
- **Build**: Maven
- **Containerization**: Docker

## Features

- ✅ User authentication (JWT)
- ✅ Role-based access control (ADMIN, SELLER, BUYER, WHOLESALER)
- ✅ Product catalog with variants and price tiers
- ✅ Shopping cart management
- ✅ Order creation and payment processing
- ✅ Wholesale pricing with bulk tiers
- ✅ Admin panel endpoints
- ✅ Audit logging
- ✅ Notifications system

## Prerequisites

- Java 17+
- Maven 3.9+
- PostgreSQL 15+ (or use Docker)
- Docker & Docker Compose (optional)

## Quick Start

### Using Docker Compose (Recommended)

1. Clone the repository and navigate to backend directory:
```bash
cd backend
```

2. Copy environment variables:
```bash
cp .env.example .env
# Edit .env with your configuration
```

3. Start services:
```bash
docker-compose up -d
```

4. Access the API:
- API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html
- Health Check: http://localhost:8080/actuator/health

### Local Development

1. Start PostgreSQL:
```bash
docker run -d \
  --name ecommerce-postgres \
  -e POSTGRES_DB=ecommerce_db \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -p 5432:5432 \
  postgres:15-alpine
```

2. Configure environment variables (see `.env.example`)

3. Run the application:
```bash
mvn spring-boot:run
```

Or build and run:
```bash
mvn clean package
java -jar target/bag-mop-platform-1.0.0.jar
```

## Configuration

### Environment Variables

Key environment variables (see `.env.example` for full list):

- `DB_URL`: PostgreSQL connection URL
- `DB_USERNAME`: Database username
- `DB_PASSWORD`: Database password
- `JWT_SECRET`: Secret key for JWT signing (min 32 chars)
- `STRIPE_SECRET_KEY`: Stripe secret key
- `STRIPE_PUBLIC_KEY`: Stripe public key
- `STRIPE_WEBHOOK_SECRET`: Stripe webhook secret
- `SMTP_HOST`: SMTP server host
- `SMTP_USERNAME`: SMTP username
- `SMTP_PASSWORD`: SMTP password

### Application Properties

Configuration is in `src/main/resources/application.yml`. Profiles:
- `dev`: Development profile with debug logging
- `prod`: Production profile with optimized settings

## API Endpoints

### Authentication
- `POST /api/v1/auth/signup` - Register new user
- `POST /api/v1/auth/login` - Login user
- `POST /api/v1/auth/refresh` - Refresh token

### Products (Public)
- `GET /api/v1/products` - List products (with pagination, search, filters)
- `GET /api/v1/products/{slug}` - Get product details

### Cart (Authenticated)
- `GET /api/v1/cart` - Get user cart
- `POST /api/v1/cart/items` - Add item to cart
- `PUT /api/v1/cart/items/{id}` - Update cart item quantity
- `DELETE /api/v1/cart/items/{id}` - Remove item from cart

### Orders (Authenticated)
- `POST /api/v1/orders` - Create order
- `GET /api/v1/orders/{id}` - Get order details
- `GET /api/v1/orders` - List user orders

### Admin (Admin/SELLER only)
- `GET /api/v1/admin/products` - List all products
- `POST /api/v1/admin/products` - Create product
- `PUT /api/v1/admin/products/{id}` - Update product
- `DELETE /api/v1/admin/products/{id}` - Delete product
- `GET /api/v1/admin/orders` - List all orders
- `PUT /api/v1/admin/orders/{id}/status` - Update order status

See `src/main/resources/openapi.yaml` for complete API documentation.

## Database

### Migrations

Flyway migrations are in `src/main/resources/db/migration/`:
- `V1__initial_schema.sql` - Initial schema
- `V2__seed_data.sql` - Seed data

### Default Admin User

After running migrations, default admin user:
- Email: `admin@example.com`
- Password: `admin123` (CHANGE IN PRODUCTION!)

## Testing

Run tests:
```bash
mvn test
```

Run integration tests:
```bash
mvn verify
```

## Building

Build JAR:
```bash
mvn clean package
```

Build Docker image:
```bash
docker build -t ecommerce-backend .
```

## Project Structure

```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/ecommerce/
│   │   │   ├── auth/          # Authentication module
│   │   │   ├── product/       # Product catalog
│   │   │   ├── cart/          # Shopping cart
│   │   │   ├── order/         # Order management
│   │   │   ├── payment/       # Payment processing
│   │   │   ├── notification/  # Notifications
│   │   │   ├── admin/         # Admin endpoints
│   │   │   ├── security/      # Security configuration
│   │   │   └── common/        # Shared utilities
│   │   └── resources/
│   │       ├── db/migration/  # Flyway migrations
│   │       └── application.yml
│   └── test/                  # Tests
├── Dockerfile
├── docker-compose.yml
└── pom.xml
```

## Development Roadmap

### Phase A - Backend (Current)
- [x] Project scaffold
- [x] JPA entities and repositories
- [x] Services and controllers
- [x] JWT authentication
- [x] Database migrations
- [x] Docker setup
- [ ] Stripe webhook handler
- [ ] Email notifications
- [ ] Admin panel endpoints
- [ ] Unit and integration tests

### Next Steps
- Implement payment webhook handler
- Add email notification service
- Complete admin endpoints
- Add comprehensive test coverage
- Set up CI/CD pipeline

## Troubleshooting

### Database Connection Issues
- Ensure PostgreSQL is running
- Check connection URL in `application.yml`
- Verify database credentials

### JWT Token Issues
- Ensure `JWT_SECRET` is set (min 32 characters)
- Check token expiration settings

### Stripe Integration
- Use test keys for development
- Configure webhook endpoint in Stripe dashboard
- Use Stripe CLI for local webhook testing: `stripe listen --forward-to localhost:8080/api/v1/payments/webhook`

## License

Proprietary - All rights reserved

