# Renting Movie Store - Project Spring
##### Student name:  Martin Ivanov

### Entity explain

#### Customer
###### Attributes
1. <code>customerId </code> :
   - Type: <code>int</code>
   - Primary Key (@Id) with auto-incrementing ID generation (@GeneratedValue).
   - Represents the unique identifier for each customer.
2. <code> firstName </code> and <code>lastName</code> : 

    - Type: <code>String</code>
    - Annotated with @NotBlank, forcing that these fields cannot be null or empty.
    - Represents the customer's first and last names.
3. <code> dateOfBirth </code>
    
    - Type: <code> LocalDate</code>
    - Annotated with @NotNull, showing this value is mandatory.
    - Represents the customer's date of birth.
4. <code> email </code>

    - Type: <code>String</code>
    - Annotated with @NotBlank and @Email, enforcing valid email format and non-emptiness.
    - Contact with the customer.

###### Relationships
1. <code>customerOfStore</code>

    - Type: <code>RentalStore</code>
    - Annotation: <code>@ManyToOne</code>
      - Many customers belong to one store.
    - The foreign key (<code>@JoinColumn</code>) maps this entity to the <i>RentalStore</i> entity.
    - Represents the store associated with the customer.
2. <code>rentedMovies</code>

    - Type: List\<Movie\> 
    - Annotation: <code>@ManyToMany</code>
      - Customers can rent multiple movies, and movies can be rented by multiple customers.
    - Cascade operations like DETACH and REFRESH are enabled to manage relationships.
    - This bidirectional relationship is mapped by the rentedBy field in the Movie entity.

###### Behavior
1. Constructors
    - Multiple constructors provide flexibility for creating Customer objects with different levels of detail.
    - Includes a no-argument constructor for JPA compliance.
2. Methods
    - Getters and setters for accessing and modifying attributes
    - <code>rentMovie(Movie movie)</code>: Handles adding a movie to the customer’s rental list and ensures the bidirectional relationship is maintained.
3. toString()
   - A detailed string representation of the Customer object, including ID, name, associated store, date of birth, email, and rented movies.
###### High-Level Connections
1. RentalStore: Defines the store the customer is associated with, reflecting a many-to-one relationship.
    - Example: Multiple customers renting from a single store.
2. Movie: Tracks movies rented by the customer, emphasizing the many-to-many relationship
    - Example: A customer rents several movies, and each movie may be rented by multiple customers.

#### Movie
###### Attributes
1. <code>movieId </code> :
    - Type: <code>int</code>
    - Primary Key (@Id) with auto-incrementing ID generation (@GeneratedValue).
    - Represents the unique identifier for each movie.

2. <code>title</code> :

    - Type: <code>String</code>
    - Annotated with @NotBlank, forcing that it cannot be null or empty.
    - Length validation (@Size) ensures the title is between 1 and 100 characters.

3. <code>genre</code> : 

    - Type: <code>genre</code> (custom enum)
    - Includes a custom attribute converter (@Convert) for mapping the genre to a database-compatible format.
    - Validation through @ValidGenre ensures valid genre values.
4. <code> releaseDate </code>

    - Type: <code> LocalDate</code>
    - Annotated with @NotNull and @Past to enforce that every movie must have a release date that lies in the past.
5. <code> language </code>

    - Type: <code>String</code>
    - Annotated with @NotBlank to ensure every movie specifies a language.
6. <code> price </code>

    - Type: <code>double</code>
    - Annotated with @Positive to validate that the price is greater than zero.


###### Relationships
1. <code>rentedBy</code>

    - Type: List<Customer\>
    - Annotation: <code>@ManyToMany</code>
        - Each movie can be rented by multiple customers, and customers can rent multiple movies.
    - The relationship is mapped using a join table rented_movies with movie_id and customer_id as join columns.
    - Represents the customers who have rented the movie.

###### Behavior
1. Constructors
    - Multiple constructors provide flexibility for creating Movie objects with different levels of detail.
    - Includes a no-argument constructor for JPA compliance.
2. Methods
    - Getters and setters for accessing and modifying attributes
    - <code>addCustomer(Customer customer)</code>: Adds a customer to the rentedBy list, ensuring no duplicate entries.
3. toString()
    - A detailed string representation of the Movie object.
    - Includes attributes like title, ID, genre, release date, language, price, and the first customer who rented it (if there are any).
###### High-Level Connections
1. Customer:
    - Many-to-many relationship with the Customer entity.
    - Each movie can be rented by multiple customers, and each customer can rent multiple movies.
    - Bidirectional relationship

#### RentalStore
###### Attributes
1. <code>storeId </code> :
    - Type: <code>int</code>
    - Primary Key (@Id) with auto-incrementing ID generation (@GeneratedValue).
    - Uniquely identifies each rental store.

2. <code>storeName</code> :

    - Type: <code>String</code>
    - Represents the name of the store.
    - Stored in the database under the column name - name_of_store.

3. <code> location </code>

    - Type: <code>String</code>
    - Shows in which city is the store.
4. <code> email </code>

    - Type: <code>String</code>
    - Contact for each store.


###### Relationships
1. <code>customers</code>

    - Type: List<Customer\>
    - Annotation: <code>@OneToMany(mappedBy = "customerOfStore", cascade = CascadeType.ALL)</code>
        - One rental store can serve multiple customers.
        - The mappedBy attribute indicates the relationship is mapped by the <i>customerOfStore</i> field in the Customer entity.
    - Cascade type ALL ensures related customers are managed automatically with the store.


###### Behavior
1. Constructors
    - Multiple constructors provide flexibility for creating RentalStore objects with different levels of detail.
    - Includes a no-argument constructor for JPA compliance.
2. Methods
    - Getters and setters for accessing and modifying attributes
    - <code>addCustomer(Customer customer)</code>: Adds a customer to the customers list and sets the customer's store association.
3. toString()
    - A detailed string representation of the RentalStore object.
    - Provides a concise description of the rental store, including its name, ID, location, and email.
###### High-Level Connections
1. Customer:
    - One-to-many relationship with the Customer entity.
    - A store can rent out to multiple customers. Customers can be connected only to one store.
    - Bidirectional relationship



### Explain your profiles

##### Repository Profiles
1. javaCollection
    - This profile gets the data from the <code> DataFactory</code> class. In this profile, it was used <code>stream</code> and <code>filter</code>.
2. JDBCTemplate
    - This profile either uses H2 or JDBC. In this profile, it was mainly uses <code>JdbcTemplate</code> and queries were written.
3. JPATemplate
    - This profile uses the <code>EntityManager</code>. The queries were written in JPA.
4. Week10JPARep
    - This profile is also JPA. It uses the JPA <code>JpaRepository<Movie, Integer></code>. Queries were written with the <code>@Query</code> annotation.

##### Application.Properties Profiles
1. dev
    - In this profile, H2 schema and data are used and inserted
2. prod
    - In this profile, JDBC schema and data are used and inserted 

### DataBase

##### H2
url: jdbc:h2:mem:renting_movies <br>
username: sa <br>
password: 
##### JDBC
url: jdbc:postgresql://localhost:5433/Movies <br>
username: postgres <br>
password: Student_1234 <br>

### How to run the application
To access the main page of my application <strong>http://localhost:8081/</strong>.
