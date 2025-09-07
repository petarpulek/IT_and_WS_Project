-- MySQL schema & sample data for ITWS Car Catalog
DROP TABLE IF EXISTS cars;
DROP TABLE IF EXISTS brands;

CREATE TABLE brands (
  id BIGINT NOT NULL AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL UNIQUE,
  country VARCHAR(100),
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE cars (
  id BIGINT NOT NULL AUTO_INCREMENT,
  model VARCHAR(120) NOT NULL,
  year INT NOT NULL,
  mileage INT NOT NULL,
  price DOUBLE NOT NULL,
  description VARCHAR(500),
  imageUrl VARCHAR(255),
  brand_id BIGINT NOT NULL,
  PRIMARY KEY (id),
  KEY idx_brand (brand_id),
  CONSTRAINT fk_brand FOREIGN KEY (brand_id) REFERENCES brands(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO brands(name, country) VALUES
('Mazda', 'Japan'),
('BMW', 'Germany'),
('Audi', 'Germany'),
('Mercedes-Benz', 'Germany');

INSERT INTO cars(model, year, mileage, price, description, imageUrl, brand_id) VALUES
('3 Hatchback', 2021, 25000, 60000.00, 'Single owner, serviced yearly', '/images/mazda.jpg', 1), 
('320d',        2019, 40990, 99000.00, 'M Sport package',         '/images/bmw.jpg', 2), 
('A3 2.0 TFSI', 2020, 34990, 50000.00, 'Great condition',          '/images/audi.jpg', 3), 
('E450',        2025, 80000, 5000.00, 'AMG Line',               '/images/mercedes.jpg', 4);
