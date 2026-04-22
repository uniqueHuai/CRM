-- Create required PostgreSQL databases.
--
-- Run this in the default database, usually "postgres".
-- Some GUI tools wrap scripts in a transaction. PostgreSQL does not allow
-- CREATE DATABASE inside a transaction. If that happens, create these
-- databases from the GUI, or execute each CREATE DATABASE statement alone
-- with autocommit enabled.

CREATE DATABASE "ry-cloud";
CREATE DATABASE "ry-config";

-- Optional. Only needed when Seata is enabled.
-- CREATE DATABASE "ry-seata";
