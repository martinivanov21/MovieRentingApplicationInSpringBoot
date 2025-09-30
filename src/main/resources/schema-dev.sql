drop table if exists RENTAL_STORE cascade;
create table RENTAL_STORE
(
    STORE_ID   INTEGER auto_increment,
    NAME_OF_STORE CHARACTER VARYING(50) not null,
    LOCATION   CHARACTER VARYING(50) not null,
    EMAIL      CHARACTER VARYING(50) not null,
    constraint RENTAL_STORE_ID_PK
        primary key (STORE_ID)
);


drop table if exists MOVIE cascade ;
create table MOVIE
(
    MOVIE_ID INTEGER auto_increment,
    TITLE VARCHAR(50) not null,
    GENRE VARCHAR(50) not null,
    RELEASE_DATE DATE not null,
    LANGUAGE VARCHAR(50) not null,
    PRICE DOUBLE not null,
    constraint MOVIES_PK
        primary key (MOVIE_ID)
);

drop table if exists CUSTOMER cascade;
create table CUSTOMER
(
    CUSTOMER_ID INTEGER auto_increment,
    FIRST_NAME VARCHAR(60) not null,
    LAST_NAME VARCHAR(60) not null,
    DATE_OF_BIRTH DATE not null,
    EMAIL VARCHAR(60) not null,
    CUSTOMER_OF_STORE INTEGER not null,
    constraint CUSTOMER_PK
        primary key (CUSTOMER_ID),
    constraint FK_STORE_ID
        foreign key (CUSTOMER_OF_STORE) references RENTAL_STORE(STORE_ID)
);

drop table if exists RENTED_MOVIES cascade;
create table RENTED_MOVIES
(
    MOVIE_ID     INTEGER not null,
    CUSTOMER_ID  INTEGER not null,
    constraint FK_MOVIE_ID
        foreign key  (MOVIE_ID) references MOVIE(MOVIE_ID),
    constraint FK_CUSTOMER_ID
        foreign key (CUSTOMER_ID) references CUSTOMER(CUSTOMER_ID)
);

