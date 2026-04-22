-- 第二阶段 CRM 后端 MVP 数据库结构。
-- 用法：在 ry-cloud 业务库中执行。本脚本可重复执行。

CREATE TABLE IF NOT EXISTS crm_lead (
    id BIGSERIAL PRIMARY KEY,
    lead_name VARCHAR(100),
    company_name VARCHAR(200),
    contact_name VARCHAR(100),
    mobile VARCHAR(30),
    source VARCHAR(50),
    status VARCHAR(30) NOT NULL DEFAULT 'NEW',
    owner_user_id BIGINT,
    dept_id BIGINT,
    converted_customer_id BIGINT,
    remark VARCHAR(500),
    create_by VARCHAR(64),
    create_time TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    update_by VARCHAR(64),
    update_time TIMESTAMP WITHOUT TIME ZONE
);

CREATE TABLE IF NOT EXISTS crm_customer (
    id BIGSERIAL PRIMARY KEY,
    customer_name VARCHAR(200) NOT NULL,
    customer_type VARCHAR(50),
    industry VARCHAR(100),
    region VARCHAR(100),
    source VARCHAR(50),
    level VARCHAR(30),
    status VARCHAR(30) NOT NULL DEFAULT 'POTENTIAL',
    owner_user_id BIGINT,
    dept_id BIGINT,
    last_follow_time TIMESTAMP WITHOUT TIME ZONE,
    next_follow_time TIMESTAMP WITHOUT TIME ZONE,
    pool_time TIMESTAMP WITHOUT TIME ZONE,
    remark VARCHAR(500),
    create_by VARCHAR(64),
    create_time TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    update_by VARCHAR(64),
    update_time TIMESTAMP WITHOUT TIME ZONE
);

CREATE TABLE IF NOT EXISTS crm_contact (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL,
    contact_name VARCHAR(100),
    mobile VARCHAR(30),
    position VARCHAR(100),
    department VARCHAR(100),
    decision_role VARCHAR(50),
    wechat VARCHAR(100),
    email VARCHAR(100),
    is_primary BOOLEAN DEFAULT FALSE,
    remark VARCHAR(500),
    create_by VARCHAR(64),
    create_time TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    update_by VARCHAR(64),
    update_time TIMESTAMP WITHOUT TIME ZONE
);

CREATE TABLE IF NOT EXISTS crm_follow_record (
    id BIGSERIAL PRIMARY KEY,
    target_type VARCHAR(50),
    target_id BIGINT,
    lead_id BIGINT,
    customer_id BIGINT,
    contact_id BIGINT,
    opportunity_id BIGINT,
    contract_id BIGINT,
    follow_type VARCHAR(50),
    content TEXT,
    customer_demand TEXT,
    customer_objection TEXT,
    next_action VARCHAR(500),
    next_follow_time TIMESTAMP WITHOUT TIME ZONE,
    attachment_ids VARCHAR(500),
    owner_user_id BIGINT,
    create_by VARCHAR(64),
    create_time TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    update_by VARCHAR(64),
    update_time TIMESTAMP WITHOUT TIME ZONE
);

