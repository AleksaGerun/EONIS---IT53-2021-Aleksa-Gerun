INSERT INTO users (id, email, password, username, role) VALUES
(1, 'admin@fightshop.com', '$2a$10$ANdbx/KXHKmRL5nkvx4y.eqGR3oalFE4UqdwAIGx3gpzwxhwBTpbu', 'admin', 'ADMIN'),
(2, 'mirko.filipovic@gmail.com', '$2a$10$EblZqNptyYvcLm/CwDCuVeNf4S2k9wGP4X.t4y7M2B94D6.t1gK3e', 'cro_cop', 'USER'),
(3, 'aleksandar.rakic@gmail.com', '$2a$10$EblZqNptyYvcLm/CwDCuVeNf4S2k9wGP4X.t4y7M2B94D6.t1gK3e', 'rakic_ufc', 'USER'),
(4, 'stipe.miocic@gmail.com', '$2a$10$EblZqNptyYvcLm/CwDCuVeNf4S2k9wGP4X.t4y7M2B94D6.t1gK3e', 'stipe_mma', 'USER'),
(5, 'antonio.plazibat@gmail.com', '$2a$10$EblZqNptyYvcLm/CwDCuVeNf4S2k9wGP4X.t4y7M2B94D6.t1gK3e', 'plazibat_glory', 'USER'),
(6, 'bojan.velickovic@gmail.com', '$2a$10$EblZqNptyYvcLm/CwDCuVeNf4S2k9wGP4X.t4y7M2B94D6.t1gK3e', 'bojan_mma', 'USER'),
(7, 'darko.stosic@gmail.com', '$2a$10$EblZqNptyYvcLm/CwDCuVeNf4S2k9wGP4X.t4y7M2B94D6.t1gK3e', 'darko_stosic', 'USER'),
(8, 'milos.cvjeticanin@gmail.com', '$2a$10$EblZqNptyYvcLm/CwDCuVeNf4S2k9wGP4X.t4y7M2B94D6.t1gK3e', 'cvjeticanin_glory', 'USER'),
(9, 'uros.medic@gmail.com', '$2a$10$EblZqNptyYvcLm/CwDCuVeNf4S2k9wGP4X.t4y7M2B94D6.t1gK3e', 'uros_medic', 'USER'),
(10, 'vaso.bakocevic@gmail.com', '$2a$10$EblZqNptyYvcLm/CwDCuVeNf4S2k9wGP4X.t4y7M2B94D6.t1gK3e', 'vaso_psycho', 'USER'),
(11, 'aleksa@fightshop.com', '$2a$10$JoMYB9.nVOexF4ds.YNx4OuGNF6ssvMh35N42eOkGa7ZTbwSaJwr.', 'aleksa', 'USER');
SELECT setval(pg_get_serial_sequence('users', 'id'), max(id)) FROM users;

INSERT INTO products (id, name, description, price, stock_quantity, size, weight, image_url) VALUES
(1, 'Kožne Bokserske Rukavice Pro', 'Vrhunske kožne rukavice za sparing i trening na džaku.', 9900.00, 25, NULL, '16oz', 'images/rukavice-boks.jpg'),
(2, 'MMA Rukavice Sparring Pro', 'Rukavice sa otvorenim prstima i dodatnom zaštitom za palac.', 5300.00, 15, 'L', NULL, 'images/mma-rukavice.jpg'),
(3, 'Štitnici za potkolenice Elit', 'Anatomski oblikovani štitnici sa gustom penom za maksimalnu apsorpciju.', 7000.00, 20, 'M', NULL, 'images/stitnici-potkoljenice.jpg'),
(4, 'Zubalo / Štitnik za zube Gel-Max', 'Termoplastični štitnik sa gelom za savršeno prijanjanje.', 1750.00, 50, 'Universal', NULL, 'images/guma-za-zube.jpg'),
(5, 'Bandažeri za ruke 4.5m (Par)', 'Elastični pamučni zavoji za stabilizaciju zglobova.', 1200.00, 100, '4.5m', NULL, 'images/bandazeri.jpg'),
(6, 'Teški Džak za udaranje 150cm', 'Napunjen džak od cepane kože, spreman za montažu sa lancima.', 14000.00, 8, '150cm', '50kg', 'images/dzak.jpg'),
(7, 'Fokuseri za udaranje (Par)', 'Zakrivljeni kožni fokuseri za trening brzine i preciznosti.', 4100.00, 12, NULL, NULL, 'images/fokuseri.jpg'),
(8, 'Kaciga sa zaštitom za jagodice', 'Sparing kaciga sa punom zaštitom glave i brade.', 6400.00, 10, 'L', NULL, 'images/kaciga.jpg'),
(9, 'BJJ Kimono "Warrior"', 'Izdržljiv pamučni kimono (450 GSM) sa ojačanim šavovima.', 11000.00, 14, 'A2', NULL, 'images/kimono.jpg'),
(10, 'Šorts za MMA / Kickbox', 'Lagani šorts sa elastičnim umetkom među nogama za visok domet šuta.', 3300.00, 30, 'XL', NULL, 'images/sorts.jpg');

SELECT setval(pg_get_serial_sequence('products', 'id'), max(id)) FROM products;

INSERT INTO orders (id, user_id, total_price, order_date, status) VALUES
(1, 2, 15200.00, '2026-06-10 14:30:00', 'PAID'),
(2, 3, 1750.00, '2026-06-11 09:15:00', 'PAID'),
(3, 4, 23900.00, '2026-06-12 18:45:00', 'SHIPPED'),
(4, 5, 11000.00, '2026-06-13 11:00:00', 'PENDING'),
(5, 6, 4100.00, '2026-06-14 15:20:00', 'PENDING'),
(6, 7, 19800.00, '2026-06-15 10:05:00', 'PAID'),
(7, 8, 3300.00, '2026-06-15 13:40:00', 'PENDING'),
(8, 9, 14000.00, '2026-06-16 08:00:00', 'PENDING'),
(9, 10, 1200.00, '2026-06-16 09:30:00', 'PAID'),
(10, 2, 7000.00, '2026-06-16 11:15:00', 'PENDING');

SELECT setval(pg_get_serial_sequence('orders', 'id'), max(id)) FROM orders;

INSERT INTO order_items (id, order_id, product_id, price, quantity) VALUES
(1, 1, 1, 9900.00, 1),
(2, 1, 2, 5300.00, 1),
(3, 2, 4, 1750.00, 1),
(4, 3, 1, 9900.00, 1),
(5, 3, 6, 14000.00, 1),
(6, 4, 9, 11000.00, 1),
(7, 5, 7, 4100.00, 1),
(8, 6, 1, 9900.00, 2),
(9, 7, 10, 3300.00, 1),
(10, 8, 3, 7000.00, 2),
(11, 9, 5, 1200.00, 1),
(12, 10, 3, 7000.00, 1);

SELECT setval(pg_get_serial_sequence('order_items', 'id'), max(id)) FROM order_items;