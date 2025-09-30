package be.kdg.programming3.projectspring;

import be.kdg.programming3.projectspring.domain.Genre;
import org.springframework.boot.CommandLineRunner;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;

public class JDBCTests implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        //Query the database
        try(Connection connection = DriverManager.getConnection("jdbc:h2:mem:renting_movies","sa","")) {
            try(Statement statement = connection.createStatement()) {
                try(ResultSet resultSet = statement.executeQuery("select * from MOVIES")) {
                    while(resultSet.next()) {
                        int id = resultSet.getInt("id");
                        String title = resultSet.getString("title");
                        Genre genre = Genre.valueOf(resultSet.getString("genre"));
                        LocalDate releaseDate = resultSet.getDate("release_date").toLocalDate();
                        String language = resultSet.getString("language");
                        double price = resultSet.getDouble("price");
                        System.out.println(id + " "+ title + " " + genre + " " + releaseDate + " " + language + " " + price);
                    }
                }
            }
        }
        //Do an insert:
        try(Connection connection = DriverManager.getConnection("jdbc:h2:mem:renting_movies","sa","")) {
            try(Statement statement = connection.createStatement()) {
                int result = statement.executeUpdate("Insert into MOVIES(TITLE, GENRE, RELEASE_DATE, LANGUAGE, PRICE) " +
                        "VALUES ( 'Dummy', 'Fantasy',11/11/1111, '11Languages',11.11 )");
                System.out.println("Number of rows inserted: " + result);
            }
        }
        //Do a delete:
        try(Connection connection = DriverManager.getConnection("jdbc:h2:mem:renting_movies","sa","")) {
            try(Statement statement = connection.createStatement()) {
                int result = statement.executeUpdate("Delete from MOVIES WHERE TITLE = lower('Dummy')");
                System.out.println("Number of rows deleted: " + result);
            }
        }

    }

}
