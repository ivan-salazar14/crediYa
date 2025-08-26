create table users (
    id serial primary key,
    name varchar(100) not null,
    email varchar(100) not null unique,
    datebirth date not null,
    phone varchar(15) not null,
    address varchar(255) not null,
    salary_base bigint not null
);
