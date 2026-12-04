-- Del B: uppgift 6

-- start a transaction and add a new owner
start transaction;

insert into owner (name, phone)
values ('Andrew Huberman', '070-444-23-21');


-- find the new owner's id
select owner_id
from owner
where name = 'Andrew Huberman'
into @new_owner_id;


-- move Rex to the new owner
update pet
set owner_id = @new_owner_id
where pet_id = 1;


-- commit transaction to save the changes
commit;


select pet.name as pet_name, owner.name as owner_name
from pet
    join owner on pet.owner_id = owner.owner_id;