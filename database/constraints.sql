-- DEL B: Uppgift 4

-- add NOT NULL constraint to pet.name
alter table pet
    modify name varchar(255) not null;


-- add UNIQUE constraint to owner.phone
alter table owner
    add constraint unique_owner_phone unique (phone);


-- add CHECK constraint to visit.fee
alter table visit
    add constraint check_visit_fee check (fee >= 0);
