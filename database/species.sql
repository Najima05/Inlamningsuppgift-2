-- Del D: Uppgift 9 normalisera species

-- create species table
create table species
(
    species_id int primary key auto_increment,
    name varchar(50) not null unique
);


-- insert unique species from pet table
insert into species (name)
select distinct species
from pet;


-- add species_id column to pet
alter table pet
    add column species_id int;


-- update pet with the correct species_id
update pet p
    join species s on p.species = s.name
set p.species_id = s.species_id
where p.species_id is null;


-- add foreign key constraint
alter table pet
    add constraint fk_pet_species
        foreign key (species_id) references species(species_id);


-- remove old species column
alter table pet
    drop column species;


-- verify the result
select * from species;

select * from pet;
