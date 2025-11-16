# API Endpoints Reference

## Base URL
```
http://localhost:8080
```

## API Base Path
```
/api/v1
```

## Full API URLs

### Authentication Endpoints

#### Sign Up (Register)
- **URL**: `http://localhost:8080/api/v1/auth/signup`
- **Method**: `POST`
- **Body**:
```json
{
  "email": "user@example.com",
  "password": "password123",
  "name": "John Doe",
  "role": "BUYER"
}
```

#### Login
- **URL**: `http://localhost:8080/api/v1/auth/login`
- **Method**: `POST`
- **Body**:
```json
{
  "email": "user@example.com",
  "password": "password123"
}
```

#### Refresh Token
- **URL**: `http://localhost:8080/api/v1/auth/refresh`
- **Method**: `POST`
- **Body**:
```json
{
  "refreshToken": "your_refresh_token_here"
}
```

### Product Endpoints

#### List Products (Public)
- **URL**: `http://localhost:8080/api/v1/products`
- **Method**: `GET`
- **Query Parameters**:
  - `page` (optional): Page number (default: 0)
  - `size` (optional): Page size (default: 20)
  - `search` (optional): Search term
  - `category` (optional): Category slug
  - `sort` (optional): Sort field

#### Get Product by Slug
- **URL**: `http://localhost:8080/api/v1/products/{slug}`
- **Method**: `GET`
- **Example**: `http://localhost:8080/api/v1/products/bag-001`

### Cart Endpoints (Requires Authentication)

#### Get User Cart
- **URL**: `http://localhost:8080/api/v1/cart`
- **Method**: `GET`
- **Headers**: `Authorization: Bearer {token}`

#### Add Item to Cart
- **URL**: `http://localhost:8080/api/v1/cart/items`
- **Method**: `POST`
- **Headers**: `Authorization: Bearer {token}`
- **Body**:
```json
{
  "productVariantId": 1,
  "qty": 2
}
```

#### Update Cart Item
- **URL**: `http://localhost:8080/api/v1/cart/items/{id}`
- **Method**: `PUT`
- **Headers**: `Authorization: Bearer {token}`
- **Body**:
```json
{
  "qty": 3
}
```

#### Remove Cart Item
- **URL**: `http://localhost:8080/api/v1/cart/items/{id}`
- **Method**: `DELETE`
- **Headers**: `Authorization: Bearer {token}`

### Order Endpoints (Requires Authentication)

#### Create Order
- **URL**: `http://localhost:8080/api/v1/orders`
- **Method**: `POST`
- **Headers**: `Authorization: Bearer {token}`
- **Body**:
```json
{
  "shippingAddress": {
    "name": "John Doe",
    "street": "123 Main St",
    "city": "New York",
    "state": "NY",
    "zipCode": "10001",
    "country": "USA",
    "phone": "+1234567890"
  }
}
```

#### Get Order by ID
- **URL**: `http://localhost:8080/api/v1/orders/{id}`
- **Method**: `GET`
- **Headers**: `Authorization: Bearer {token}`

#### List User Orders
- **URL**: `http://localhost:8080/api/v1/orders`
- **Method**: `GET`
- **Headers**: `Authorization: Bearer {token}`
- **Query Parameters**:
  - `page` (optional): Page number
  - `size` (optional): Page size

## Other Useful URLs

### Swagger UI (API Documentation)
```
http://localhost:8080/swagger-ui.html
```

### Health Check
```
http://localhost:8080/actuator/health
```

### API Info
```
http://localhost:8080/actuator/info
```

## Testing with cURL

### Sign Up Example
```bash
curl -X POST http://localhost:8080/api/v1/auth/signup \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123",
    "name": "Test User",
    "role": "BUYER"
  }'
```

### Login Example
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123"
  }'
```

### Get Products Example
```bash
curl -X GET http://localhost:8080/api/v1/products
```

### Get Cart (with token)
```bash
curl -X GET http://localhost:8080/api/v1/cart \
  -H "Authorization: Bearer YOUR_JWT_TOKEN_HERE"
```

## Testing with Postman

1. **Base URL**: `http://localhost:8080`
2. **For authenticated endpoints**, add header:
   - Key: `Authorization`
   - Value: `Bearer {your_jwt_token}`

## Default Admin User

After first run, you can login with:
- **Email**: `admin@example.com`
- **Password**: `admin123`

Use this to get an admin token for testing admin endpoints.

