create database libreriaJAGGbd2903170;
use libreriaJAGGbd2903170;

CREATE TABLE tbl_clientes (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    identificacion VARCHAR(11) NOT NULL,
    nombres VARCHAR(25) NOT NULL,
    apellidos VARCHAR(25) NOT NULL,
    telefono VARCHAR(12) NOT NULL,
    direccion VARCHAR(100) NOT NULL,
    correo_electronico VARCHAR(100) NOT NULL,
    estado VARCHAR(10) NOT NULL DEFAULT 'ACTIVO'
);

CREATE TABLE tbl_categorias (
    id_categoria INT AUTO_INCREMENT NOT NULL PRIMARY KEY,
    categoria VARCHAR(40) NOT NULL,
    estado VARCHAR(10) NOT NULL DEFAULT 'ACTIVO'
);

CREATE TABLE tbl_libros (
    isbn INT PRIMARY KEY AUTO_INCREMENT,
    titulo VARCHAR(125) NOT NULL,
    fecha_pub DATE NOT NULL,
    id_categoria INT,
    FOREIGN KEY (id_categoria) REFERENCES tbl_categorias (id_categoria),
    precio INT NOT NULL, 
    portada TEXT,
    cantidad_stock INT NOT NULL CHECK (cantidad_stock >= 0),
    estado VARCHAR(10) NOT NULL DEFAULT 'ACTIVO'
);


CREATE TABLE tbl_pedido_clientes (
    id_pedido INT AUTO_INCREMENT PRIMARY KEY,
    nro_pedido INT NOT NULL,
    idcliente INT NOT NULL,
    ISBN INT NOT NULL,
    fecha_pedido DATE NOT NULL,
    cantidad INT NOT NULL DEFAULT 1,
    sub_total INT NOT NULL,
    estado VARCHAR(10) NOT NULL DEFAULT 'ACTIVO',
    FOREIGN KEY (idcliente) REFERENCES tbl_clientes (id_cliente),
    FOREIGN KEY (ISBN) REFERENCES tbl_libros (isbn)
);

CREATE TABLE tbl_autores (
    id_autor INT AUTO_INCREMENT PRIMARY KEY,
    nombres VARCHAR(25) NOT NULL,
    apellidos VARCHAR(25) NOT NULL,
    estado VARCHAR(10) NOT NULL DEFAULT 'ACTIVO'
);

CREATE TABLE tbl_libro_por_autor (
    id_autor INT NOT NULL,
    isbn INT NOT NULL,
    estado VARCHAR(10) NOT NULL DEFAULT 'ACTIVO',
    PRIMARY KEY (id_autor, isbn),
    FOREIGN KEY (id_autor) REFERENCES tbl_autores(id_autor),
    FOREIGN KEY (isbn) REFERENCES tbl_libros(isbn)
);

insert into tbl_categorias(id_categoria,categoria,estado)
values("1","romance","ACTIVO"),
("2","accion y aventuras","ACTIVO"),
("3","ficcion moderna","ACTIVO"),
("4","suspenso","ACTIVO"),
("5","narrativa","ACTIVO"),
("6","novela","ACTIVO"),
("7","terror","ACTIVO");


INSERT INTO tbl_autores (nombres, apellidos, estado) VALUES
('Marc', 'Cerasini', 'ACTIVO'),
('Julio', 'Verne', 'ACTIVO'),
('Edgar Allan', 'Poe', 'ACTIVO'),
('Mary Wollstonecraft', 'Shelley', 'ACTIVO'),
('Ben', 'Mezrich', 'ACTIVO'),
('Bram', 'Stoker', 'ACTIVO'),
('Bruno', 'Nievas', 'ACTIVO'),
('César', 'García Muñoz', 'ACTIVO'),
('Armando', 'Rodera', 'ACTIVO'),
('Jane', 'Austen', 'ACTIVO'),
('Emily', 'Bronte', 'ACTIVO'),
('Alejandro', 'Dumas', 'ACTIVO'),
('Gabriel García', 'Márquez', 'ACTIVO'),
('Nikos', 'Kazantzakis', 'ACTIVO'),
('Raymond', 'Carver', 'ACTIVO'),
('Umberto', 'Eco', 'ACTIVO');


