Question:
Design and implement a Warehouse Inventory Management Service using Spring Boot, Spring Data JPA, and REST APIs, where warehouses maintain inventory of products supplied by different suppliers.

Entities:
1) Warehouse:  id (Long, PK, Auto Increment), warehouseName (Unique), email (Unique), city, warehouseType (Enum - REGIONAL, CENTRAL, DISTRIBUTION, COLD_STORAGE, RETAIL), establishedOn.

2) Product: id (Long, PK, Auto Increment), productName, category	(Enum - ELECTRONICS, GROCERY, CLOTHING, FURNITURE, MEDICINE), unitPrice, quantity, status (Enum - IN_STOCK, OUT_OF_STOCK), warehouse.

API’s:
1. List all warehouses by warehouse type and city

2. Add a new product.
Payload: warehouseId, productName, category, unitPrice, quantity

3. List all products belonging to warehouses in the specified city.
Input: city

4. Update the unit price of a product of a specific warehouse and product name.
Input: warehouseId, product name.
Validate: Warehouse and product exist

5. Display all products along with warehouse details containing warehouseName, warehouseType, city.

6. List all products belonging to a specified category having quantity greater than the specified value.
Input: category, minimum quantity.

7. Delete warehouse details.
Input: warehouse ID.
Validate: Warehouse exist.

- Use MySQL Relational Database to save resources.
- None of the fields in product table are Nullable.
- Rest URL should be named as per REST best practices.
- Response codes should be as per REST guidelines (201 for resource creation, 404 for not found, 200 for ok...)
- Error handling in case of failures.
- Note: - You have to test all API's on Postman or Swagger