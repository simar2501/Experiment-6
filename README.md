# Experiment 6 – JWT Authentication

## Objective
To implement and test JSON Web Token (JWT) based authentication in a Node.js/Express backend REST API, and verify secure access control on protected routes using Postman.

---

## Theory

### What is JWT?
JSON Web Token (JWT) is an open standard (RFC 7519) for securely transmitting information between parties as a compact, self-contained JSON object. It is digitally signed, meaning the information can be verified and trusted. JWT is most commonly used for **authentication and authorization** in modern web applications.

### Structure of a JWT
A JWT has three Base64URL-encoded parts separated by dots: xxxxx.yyyyy.zzzzz

| Part | Name | Description |
|------|------|-------------|
| xxxxx | Header | Token type (JWT) and hashing algorithm (e.g., HS256) |
| yyyyy | Payload | Claims — username, user ID, roles, expiry time |
| zzzzz | Signature | Header + Payload signed with a secret key |

### How It Works
1. User sends credentials to `POST /login`
2. Server validates credentials
3. Server generates and signs a JWT using a secret key
4. Token is returned to the client
5. Client attaches the token in the `Authorization` header for future requests: Authorization: Bearer <token>
6. Server middleware verifies the token and grants or denies access

---

## Tools & Technologies

| Tool | Purpose |
|------|---------|
| Node.js | Backend runtime |
| Express.js | Web framework for routing |
| jsonwebtoken (npm) | JWT generation and verification |
| Postman | API testing |
| localhost:8080 | Local development server |

---

## API Endpoints

### `POST /login`
Accepts credentials and returns a signed JWT token if valid.

**Request Body:**
```json
{
  "username": "user123",
  "password": "password123"
}
```

**Success — `200 OK`:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ1c2VyMTIz..."
}
```

**Failure — `403 Forbidden`:** Returned when wrong credentials are provided. No token issued.

---

### `GET /protected`
A secured route that requires a valid JWT Bearer Token.

**With valid token → `200 OK`:**
```json
{
  "message": "✅ You have access to protected data!"
}
```

**Without token → `403 Forbidden`:** Middleware blocks the request immediately.

---

## Screenshots

### 1. Successful Login — Token Received
![Login Success](screenshots/Screenshot%202026-04-17%20144452.png)

### 2. Accessing Protected Route with Valid Token
![Protected Route - Authorized](screenshots/Screenshot%202026-04-17%20145920.png)

### 3. Accessing Protected Route without Token
![Protected Route - No Auth](screenshots/Screenshot%202026-04-17%20150056.png)

### 4. Login with Wrong Password
![Login Failure](screenshots/Screenshot%202026-04-17%20150339.png)

---

## Test Results

| Test Case | Endpoint | Auth | Status | Result |
|-----------|----------|------|--------|--------|
| Correct credentials | `POST /login` | None | `200 OK` | JWT token returned |
| Wrong password | `POST /login` | None | `403 Forbidden` | Access denied |
| Valid token | `GET /protected` | Bearer Token | `200 OK` | Protected data returned |
| No token | `GET /protected` | No Auth | `403 Forbidden` | Access blocked |

---

## Key Concepts

- **Stateless Authentication** — No server-side session storage; all info is encoded in the token
- **Bearer Token Authorization** — Token is passed via the HTTP `Authorization` header
- **Route Protection Middleware** — Validates JWT before allowing access to protected routes
- **Proper Status Codes** — `200 OK` for success, `403 Forbidden` for unauthorized access

---

## Conclusion
This experiment successfully demonstrated JWT-based authentication in a Node.js/Express REST API. The `/login` endpoint issues a signed token on valid credentials, and the `/protected` endpoint enforces token-based access control via middleware. Unauthorized requests — wrong passwords or missing tokens — are correctly rejected with `403 Forbidden`, confirming the authentication mechanism works as intended.