INSERT INTO tbl_libros (isbn, titulo, fecha_pub, id_categoria, precio, portada, cantidad_stock, estado) VALUES
(3725, 'Operation Hell Gate', '2005-09-27', 2, 48000, NULL, 10, 'ACTIVO'),
(3281, 'Miguel Strogoff', '2001-12-10', 2, 25000, NULL, 15, 'ACTIVO'),
(4683, 'El Gato Negro', '1997-10-12', 7, 44000, NULL, 5, 'ACTIVO'),
(4986, 'Frankenstein', '1990-03-01', 7, 55500, NULL, 8, 'ACTIVO'),
(3852, 'Sexo en la Luna', '2011-06-01', 3, 29500, NULL, 20, 'ACTIVO'),
(4159, 'Drácula', '1999-04-10', 7, 46800, NULL, 7, 'ACTIVO'),
(4287, 'Realidad Aumentada', '2001-03-13', 4, 35200, NULL, 18, 'ACTIVO'),
(4428, 'Juicio Final, Sangre en el Cielo', '2009-05-30', 4, 40000, NULL, 10, 'ACTIVO'),
(4660, 'El Enigma de los Vencidos', '2000-11-25', 4, 38500, NULL, 7, 'ACTIVO'),
(5784, 'Orgullo y Prejuicio', '2003-09-25', 1, 36100, NULL, 9, 'ACTIVO'),
(6039, 'Cumbres Borrascosas', '1998-11-25', 1, 56000, NULL, 6, 'ACTIVO'),
(6182, 'La Dama de las Camelias', '1995-07-28', 1, 57600, NULL, 8, 'ACTIVO'),
(7297, '100 Años de Soledad', '1990-04-27', 5, 39500, NULL, 25, 'ACTIVO'),
(2875, 'Cathedral', '2004-08-15', 5, 25700, NULL, 10, 'ACTIVO'),
(8807, 'El Nombre de la Rosa', '2011-05-24', 6, 68000, NULL, 5, 'ACTIVO'),
(2437, 'Crónica de una Muerte Anunciada', '2016-07-15', 5, 48000, NULL, 8, 'ACTIVO'),
(1280, 'Zorba, el Griego', '2010-11-25', 5, 38500, NULL, 14, 'ACTIVO');

INSERT INTO tbl_libro_por_autor (id_autor, isbn, estado) VALUES
(1, 3725, 'ACTIVO'),
(2, 3281, 'ACTIVO'),
(3, 4683, 'ACTIVO'),
(4, 4986, 'ACTIVO'),
(5, 3852, 'ACTIVO'),
(6, 4159, 'ACTIVO'),
(7, 4287, 'ACTIVO'),
(8, 4428, 'ACTIVO'),
(9, 4660, 'ACTIVO'),
(10, 5784, 'ACTIVO'),
(11, 6039, 'ACTIVO'),
(12, 6182, 'ACTIVO'),
(13, 7297, 'ACTIVO'),
(14, 1280, 'ACTIVO'),
(15, 2875, 'ACTIVO'), 
(16, 8807, 'ACTIVO'),
(13, 2437, 'ACTIVO');

INSERT INTO tbl_pedido_clientes (nro_pedido, idcliente, ISBN, fecha_pedido, cantidad, sub_total, estado)
VALUES 
(1001, 1, 1280, '2024-12-01', 2, 30000, 'ACTIVO'),
(1002, 2, 2437, '2024-12-02', 1, 15000, 'ACTIVO'),
(1003, 3, 2875, '2024-12-03', 3, 45000, 'INACTIVO'),
(1004, 4, 3281, '2024-12-04', 1, 15000, 'ACTIVO');


SELECT * FROM tbl_clientes