# Mini E-Commerce

Spring Boot 기반 미니 쇼핑몰 백엔드 REST API

## Tech Stack

- Java 17, Spring Boot 3.2
- Spring Data JPA, Spring Security
- JWT 인증 (jjwt 0.12)
- H2 Database (개발) / MySQL (운영)
- Lombok, Gradle

## API Endpoints

### Auth
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/signup` | 회원가입 |
| POST | `/api/auth/login` | 로그인 (JWT 발급) |

### Products
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/products` | 상품 목록 조회 |
| GET | `/api/products/{id}` | 상품 상세 조회 |
| POST | `/api/products` | 상품 등록 (ADMIN) |

### Cart
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/cart` | 장바구니 조회 |
| POST | `/api/cart` | 장바구니 추가 |
| DELETE | `/api/cart/{id}` | 장바구니 항목 삭제 |

### Orders
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/orders` | 주문 생성 (장바구니 기반) |
| GET | `/api/orders` | 주문 내역 조회 |
| POST | `/api/orders/{id}/cancel` | 주문 취소 |

## Run

```bash
./gradlew bootRun
```

H2 Console: http://localhost:8080/h2-console
