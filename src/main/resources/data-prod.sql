insert into rental_store( name_of_store, location, email) VALUES ('MovieLand','New York City','movieland@lamp.com' );
insert into rental_store( name_of_store, location, email) VALUES ('Cinematron','Amsterdam','cinematron@lamp.com');
insert into rental_store( name_of_store, location, email) VALUES ('Cinema Antwerp','Antwerp','cinemaantwerp@lamp.com');
insert into rental_store( name_of_store, location, email) VALUES ('SmallVienna','Ruse','freespirit@lamp.com');

insert into movie(title, genre, release_date, language, price) values ('Dune 2', 'Sci-Fi', '2024-02-28', 'English', 24.99);
insert into movie(title, genre, release_date, language, price) values ('Oppenheimer', 'Thriller', '2024-07-21', 'English', 17.99);
insert into movie(title, genre, release_date, language, price) values ('Barbie', 'Comedy', '2024-07-21', 'English', 17.99);
insert into movie(title, genre, release_date, language, price) values ('Beetlejuice Beetlejuice', 'Horror', '2024-09-10', 'English', 20.02);
insert into movie(title, genre, release_date, language, price) values ('Red Sparrow', 'Thriller', '2024-03-02', 'English, Russian', 9.99);
insert into movie(title, genre, release_date, language, price) values ('Lady Bird','Romance','2017-09-01','English',9.99);


insert into customer(first_name, last_name, date_of_birth, email, customer_of_store) VALUES ('Martin','Ivanov','2004-07-21', 'martin21@lamp.com', 1);
insert into customer(first_name, last_name, date_of_birth, email, customer_of_store) VALUES ('Vesela', 'Baldeva', '2004-12-08', 'vesi0812@lamp.com', 1);
insert into customer(first_name, last_name, date_of_birth, email, customer_of_store) VALUES ('Ivan', 'Kychukov', '2003-04-18', 'aatroxmaster14@lamp.com', 3);
insert into customer(first_name, last_name, date_of_birth, email, customer_of_store) VALUES ('Andreea', 'Enchu', '2004-03-10', 'andreeaisnot10@lamp.com', 2);
insert into customer(first_name, last_name, date_of_birth, email, customer_of_store) VALUES ('Eva', 'Reichel', '2004-12-24', 'IchLiebeDE@lamp.com', 3);
insert into customer(first_name, last_name, date_of_birth, email, customer_of_store) VALUES ('Radu', 'Radilov', '2004-10-29', 'radil1bodil2@lamp.com', 2);
insert into customer(first_name, last_name, date_of_birth, email, customer_of_store) VALUES ('Shivam', 'Jha', '2008-11-02', 'IndiaTheBest@lamp.com', 1);
insert into customer(first_name, last_name, date_of_birth, email, customer_of_store) VALUES ('David', 'Samuel', '2002-05-05', 'SmallBig@lamp.com', 1);
insert into customer(first_name, last_name, date_of_birth, email, customer_of_store) VALUES ('Rufina', 'Ribova', '1999-12-30', 'bestEmail@lamp.com', 1);

insert into rented_movies (movie_id, customer_id) VALUES (2,1);
insert into rented_movies (movie_id, customer_id) VALUES (3,1);
insert into rented_movies (movie_id, customer_id) VALUES (6,2);
insert into rented_movies (movie_id, customer_id) VALUES (3,2);
insert into rented_movies (movie_id, customer_id) VALUES (1,3);
insert into rented_movies (movie_id, customer_id) VALUES (5,4);
insert into rented_movies (movie_id, customer_id) VALUES (4,5);
insert into rented_movies (movie_id, customer_id) VALUES (2,6);

