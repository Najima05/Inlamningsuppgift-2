-- Del A: Uppgift 2-3


drop database if exists vetclinic;

create database vetclinic;

use vetclinic;


-- create owner table
create table owner
(
    owner_id int primary key auto_increment,
    name     varchar(255),
    phone    varchar(20)
);


-- create pet table
create table pet
(
    pet_id   int primary key auto_increment,
    name     varchar(255),
    species  varchar(50),
    owner_id int,
    foreign key (owner_id) references owner(owner_id)
);


-- create visit table
create table visit
(
    visit_id   int primary key auto_increment,
    pet_id     int,
    visit_date date,
    diagnosis  varchar(255),
    fee        decimal(10, 2),
    foreign key (pet_id) references pet(pet_id)
);


-- insert owners
insert into owner(name, phone)
values ('Anna Berg', '070-111 11 11'),
       ('Erik Holm', '070-222 22 22'),
       ('Sara Lind', '070-333 33 33');


-- insert pets
insert into pet(name, species, owner_id)
values ('Rex', 'Hund',
        (select owner_id from owner where name = 'Anna Berg')),
       ('Misse', 'Katt',
        (select owner_id from owner where name = 'Anna Berg')),
       ('Bella', 'Hund',
        (select owner_id from owner where name = 'Erik Holm')),
       ('Pelle', 'Kanin',
        (select owner_id from owner where name = 'Sara Lind'));


-- insert visits
insert into visit(pet_id, visit_date, diagnosis, fee)
values ((select pet_id from pet where name = 'Rex'),
        '2026-01-10', 'Vaccination', 450),
       ((select pet_id from pet where name = 'Rex'),
        '2026-03-02', 'Klokklippning', 150),
       ((select pet_id from pet where name = 'Misse'),
        '2026-02-14', 'Öroninflammation', 600),
       ((select pet_id from pet where name = 'Bella'),
        '2026-01-20', 'Hälta', 800),
       ((select pet_id from pet where name = 'Bella'),
        '2026-04-05', 'Kontroll', 300),
       ((select pet_id from pet where name = 'Pelle'),
        '2026-02-28', 'Tandkontroll', 350);


-- insert yourself as an owner
insert into owner(name, phone)
values ('Najima', '0761534447');


-- insert your cat
insert into pet(name, species, owner_id)
values ('Meiza', 'Katt',
        (select owner_id from owner where name = 'Najima'));


-- show all owners
select * from owner;


-- show all pets
select * from pet;


-- show all visits
select * from visit;


-- count rows in each table
select count(*) as total_owners from owner;

select count(*) as total_pets from pet;

select count(*) as total_visits from visit;
