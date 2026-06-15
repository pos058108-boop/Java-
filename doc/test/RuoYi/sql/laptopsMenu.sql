-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, url, menu_type, visible, perms, icon, create_by, create_time, update_by, update_time, remark)
values('笔记本电脑', '3', '1', '/system/laptops', 'C', '0', 'system:laptops:view', '#', 'admin', sysdate(), '', null, '笔记本电脑菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, url, menu_type, visible, perms, icon, create_by, create_time, update_by, update_time, remark)
values('笔记本电脑查询', @parentId, '1',  '#',  'F', '0', 'system:laptops:list',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, url, menu_type, visible, perms, icon, create_by, create_time, update_by, update_time, remark)
values('笔记本电脑新增', @parentId, '2',  '#',  'F', '0', 'system:laptops:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, url, menu_type, visible, perms, icon, create_by, create_time, update_by, update_time, remark)
values('笔记本电脑修改', @parentId, '3',  '#',  'F', '0', 'system:laptops:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, url, menu_type, visible, perms, icon, create_by, create_time, update_by, update_time, remark)
values('笔记本电脑删除', @parentId, '4',  '#',  'F', '0', 'system:laptops:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, url, menu_type, visible, perms, icon, create_by, create_time, update_by, update_time, remark)
values('笔记本电脑导出', @parentId, '5',  '#',  'F', '0', 'system:laptops:export',       '#', 'admin', sysdate(), '', null, '');
