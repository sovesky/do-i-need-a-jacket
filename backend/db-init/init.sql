SELECT 'CREATE DATABASE doineedajacket' WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'doineedajacket')\gexec
CREATE ROLE doineedajacket_role;
ALTER ROLE doineedajacket_role WITH LOGIN;
ALTER ROLE doineedajacket_role WITH ENCRYPTED PASSWORD '123';
GRANT ALL PRIVILEGES ON DATABASE "doineedajacket" TO "doineedajacket_role";