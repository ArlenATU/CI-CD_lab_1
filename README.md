## Lab 9: Mockito and MockMvc

### How to Run the Tests
- In IntelliJ: Open `ProductServiceTest` and `ProductControllerTest`, then click the green run arrow next to each class name.
- Using Maven: Open the Maven tab on the right, expand Lifecycle, and double-click `test` (or just run `./mvnw test` / `mvn test` in the terminal).

### Reflection Questions

1. What is the difference between `@Mock` and `@MockitoBean` (or `@MockBean`)?
   `@Mock` is just from Mockito and is used in normal unit tests where Spring doesn't start up at all—it creates a fake object that gets passed into the class we're testing with `@InjectMocks`. `@MockitoBean` (or `@MockBean` in older Spring Boot 3.0–3.3) is used when Spring does start part of the app, like in `@WebMvcTest`. It creates a fake object and swaps it in for the real bean inside Spring's context.

2. Why does `ProductServiceTest` mock two repositories?**
   Because `ProductService` uses both of them. It needs `ProductRepository` to look up and save products, and `CategoryRepository` to check if a category exists when making a new product. Mocking both lets us test the service logic on its own without touching a real database.

3. Why would an HTTP 200 assertion alone be insufficient for the minimum-price endpoint?**
   Getting a 200 OK just means the endpoint didn't crash—it doesn't prove it actually sent back the right JSON data, the right product names/fields, or that it even passed the right minimum price to `ProductService`.

4. Why does the unknown-category test verify that `save()` is never called?
   If the category ID doesn't exist, the service should stop right away and throw a 400 Bad Request error. Checking that `save()` is never called makes sure we don't accidentally save a broken product with a missing/invalid category to the database.

5. Would these tests detect an incorrect JPQL `JOIN` in `ProductRepository`? What type of test would be needed?**
   No, because we mocked the repository in the service test and mocked the service in the controller test, so the actual JPQL query never runs. To catch a bug in a JPQL `JOIN`, we'd need a **JPA integration test** (like `@DataJpaTest`) that runs the real repository against a real or in-memory database like H2.