CREATE TABLE product(
    id int primary key,
    name varchar(50),
    price FLOAT,
    creation_datetime timestamp
);
CREATE TABLE product_category(
    id_product_category int PRIMARY KEY,
    name varchar(50),
    product_id int,
    FOREIGN KEY (id) references Product(id)

);
