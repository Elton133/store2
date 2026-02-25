create table profiles
(
    id             bigint                 not null
        primary key,
    bio            varchar(233)           not null,
    phone_number   bigint                 not null,
    date_of_birth  DATE                   not null,
    loyalty_points INT UNSIGNED default 0 not null,
    constraint profiles_users_id_fk
        foreign key (id) references users (id)
);