CREATE TABLE IF NOT EXISTS crm_pool_record (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL,
    action_type VARCHAR(30) NOT NULL,
    from_owner_user_id BIGINT,
    to_owner_user_id BIGINT,
    operator_user_id BIGINT,
    remark VARCHAR(500),
    create_by VARCHAR(64),
    create_time TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS crm_customer_owner (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL,
    owner_user_id BIGINT NOT NULL,
    dept_id BIGINT,
    owner_type VARCHAR(30) NOT NULL DEFAULT 'OWNER',
    start_time TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    end_time TIMESTAMP WITHOUT TIME ZONE,
    status VARCHAR(30) NOT NULL DEFAULT 'ACTIVE',
    create_by VARCHAR(64),
    create_time TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS crm_opportunity (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL,
    contact_id BIGINT,
    opportunity_name VARCHAR(200) NOT NULL,
    expected_amount NUMERIC(18,2),
    expected_close_date DATE,
    stage VARCHAR(50) NOT NULL DEFAULT 'INITIAL_CONTACT',
    win_rate INTEGER DEFAULT 10,
    competitor VARCHAR(200),
    lost_reason VARCHAR(500),
    owner_user_id BIGINT,
    dept_id BIGINT,
    remark VARCHAR(500),
    create_by VARCHAR(64),
    create_time TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    update_by VARCHAR(64),
    update_time TIMESTAMP WITHOUT TIME ZONE
);

CREATE TABLE IF NOT EXISTS crm_opportunity_stage_log (
    id BIGSERIAL PRIMARY KEY,
    opportunity_id BIGINT NOT NULL,
    from_stage VARCHAR(50),
    to_stage VARCHAR(50) NOT NULL,
    operator_user_id BIGINT,
    remark VARCHAR(500),
    create_by VARCHAR(64),
    create_time TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS crm_contract_template (
    id BIGSERIAL PRIMARY KEY,
    template_name VARCHAR(200) NOT NULL,
    template_type VARCHAR(50),
    business_scene VARCHAR(100),
    content TEXT,
    variables_json TEXT,
    current_version INTEGER NOT NULL DEFAULT 0,
    status VARCHAR(30) NOT NULL DEFAULT 'DRAFT',
    publish_time TIMESTAMP WITHOUT TIME ZONE,
    remark VARCHAR(500),
    create_by VARCHAR(64),
    create_time TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    update_by VARCHAR(64),
    update_time TIMESTAMP WITHOUT TIME ZONE
);

CREATE TABLE IF NOT EXISTS crm_contract_tpl_ver (
    id BIGSERIAL PRIMARY KEY,
    template_id BIGINT NOT NULL,
    version_no INTEGER NOT NULL,
    content_snapshot TEXT,
    variables_snapshot TEXT,
    publish_by VARCHAR(64),
    publish_time TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    UNIQUE(template_id, version_no)
);

CREATE TABLE IF NOT EXISTS crm_contract (
    id BIGSERIAL PRIMARY KEY,
    contract_no VARCHAR(64),
    customer_id BIGINT NOT NULL,
    opportunity_id BIGINT,
    contract_name VARCHAR(200) NOT NULL,
    contract_amount NUMERIC(18,2),
    sign_date DATE,
    start_date DATE,
    end_date DATE,
    owner_user_id BIGINT,
    dept_id BIGINT,
    template_id BIGINT,
    template_version_id BIGINT,
    content_snapshot TEXT,
    status VARCHAR(30) NOT NULL DEFAULT 'DRAFT',
    remark VARCHAR(500),
    create_by VARCHAR(64),
    create_time TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    update_by VARCHAR(64),
    update_time TIMESTAMP WITHOUT TIME ZONE
);

CREATE TABLE IF NOT EXISTS crm_contract_file (
    id BIGSERIAL PRIMARY KEY,
    contract_id BIGINT NOT NULL,
    file_id BIGINT,
    file_type VARCHAR(50),
    file_name VARCHAR(255),
    upload_by VARCHAR(64),
    upload_time TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS crm_receivable (
    id BIGSERIAL PRIMARY KEY,
    contract_id BIGINT NOT NULL,
    customer_id BIGINT NOT NULL,
    receivable_no VARCHAR(64),
    receivable_amount NUMERIC(18,2) NOT NULL,
    received_amount NUMERIC(18,2) NOT NULL DEFAULT 0,
    receivable_date DATE,
    status VARCHAR(30) NOT NULL DEFAULT 'WAITING',
    remark VARCHAR(500),
    create_by VARCHAR(64),
    create_time TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    update_by VARCHAR(64),
    update_time TIMESTAMP WITHOUT TIME ZONE
);

CREATE TABLE IF NOT EXISTS crm_receipt (
    id BIGSERIAL PRIMARY KEY,
    receipt_no VARCHAR(64),
    customer_id BIGINT NOT NULL,
    contract_id BIGINT NOT NULL,
    receivable_id BIGINT NOT NULL,
    receipt_amount NUMERIC(18,2) NOT NULL,
    receipt_date DATE,
    payment_method VARCHAR(50),
    remark VARCHAR(500),
    create_by VARCHAR(64),
    create_time TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_crm_lead_owner ON crm_lead(owner_user_id);
CREATE INDEX IF NOT EXISTS idx_crm_lead_status ON crm_lead(status);
CREATE INDEX IF NOT EXISTS idx_crm_customer_owner ON crm_customer(owner_user_id);
CREATE INDEX IF NOT EXISTS idx_crm_customer_status ON crm_customer(status);
CREATE INDEX IF NOT EXISTS idx_crm_contact_customer ON crm_contact(customer_id);
CREATE INDEX IF NOT EXISTS idx_crm_follow_customer ON crm_follow_record(customer_id);
CREATE INDEX IF NOT EXISTS idx_crm_follow_owner ON crm_follow_record(owner_user_id);
CREATE INDEX IF NOT EXISTS idx_crm_pool_customer ON crm_pool_record(customer_id);
CREATE INDEX IF NOT EXISTS idx_crm_opportunity_customer ON crm_opportunity(customer_id);
CREATE INDEX IF NOT EXISTS idx_crm_opportunity_owner ON crm_opportunity(owner_user_id);
CREATE INDEX IF NOT EXISTS idx_crm_contract_customer ON crm_contract(customer_id);
CREATE INDEX IF NOT EXISTS idx_crm_contract_owner ON crm_contract(owner_user_id);
CREATE INDEX IF NOT EXISTS idx_crm_receivable_contract ON crm_receivable(contract_id);
CREATE INDEX IF NOT EXISTS idx_crm_receipt_contract ON crm_receipt(contract_id);
