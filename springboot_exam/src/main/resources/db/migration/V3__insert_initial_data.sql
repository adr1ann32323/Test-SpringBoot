-- V3__insert_initial_data.sql
-- Insert initial test data for development and testing

-- Insert test affiliates
INSERT INTO affiliates (document, name, salary, affiliation_date, status) VALUES
('1017654321', 'Adrian Arboleda', 3500000.00, '2023-01-15', 'ACTIVE'),
('1025874632', 'Isa Pulgarin', 4200000.00, '2022-06-20', 'ACTIVE'),
('1036987456', 'Alesis Calle', 2800000.00, '2024-11-01', 'ACTIVE'),
('1045896321', 'Pepe Perez', 2000000.00, '2021-03-10', 'INACTIVE');
