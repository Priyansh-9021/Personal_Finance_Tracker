create table user
(
    id        bigint auto_increment
        primary key,
    email     varchar(255) not null,
    password  varchar(255) not null,
    first_name varchar(255) not null,
    last_name  varchar(255) not null
);

create table category
(
    id     bigint auto_increment
        primary key,
    name   varchar(255)               not null,
    type   varchar(255) not null,
    user_id bigint                     not null,
    constraint category_user_id_fk
        foreign key (user_id) references user (id)
);

create table transaction
(
    id          bigint auto_increment
        primary key,
    amount      decimal(10, 2)             not null,
    description varchar(255)               not null,
    date        date                       not null,
    type        varchar(255) not null,
    category_id  bigint                     not null,
    user_id      bigint                     not null,
    constraint transaction_category_id_fk
        foreign key (category_id) references category (id),
    constraint transaction_user_id_fk
        foreign key (user_id) references user (id)
);
