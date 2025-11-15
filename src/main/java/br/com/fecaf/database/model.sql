USE db_veiculos;

CREATE TABLE tbl_veiculo (
    id INT NOT NULL AUTO_INCREMENT,
    modelo VARCHAR(100) NOT NULL,
    marca VARCHAR(100) NOT NULL,
    ano INT NOT NULL,
    cor VARCHAR(50),
    preco DOUBLE,
    quilometragem DOUBLE,
    status VARCHAR(20),
    foto VARCHAR(1000),
    PRIMARY KEY (id)
);

INSERT INTO tbl_veiculo (modelo, marca, ano, cor, preco, quilometragem, status, foto) VALUES
('Corolla XEi', 'Toyota', 2020, 'Prata', 110000.00, 45000, 'Disponível',
'https://toyota.scene7.com/is/image/toyota/Corolla_XEI_Prata'),
('Civic Touring', 'Honda', 2019, 'Preto', 105000.00, 52000, 'Disponível',
'https://honda.scene7.com/is/image/honda/Civic_Touring_2019_Preto'),
('Onix LTZ', 'Chevrolet', 2022, 'Branco', 85000.00, 18000, 'Vendido',
'https://www.chevrolet.com.br/content/dam/chevrolet/mercosur/brazil/portuguese/index/cars/2022-onix-ltz/br-gallery/onix-ltz-branco.jpg'),
('Gol G8', 'Volkswagen', 2021, 'Vermelho', 72000.00, 25000, 'Disponível',
'https://www.vw.com.br/content/dam/vw-ngw/vw_pkw/importers/br/models/gol/colorizer/gol-vermelho-vivo.png'),
('Compass Longitude', 'Jeep', 2023, 'Cinza', 168000.00, 9000, 'Disponível',
'https://www.jeep.com.br/content/dam/jeep/compass/my23/gallery/compass-longitude-cinza.jpg'),
('HB20 Comfort', 'Hyundai', 2018, 'Azul', 65000.00, 70000, 'Vendido',
'https://www.hyundai.com.br/content/dam/hmb/vehicles/hb20/galeria/hb20-comfort-azul.jpg'),
('Toro Freedom', 'Fiat', 2021, 'Preto', 125000.00, 35000, 'Disponível',
'https://www.fiat.com.br/content/dam/fiat-brasil/vehicles/toro/freedom/galeria/toro-freedom-preta.jpg'),
('Kwid Zen', 'Renault', 2022, 'Branco', 59000.00, 12000, 'Disponível',
'https://www.renault.com.br/content/dam/renault/master/kwid/kwid-zen-branco.jpg'),
('EcoSport Titanium', 'Ford', 2019, 'Prata', 98000.00, 48000, 'Vendido',
'https://www.ford.com.br/content/dam/Ford/website-assets/latam/br/nameplate/ecosport/2019/colorizer/EcoSport_Titanium_Prata.png');

select  *  from tbl_veiculo;
