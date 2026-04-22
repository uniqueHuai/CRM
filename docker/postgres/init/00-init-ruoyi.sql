SELECT 'CREATE DATABASE "ry-cloud"'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'ry-cloud')\gexec

SELECT 'CREATE DATABASE "ry-config"'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'ry-config')\gexec

\connect "ry-cloud"
\i /sql/01_ry_cloud_schema_data.sql

\connect "ry-config"
\i /sql/02_ry_config_schema_data.sql
