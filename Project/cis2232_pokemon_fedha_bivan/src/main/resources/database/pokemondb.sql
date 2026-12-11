DROP DATABASE IF EXISTS pokemon_db;

CREATE DATABASE pokemon_db;

USE pokemon_db;

CREATE TABLE pokemon_cards
(
    id INT AUTO_INCREMENT PRIMARY KEY,

    card_name VARCHAR(100),

    card_type VARCHAR(50),

    card_hit_points INT,

    card_attack_name VARCHAR(100),

    card_attack_damage INT
);

INSERT INTO pokemon_cards
(card_name,
 card_type,
 card_hit_points,
 card_attack_name,
 card_attack_damage)

VALUES

    ('Charizard','Fire',330,'Flare Blitz',180),

    ('Arcanine','Fire',150,'Fire Fang',90),

    ('Moltres','Fire',120,'Flame Wing',80),

    ('Blastoise','Water',320,'Hydro Pump',160),

    ('Gyarados','Water',240,'Aqua Tail',120),

    ('Vaporeon','Water',130,'Water Pulse',70),

    ('Pikachu','Electric',90,'Thunderbolt',80),

    ('Raichu','Electric',140,'Thunder Punch',100),

    ('Zapdos','Electric',120,'Thunder Strike',110),

    ('Venusaur','Grass',340,'Solar Beam',170),

    ('Bulbasaur','Grass',70,'Vine Whip',40),

    ('Leafeon','Grass',130,'Leaf Blade',90),

    ('Mewtwo','Psychic',310,'Psystrike',160),

    ('Alakazam','Psychic',150,'Mind Shock',110),

    ('Gardevoir','Psychic',170,'Psychic Wave',120),

    ('Machamp','Fighting',180,'Cross Chop',130),

    ('Lucario','Fighting',170,'Aura Sphere',120),

    ('Hitmonlee','Fighting',120,'Kick Strike',90),

    ('Dragonite','Dragon',250,'Dragon Claw',150),

    ('Salamence','Dragon',230,'Sky Roar',140);