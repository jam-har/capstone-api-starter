# Record Store API

An application program interface for an online store that connects a sql database to the backend code to be tested and
used for a front end site.

## Description of the Project

This is for a website that sells records or music equipment. It allows users to browse and search for products they like
without the website builders having to store all of the business information locally. This means products can be updated
or added at any time and the information will be recent and consistent for all users. <!-- Three to five sentences. What the application does, who uses it, what problem it solves.
     Write it for someone who has never seen the workbook: a recruiter, a classmate, you in six months. -->

## Entity Relationship Diagram

![Entity Relationship Diagram](images/eer-capstone3.png)

## Features

- Shows all categories of products
- Shows all products together
- Allows users with accounts to modify shopping carts

## User Stories

- As a user, I would like to see all categories, so that I may browse the products in an organized way without logging
  in
- As a user, I would like to filter by categories and/or price, so I may have a narrowed selection of the products that
  fit my budget or taste
- As an admin, I would like to modify products and categories, so that I can update stock and grouping of products
- As a user, I would like to add items to my cart, so that I may order multiple things at once and keep track of what I
  am buying

## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>
- MySql Workbench
- Insomnia 13.5.0

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open
   `src/main/java/com/pluralsight/ECommerceApplication.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run ECommerceApplication.

### Data and configuration

- [create_database_recordshop.sql](database/create_database_recordshop.sql) sits in the database folder in the root of
  the project
- 'captsone-web-applications' is an intelliJ file to run the front end code for the online storefront
- 'capstone-insomnia-collection' is file with almost 200 Postman tests for the API

## Technologies Used

- Java 17
- IntelliJ IDEA
- Insomnia
- MySql

## Demo

![The site](images/website.png)

![Backend API](images/java-api.png)

![Insomnia](images/insomnia.png)

## A piece of code I am proud of

```java
    public ShoppingCart getByUserId(int userId) {
    // load the user's cart rows, look up each product, and build the ShoppingCart
    ShoppingCart shoppingCart = new ShoppingCart();
    List<CartItem> cartItems = shoppingCartRepository.findByUserId(userId);
    for (CartItem cartItem : cartItems) {
        ShoppingCartItem shoppingCartItem = new ShoppingCartItem();
        shoppingCartItem.setProduct(productService.getById(cartItem.getProductId()));
        shoppingCartItem.setQuantity(cartItem.getQuantity());
        shoppingCart.add(shoppingCartItem); //shoppingCart.getItems().put(cartItem.getProductId(), shoppingCartItem); as a possible alternative
    }
}
```

I am most proud of this code because I was very confused with how to set up many of these methods due to there being
multiple models at work for one repository and service. Despite not getting all of my tests to pass, I did get a lot
closer than I originally envisioned.

## Future Work

- I would like to have finished and had a fully functional api where i could test all the features from a user's
  perspective (this includes phases 3-5).
- I also wish I did testing within the IDE as it saves a lot of time and memory versus starting the program and using
  Insomnia.
- Finally, I would like to learn styling and front end design just to make my projects visually appealing and user
  friendly.

## Resources

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- Workbook
- Stack Overflow <https://stackoverflow.com>

## Author

- **Jamison Harris**

## Thanks

- Thank you to Mr. Raymond for all of his wisdom, patience, and encouragement. I definitely would not have finished
  without it.