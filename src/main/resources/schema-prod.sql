-- auto-generated definition
drop table  if exists customer cascade ;
drop table if exists movie cascade;
drop table if exists rental_store cascade;
drop table if exists rented_movies cascade;
create table movie
(
    movie_id     serial
        constraint movie_id_pk
            primary key,
    title        varchar(100)     not null,
    genre        varchar(50)      not null,
    release_date date not null,
    language     varchar(100)     not null,
    price        double precision not null
);
create table rental_store
(
    store_id      serial
        constraint store_id_pk
            primary key,
    name_of_store varchar(50) not null,
    location      varchar(50) not null,
    email         varchar(32) not null
);
create table customer
(
    customer_id   serial
        constraint customer_id_pk
            primary key,
    first_name    varchar(50) not null,
    last_name     varchar(50) not null,
    date_of_birth timestamp   not null,
    email         varchar(50) not null,
    customer_of_store integer not null,
    constraint fk_rental_store_id
        foreign key (customer_of_store) references rental_store(store_id)
);

create table rented_movies(
    movie_id integer not null,
    customer_id integer not null,
    constraint fk_movie_id
        foreign key (movie_id) references movie(movie_id),
    constraint fk_customer_id
        foreign key (customer_id) references customer(customer_id)
);

