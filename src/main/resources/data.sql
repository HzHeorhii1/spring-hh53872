MERGE INTO locations (id, city, country_code, display_name, time_zone) KEY(id)
VALUES (1, 'Warsaw', 'PL', 'Warszawa, Poland', 'Europe/Warsaw');
MERGE INTO locations (id, city, country_code, display_name, time_zone) KEY(id)
VALUES (2, 'Krakow', 'PL', 'Kraków, Poland', 'Europe/Warsaw');

MERGE INTO weather_data (id, observation_date, temperature_c, humidity_percent, summary, location_id) KEY(id)
VALUES (100, DATE '2024-11-01', 12.5, 75.0, 'Cloudy with light wind', 1);
MERGE INTO weather_data (id, observation_date, temperature_c, humidity_percent, summary, location_id) KEY(id)
VALUES (101, DATE '2024-11-05', 8.3, 81.0, 'Chilly morning with drizzle', 1);
MERGE INTO weather_data (id, observation_date, temperature_c, humidity_percent, summary, location_id) KEY(id)
VALUES (102, DATE '2024-11-03', 10.1, 70.0, 'Sunny breaks through clouds', 2);
MERGE INTO weather_data (id, observation_date, temperature_c, humidity_percent, summary, location_id) KEY(id)
VALUES (103, DATE '2024-11-06', 6.8, 85.0, 'Foggy dawn clearing by noon', 2);

ALTER TABLE locations ALTER COLUMN id RESTART WITH 3;
ALTER TABLE weather_data ALTER COLUMN id RESTART WITH 104;

