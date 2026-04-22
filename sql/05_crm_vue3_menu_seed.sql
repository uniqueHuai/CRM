-- 第四阶段 Vue3 CRM 菜单和按钮权限初始化。
-- 用法：在 ry-cloud 业务库中执行。本脚本可重复执行。

INSERT INTO sys_menu (
    menu_id, menu_name, parent_id, order_num, path, component, query, route_name,
    is_frame, is_cache, menu_type, visible, status, perms, icon,
    create_by, create_time, update_by, update_time, remark
) VALUES
(3000, 'CRM', 0, 5, 'crm', 'Layout', '', 'Crm', 1, 0, 'M', '0', '0', '', 'OfficeBuilding', 'admin', now(), '', null, 'Vue3 CRM目录'),
(3001, 'CRM工作台', 3000, 1, 'workbench', 'crm/workbench/index', '', 'CrmWorkbench', 1, 0, 'C', '0', '0', 'crm:workbench:view', 'DataAnalysis', 'admin', now(), '', null, 'CRM工作台'),
(3002, '线索管理', 3000, 2, 'leads', 'crm/leads/index', '', 'CrmLeads', 1, 0, 'C', '0', '0', 'crm:lead:list', 'Tickets', 'admin', now(), '', null, '线索管理'),
(3003, '客户管理', 3000, 3, 'customers', 'crm/customers/index', '', 'CrmCustomers', 1, 0, 'C', '0', '0', 'crm:customer:list', 'OfficeBuilding', 'admin', now(), '', null, '客户管理'),
(3004, '商机管理', 3000, 4, 'opportunities', 'crm/opportunities/index', '', 'CrmOpportunities', 1, 0, 'C', '0', '0', 'crm:opportunity:list', 'Aim', 'admin', now(), '', null, '商机管理'),
(3005, '合同模板', 3000, 5, 'contract-templates', 'crm/contract-templates/index', '', 'CrmContractTemplates', 1, 0, 'C', '0', '0', 'crm:contractTemplate:list', 'Document', 'admin', now(), '', null, '合同模板'),
(3006, '合同管理', 3000, 6, 'contracts', 'crm/contracts/index', '', 'CrmContracts', 1, 0, 'C', '0', '0', 'crm:contract:list', 'Notebook', 'admin', now(), '', null, '合同管理'),
(3007, '应收回款', 3000, 7, 'receivables', 'crm/receivables/index', '', 'CrmReceivables', 1, 0, 'C', '0', '0', 'crm:receivable:list', 'Wallet', 'admin', now(), '', null, '应收和回款'),
(3008, '客户公海', 3000, 8, 'customer-pool', 'crm/customer-pool/index', '', 'CrmCustomerPool', 1, 0, 'C', '0', '0', 'crm:customer:pool', 'Promotion', 'admin', now(), '', null, '客户公海')
ON CONFLICT (menu_id) DO UPDATE SET
    menu_name = EXCLUDED.menu_name,
    parent_id = EXCLUDED.parent_id,
    order_num = EXCLUDED.order_num,
    path = EXCLUDED.path,
    component = EXCLUDED.component,
    route_name = EXCLUDED.route_name,
    perms = EXCLUDED.perms,
    icon = EXCLUDED.icon,
    update_by = 'admin',
    update_time = now(),
    remark = EXCLUDED.remark;

