-- Del B: Uppgift 5

-- testa foreign key constraint
insert into pet(name, species, owner_id)
values ('Testdjur', 'Hund', 999);


-- testa check constraint
insert into visit(pet_id, visit_date, diagnosis, fee)
values (1, '2026-04-01', 'Vaccination', -100);
