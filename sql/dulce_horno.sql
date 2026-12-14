DROP DATABASE IF EXISTS dulce_horno;
CREATE DATABASE dulce_horno;
USE dulce_horno;

CREATE TABLE cliente (
    rut      VARCHAR(10) PRIMARY KEY,
    nombre   VARCHAR(60) NOT NULL,
    telefono VARCHAR(9)  NOT NULL
);

CREATE TABLE pedido (
    codigo      VARCHAR(8)  PRIMARY KEY,
    tipo        VARCHAR(10) NOT NULL,
    sabor       VARCHAR(15) NOT NULL,
    dedicatoria VARCHAR(40) NOT NULL,
    estado      VARCHAR(15) NOT NULL,
    rut_cliente VARCHAR(10) NOT NULL,
    porciones   INT,
    pisos       INT,
    unidades    INT,
    decoracion  VARCHAR(15),
    docenas     INT,
    terminacion VARCHAR(15),
    FOREIGN KEY (rut_cliente) REFERENCES cliente (rut)
);

INSERT INTO cliente VALUES ('15678234-3', 'Camila Rojas', '912345678');
INSERT INTO cliente VALUES ('18234567-9', 'Matias Soto', '987654321');
INSERT INTO cliente VALUES ('20111222-2', 'Valentina Perez', '955512345');

INSERT INTO pedido (codigo, tipo, sabor, dedicatoria, estado, rut_cliente, porciones, pisos)
VALUES ('TOR-0001', 'Torta', 'Chocolate', 'Feliz cumple Sofi', 'PENDIENTE', '15678234-3', 20, 1);

INSERT INTO pedido (codigo, tipo, sabor, dedicatoria, estado, rut_cliente, porciones, pisos)
VALUES ('TOR-0002', 'Torta', 'Tres leches', 'Para el abuelo', 'EN_PRODUCCION', '18234567-9', 40, 2);

INSERT INTO pedido (codigo, tipo, sabor, dedicatoria, estado, rut_cliente, unidades, decoracion)
VALUES ('CUP-0001', 'Cupcakes', 'Frutilla', 'Baby shower', 'LISTO', '15678234-3', 24, 'Personalizada');

INSERT INTO pedido (codigo, tipo, sabor, dedicatoria, estado, rut_cliente, docenas, terminacion)
VALUES ('GAL-0001', 'Galletas', 'Vainilla', 'Gracias por venir', 'PENDIENTE', '20111222-2', 3, 'Decorada');

SELECT * FROM cliente;
SELECT * FROM pedido;
