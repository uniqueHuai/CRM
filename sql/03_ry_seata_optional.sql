-- Optional: initialize database ry-seata.
-- Run this file only after selecting/connecting to database "ry-seata".



-- -------------------------------- The script used when storeMode is 'db' --------------------------------
-- the table to store GlobalSession data
CREATE TABLE IF NOT EXISTS global_table
(
    xid                       VARCHAR(128) NOT NULL,
    transaction_id            BIGINT,
    status                    smallint      NOT NULL,
    application_id            VARCHAR(32),
    transaction_service_group VARCHAR(32),
    transaction_name          VARCHAR(128),
    timeout                   INT,
    begin_time                BIGINT,
    application_data          VARCHAR(2000),
    gmt_create                timestamp,
    gmt_modified              timestamp,
    PRIMARY KEY (xid)
);

-- the table to store BranchSession data
CREATE TABLE IF NOT EXISTS branch_table
(
    branch_id         BIGINT       NOT NULL,
    xid               VARCHAR(128) NOT NULL,
    transaction_id    BIGINT,
    resource_group_id VARCHAR(32),
    resource_id       VARCHAR(256),
    branch_type       VARCHAR(8),
    status            smallint,
    client_id         VARCHAR(64),
    application_data  VARCHAR(2000),
    gmt_create        timestamp(6),
    gmt_modified      timestamp(6),
    PRIMARY KEY (branch_id));

-- the table to store lock data
CREATE TABLE IF NOT EXISTS lock_table
(
    row_key        VARCHAR(128) NOT NULL,
    xid            VARCHAR(96),
    transaction_id BIGINT,
    branch_id      BIGINT       NOT NULL,
    resource_id    VARCHAR(256),
    table_name     VARCHAR(32),
    pk             VARCHAR(36),
    gmt_create     timestamp,
    gmt_modified   timestamp,
    PRIMARY KEY (row_key));

-- for AT mode you must to init this sql for you business database. the seata server not need it.
CREATE TABLE IF NOT EXISTS undo_log
(
    branch_id     bigint   NOT NULL,
    xid           VARCHAR(100) NOT NULL,
    context       VARCHAR(128) NOT NULL,
    rollback_info bytea     NOT NULL,
    log_status    integer      NOT NULL,
    log_created   timestamp(6)  NOT NULL,
    log_modified  timestamp(6)  NOT NULL,
  CONSTRAINT ux_undo_log UNIQUE (xid, branch_id)
);


