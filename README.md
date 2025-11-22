# E-commerce API Demo

This is a demo Spring Boot REST API project showcasing an e-commerce workflow where Products are displayed, linked to Orders, which interact with Inventory and Shipping systems. All endpoints are exposed via REST APIs with Swagger UI documentation.

## Architecture

- **Monolith Spring Boot application** with modular domain structure
- **In-memory H2 database** with JPA/Hibernate for persistence
- **SpringDoc OpenAPI 3** for Swagger UI integration
- **RESTful APIs** for each domain system

## Domain Models & Workflow

1. **Product** - Product catalog with name, description, price, SKU
2. **Order** - Customer orders with order items
3. **OrderItem** - Links Product to Order with quantity
4. **Inventory** - Stock levels per product
5. **Shipping** - Shipping information linked to orders

### Workflow
- Products are displayed in the catalog
- Customers create Orders with OrderItems
- When an Order is created, Inventory is automatically updated
- Shipping is automatically created for each Order

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Setup & Running

1. **Clone the repository** (if applicable)

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

   Or run the main class:
   ```bash
   java -jar target/ecommerce-demo-1.0.0.jar
   ```

4. **Access the application**
   - Application: `http://localhost:8080`
   - Swagger UI: `http://localhost:8080/swagger-ui/index.html`
   - API Docs (JSON): `http://localhost:8080/v3/api-docs`
   - H2 Console: `http://localhost:8080/h2-console`
     - JDBC URL: `jdbc:h2:mem:ecommercedb`
     - Username: `sa`
     - Password: (leave empty)

## API Endpoints

### Product API
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID

### Order API
- `GET /api/orders` - Get all orders
- `GET /api/orders/{id}` - Get order by ID
- `POST /api/orders` - Create a new order
  ```json
  {
    "customerId": "CUST-001",
    "items": [
      {
        "productId": 1,
        "quantity": 2
      }
    ]
  }
  ```

### Inventory API
- `GET /api/inventory` - Get all inventory records
- `GET /api/inventory/product/{productId}` - Get inventory by product ID

### Shipping API
- `GET /api/shipping` - Get all shipping records
- `GET /api/shipping/order/{orderId}` - Get shipping by order ID

## Testing with Swagger UI

1. Navigate to `http://localhost:8080/swagger-ui/index.html`
2. Explore available APIs organized by tags
3. Test endpoints directly from the Swagger UI interface
4. View request/response schemas

## Sample Test Flow

1. **View Products**: `GET /api/products`
   - See all available products with dummy data

2. **Check Inventory**: `GET /api/inventory`
   - View stock levels for all products

3. **Create an Order**: `POST /api/orders`
   ```json
   {
     "customerId": "CUST-001",
     "items": [
       {
         "productId": 1,
         "quantity": 2
       },
       {
         "productId": 2,
         "quantity": 1
       }
     ]
   }
   ```
   - This will automatically:
     - Create the order with order items
     - Update inventory quantities
     - Create shipping information

4. **View Order**: `GET /api/orders/{orderId}`
   - See the created order with all order items

5. **View Shipping**: `GET /api/shipping/order/{orderId}`
   - See the shipping information created for the order

6. **Check Updated Inventory**: `GET /api/inventory`
   - Verify that inventory quantities have been reduced

## Dummy Data

The application automatically initializes with the following dummy data on startup:

- **8 Products**: Laptop, Smartphone, Headphones, Tablet, Smartwatch, Keyboard, Mouse, Monitor
- **8 Inventory Records**: Corresponding stock levels for each product

## Technologies Used

- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database (in-memory)
- SpringDoc OpenAPI 3 (Swagger)
- Lombok
- Maven

## Project Structure

```
src/
  main/
    java/com/ecommerce/demo/
      EcommerceDemoApplication.java
      controller/
        ProductController.java
        OrderController.java
        InventoryController.java
        ShippingController.java
      service/
        ProductService.java
        OrderService.java
        InventoryService.java
        ShippingService.java
      repository/
        ProductRepository.java
        OrderRepository.java
        InventoryRepository.java
        ShippingRepository.java
      model/
        Product.java
        Order.java
        OrderItem.java
        Inventory.java
        Shipping.java
      config/
        SwaggerConfig.java
        DataInitializer.java
    resources/
      application.properties
  pom.xml
```

## Notes

- The H2 database is in-memory and data will be lost when the application stops
- All relationships between entities are properly configured with JPA
- The order creation process automatically updates inventory and creates shipping records
- Swagger UI provides interactive API documentation and testing capabilities