INSERT INTO sys_menu (
    menu_id, menu_name, parent_id, order_num, path, component, query, route_name,
    is_frame, is_cache, menu_type, visible, status, perms, icon,
    create_by, create_time, update_by, update_time, remark
) VALUES
(3101, '线索新增', 3002, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:lead:add', '#', 'admin', now(), '', null, ''),
(3102, '线索编辑', 3002, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:lead:edit', '#', 'admin', now(), '', null, ''),
(3103, '线索分配', 3002, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:lead:assign', '#', 'admin', now(), '', null, ''),
(3104, '线索转客户', 3002, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:lead:convert', '#', 'admin', now(), '', null, ''),
(3105, '线索详情', 3002, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:lead:query', '#', 'admin', now(), '', null, ''),
(3111, '客户新增', 3003, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:customer:add', '#', 'admin', now(), '', null, ''),
(3112, '客户编辑', 3003, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:customer:edit', '#', 'admin', now(), '', null, ''),
(3113, '客户分配', 3003, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:customer:assign', '#', 'admin', now(), '', null, ''),
(3114, '客户释放', 3003, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:customer:release', '#', 'admin', now(), '', null, ''),
(3115, '客户领取', 3008, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:customer:claim', '#', 'admin', now(), '', null, ''),
(3116, '客户详情', 3003, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:customer:query', '#', 'admin', now(), '', null, ''),
(3117, '联系人列表', 3003, 6, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:contact:list', '#', 'admin', now(), '', null, ''),
(3118, '联系人新增', 3003, 7, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:contact:add', '#', 'admin', now(), '', null, ''),
(3119, '联系人编辑', 3003, 8, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:contact:edit', '#', 'admin', now(), '', null, ''),
(3120, '跟进列表', 3003, 9, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:follow:list', '#', 'admin', now(), '', null, ''),
(3126, '跟进新增', 3003, 10, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:follow:add', '#', 'admin', now(), '', null, ''),
(3121, '商机新增', 3004, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:opportunity:add', '#', 'admin', now(), '', null, ''),
(3122, '商机编辑', 3004, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:opportunity:edit', '#', 'admin', now(), '', null, ''),
(3123, '阶段推进', 3004, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:opportunity:stage', '#', 'admin', now(), '', null, ''),
(3124, '赢单', 3004, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:opportunity:won', '#', 'admin', now(), '', null, ''),
(3125, '输单', 3004, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:opportunity:lost', '#', 'admin', now(), '', null, ''),
(3127, '商机详情', 3004, 6, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:opportunity:query', '#', 'admin', now(), '', null, ''),
(3131, '模板新增', 3005, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:contractTemplate:add', '#', 'admin', now(), '', null, ''),
(3132, '模板编辑', 3005, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:contractTemplate:edit', '#', 'admin', now(), '', null, ''),
(3133, '模板发布', 3005, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:contractTemplate:publish', '#', 'admin', now(), '', null, ''),
(3134, '模板详情', 3005, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:contractTemplate:query', '#', 'admin', now(), '', null, ''),
(3141, '合同新增', 3006, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:contract:add', '#', 'admin', now(), '', null, ''),
(3142, '合同编辑', 3006, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:contract:edit', '#', 'admin', now(), '', null, ''),
(3143, '合同审批', 3006, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:contract:approve', '#', 'admin', now(), '', null, ''),
(3144, '合同签约', 3006, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:contract:sign', '#', 'admin', now(), '', null, ''),
(3145, '合同附件', 3006, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:contract:file', '#', 'admin', now(), '', null, ''),
(3146, '合同详情', 3006, 6, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:contract:query', '#', 'admin', now(), '', null, ''),
(3151, '应收新增', 3007, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:receivable:add', '#', 'admin', now(), '', null, ''),
(3152, '应收编辑', 3007, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:receivable:edit', '#', 'admin', now(), '', null, ''),
(3153, '回款登记', 3007, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:receipt:add', '#', 'admin', now(), '', null, ''),
(3154, '回款列表', 3007, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'crm:receipt:list', '#', 'admin', now(), '', null, '')
ON CONFLICT (menu_id) DO UPDATE SET
    menu_name = EXCLUDED.menu_name,
    parent_id = EXCLUDED.parent_id,
    order_num = EXCLUDED.order_num,
    perms = EXCLUDED.perms,
    update_by = 'admin',
    update_time = now();

INSERT INTO sys_role_menu(role_id, menu_id)
SELECT 2, menu_id
FROM sys_menu
WHERE menu_id BETWEEN 3000 AND 3154
ON CONFLICT (role_id, menu_id) DO NOTHING;

SELECT setval(pg_get_serial_sequence('sys_menu', 'menu_id'), GREATEST((SELECT MAX(menu_id) FROM sys_menu), 3154), true);
