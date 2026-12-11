-- CREATE TABLE.
CREATE TABLE PERSONAS (
    ID NUMBER PRIMARY KEY,
    NOMBRE VARCHAR2(100),
    CORREO VARCHAR2(150)
);

INSERT INTO PERSONAS VALUES (1, 'Juan Perez', 'juan@gmail.com');
INSERT INTO PERSONAS VALUES (2, 'Maria Lopez', 'maria@gmail.com');
INSERT INTO PERSONAS VALUES (3, 'Carlos Ruiz', 'carlos@gmail.com');
INSERT INTO PERSONAS VALUES (4, 'Ana Torres', 'ana@gmail.com');
INSERT INTO PERSONAS VALUES (5, 'Pedro Gomez', 'pedro@gmail.com');
INSERT INTO PERSONAS VALUES (6, 'Laura Castro', 'laura@gmail.com');
INSERT INTO PERSONAS VALUES (7, 'Andres Rojas', 'andres@gmail.com');
INSERT INTO PERSONAS VALUES (8, 'Diana Moreno', 'diana@gmail.com');
INSERT INTO PERSONAS VALUES (9, 'Santiago Diaz', 'santiago@gmail.com');
INSERT INTO PERSONAS VALUES (10, 'Camila Vargas', 'camila@gmail.com');

COMMIT;

-- Verificar los datos
SELECT ID, NOMBRE, CORREO FROM PERSONAS ORDER BY ID;    