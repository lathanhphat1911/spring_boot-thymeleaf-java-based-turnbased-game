insert into players(name, atk, def, spd)
values('Do Mixi', 10, 12, 7),
      ('Do Mixi FAKE', 10, 12, 7);

insert into inventories(name, atk_boost, def_boost, spd_boost, item_type, unique_effect)
values('Kho Ga Nigi', 6, 11, 4, 1, 'Nothing'),
      ('SDASD', 6, 11, 4, 1, 'AAA');

insert into player_owned(inventories_id, players_id)
values(1, 1), (2, 2), (2,1), (1,1);