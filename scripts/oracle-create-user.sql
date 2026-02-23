-- Script para crear el usuario hogwarts en Oracle Database
-- Ejecutar como system o sys (conectar a FREEPDB1 si usas Pluggable Database)
--
-- Docker: docker exec -it oracle-xe sqlplus system/OraclePassword123@//localhost:1521/FREEPDB1
-- O: sqlplus system/password@//localhost:1521/FREEPDB1

-- Si usas Pluggable Database (Oracle 21c/23c Free), conectar al PDB:
ALTER SESSION SET CONTAINER = FREEPDB1;

-- Crear usuario hogwarts
CREATE USER hogwarts IDENTIFIED BY hogwarts
  DEFAULT TABLESPACE USERS
  TEMPORARY TABLESPACE TEMP
  QUOTA UNLIMITED ON USERS;

-- Permisos necesarios para la aplicación
GRANT CONNECT, RESOURCE TO hogwarts;
GRANT CREATE VIEW TO hogwarts;
GRANT CREATE SEQUENCE TO hogwarts;

-- Verificar
SELECT username, account_status FROM dba_users WHERE username = 'HOGWARTS';
