-- Auto-seed sample rows if DB empty (Spring Boot runs this at startup)
INSERT INTO brands(name, country)
SELECT * FROM (SELECT 'Mazda','Japan') AS tmp
WHERE NOT EXISTS (SELECT 1 FROM brands WHERE name='Mazda') LIMIT 1;
INSERT INTO brands(name, country)
SELECT * FROM (SELECT 'BMW','Germany') AS tmp
WHERE NOT EXISTS (SELECT 1 FROM brands WHERE name='BMW') LIMIT 1;
INSERT INTO brands(name, country)
SELECT * FROM (SELECT 'Audi','Germany') AS tmp
WHERE NOT EXISTS (SELECT 1 FROM brands WHERE name='Audi') LIMIT 1;
INSERT INTO brands(name, country)
SELECT * FROM (SELECT 'Mercedes-Benz','Germany') AS tmp
WHERE NOT EXISTS (SELECT 1 FROM brands WHERE name='Mercedes-Benz') LIMIT 1;

INSERT INTO cars(model, year, mileage, price, description, imageUrl, brand_id)
SELECT '3 Hatchback', 2021, 35000, 15500.00, 'Well kept, single owner', '/images/mazda.jpg', b.id
FROM brands b WHERE b.name='Mazda' AND NOT EXISTS(SELECT 1 FROM cars WHERE model='3 Hatchback');
INSERT INTO cars(model, year, mileage, price, description, imageUrl, brand_id)
SELECT '320d', 2018, 120000, 16990.00, 'M Sport package', '/images/bmw.jpg', b.id
FROM brands b WHERE b.name='BMW' AND NOT EXISTS(SELECT 1 FROM cars WHERE model='320d');
INSERT INTO cars(model, year, mileage, price, description, imageUrl, brand_id)
SELECT 'A3 1.5 TFSI', 2020, 65000, 18990.00, 'Great condition', '/images/audi.jpg', b.id
FROM brands b WHERE b.name='Audi' AND NOT EXISTS(SELECT 1 FROM cars WHERE model='A3 1.5 TFSI');
INSERT INTO cars(model, year, mileage, price, description, imageUrl, brand_id)
SELECT 'C200', 2019, 82000, 21990.00, 'Avantgarde', '/images/mercedes.jpg', b.id
FROM brands b WHERE b.name='Mercedes-Benz' AND NOT EXISTS(SELECT 1 FROM cars WHERE model='C200');
