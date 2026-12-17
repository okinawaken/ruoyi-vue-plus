SET NAMES utf8mb4;

-- ----------------------------
-- 自习室自动预约任务表
-- ----------------------------
CREATE TABLE `study_room_auto_reserve_task`
(
    `id`                    BIGINT       NOT NULL COMMENT '主键',
    `tenant_id`             VARCHAR(20)  NOT NULL DEFAULT '000000' COMMENT '租户编号',
    `sys_user_id`           BIGINT       NOT NULL DEFAULT 0 COMMENT '系统用户 ID',
    `sys_user_name`         VARCHAR(64)  NOT NULL DEFAULT '' COMMENT '系统用户名',
    `study_user_id`         BIGINT       NOT NULL DEFAULT 0 COMMENT '自习室用户 ID',
    `study_user_name`       VARCHAR(64)  NOT NULL DEFAULT '' COMMENT '小程序用户名称',
    `venue_id`              BIGINT       NOT NULL DEFAULT 0 COMMENT '门店 ID',
    `venue_name`            VARCHAR(128) NOT NULL DEFAULT '' COMMENT '门店名称',
    `task_json`             VARCHAR(4096) NOT NULL DEFAULT '{}' COMMENT '任务详情 JSON',
    `enable_status`         TINYINT      NOT NULL DEFAULT 0 COMMENT '是否启用：0 暂停，1 启用',
    `last_max_reserve_date` DATE         NOT NULL DEFAULT '1970-01-01' COMMENT '放号基线日期',
    `create_dept`           BIGINT       DEFAULT NULL COMMENT '创建部门',
    `create_by`             BIGINT       DEFAULT NULL COMMENT '创建者',
    `create_time`           DATETIME     DEFAULT NULL COMMENT '创建时间',
    `update_by`             BIGINT       DEFAULT NULL COMMENT '更新者',
    `update_time`           DATETIME     DEFAULT NULL COMMENT '更新时间',
    CONSTRAINT `pk_id` PRIMARY KEY (`id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT = '自动预约任务表';

-- ----------------------------
-- 自习室自动预约执行记录表
-- ----------------------------
CREATE TABLE `study_room_auto_reserve_task_record`
(
    `id`              BIGINT        NOT NULL COMMENT '主键',
    `tenant_id`       VARCHAR(20)   NOT NULL DEFAULT '000000' COMMENT '租户编号',
    `task_id`         BIGINT        NOT NULL DEFAULT 0 COMMENT '任务 ID',
    `target_date`     DATE          NOT NULL DEFAULT '1970-01-01' COMMENT '目标预约日期',
    `status`          TINYINT       NOT NULL DEFAULT 0 COMMENT '执行状态：0 跳过，1 成功，2 失败',
    `detail_json`     VARCHAR(4096) NOT NULL DEFAULT '{}' COMMENT '记录明细',
    `create_dept`     BIGINT        DEFAULT NULL COMMENT '创建部门',
    `create_by`       BIGINT        DEFAULT NULL COMMENT '创建者',
    `create_time`     DATETIME      DEFAULT NULL COMMENT '创建时间',
    `update_by`       BIGINT        DEFAULT NULL COMMENT '更新者',
    `update_time`     DATETIME      DEFAULT NULL COMMENT '更新时间',
    CONSTRAINT `pk_id` PRIMARY KEY (`id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT = '自动预约执行记录表';

-- ----------------------------
-- 自习室下单确认记录表
-- ----------------------------
CREATE TABLE `study_room_order_confirm_record`
(
    `id`              BIGINT        NOT NULL COMMENT '主键',
    `tenant_id`       VARCHAR(20)   NOT NULL DEFAULT '000000' COMMENT '租户编号',
    `sys_user_id`     BIGINT        NOT NULL DEFAULT 0 COMMENT '系统用户 ID',
    `sys_user_name`   VARCHAR(64)   NOT NULL DEFAULT '' COMMENT '系统用户名',
    `study_user_id`   BIGINT        NOT NULL DEFAULT 0 COMMENT '自习室用户 ID',
    `study_user_name` VARCHAR(64)   NOT NULL DEFAULT '' COMMENT '小程序用户名称',
    `study_nick_name` VARCHAR(64)   NOT NULL DEFAULT '' COMMENT '小程序用户昵称',
    `study_mobile`    VARCHAR(20)   NOT NULL DEFAULT '' COMMENT '小程序用户手机号',
    `package_id`      BIGINT        NOT NULL DEFAULT 0 COMMENT '套餐 ID',
    `package_type`    INT           NOT NULL DEFAULT 0 COMMENT '套餐类型编码',
    `package_name`    VARCHAR(512)  NOT NULL DEFAULT '' COMMENT '套餐名称',
    `purchase_num`    INT           NOT NULL DEFAULT 0 COMMENT '购买数量',
    `error_message`   VARCHAR(4096) NOT NULL DEFAULT '' COMMENT '失败原因',
    `status`          TINYINT       NOT NULL DEFAULT 0 COMMENT '下单状态：0 成功，1 失败',
    `create_dept`     BIGINT        DEFAULT NULL COMMENT '创建部门',
    `create_by`       BIGINT        DEFAULT NULL COMMENT '创建者',
    `create_time`     DATETIME      DEFAULT NULL COMMENT '创建时间',
    `update_by`       BIGINT        DEFAULT NULL COMMENT '更新者',
    `update_time`     DATETIME      DEFAULT NULL COMMENT '更新时间',
    CONSTRAINT `pk_id` PRIMARY KEY (`id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT = '自习室下单确认记录表';

-- ----------------------------
-- 自习室 Token 记录表
-- ----------------------------
CREATE TABLE `study_room_token_record`
(
    `id`              BIGINT        NOT NULL COMMENT '主键',
    `tenant_id`       VARCHAR(20)   NOT NULL DEFAULT '000000' COMMENT '租户编号',
    `study_user_id`   BIGINT        NOT NULL DEFAULT 0 COMMENT '自习室用户 ID',
    `study_user_name` VARCHAR(64)   NOT NULL DEFAULT '' COMMENT '小程序用户名',
    `study_nick_name` VARCHAR(64)   NOT NULL DEFAULT '' COMMENT '小程序用户昵称',
    `study_mobile`    VARCHAR(20)   NOT NULL DEFAULT '' COMMENT '小程序用户手机号',
    `study_token`     VARCHAR(1024) NOT NULL DEFAULT '' COMMENT '小程序 Token',
    `create_dept`     BIGINT        DEFAULT NULL COMMENT '创建部门',
    `create_by`       BIGINT        DEFAULT NULL COMMENT '创建者',
    `create_time`     DATETIME      DEFAULT NULL COMMENT '创建时间',
    `update_by`       BIGINT        DEFAULT NULL COMMENT '更新者',
    `update_time`     DATETIME      DEFAULT NULL COMMENT '更新时间',
    CONSTRAINT `pk_id` PRIMARY KEY (`id`),
    UNIQUE KEY `uk_tenant_id_study_user_id` (`tenant_id`, `study_user_id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT = '自习室Token记录';

-- ----------------------------
-- 自习室用户设置表
-- ----------------------------
CREATE TABLE `study_room_user_setting`
(
    `id`          BIGINT        NOT NULL COMMENT '主键',
    `tenant_id`   VARCHAR(20)   NOT NULL DEFAULT '000000' COMMENT '租户编号',
    `sys_user_id` BIGINT        NOT NULL DEFAULT 0 COMMENT '系统用户 ID',
    `study_appid` VARCHAR(64)   NOT NULL DEFAULT '' COMMENT '小程序 appid',
    `study_token` VARCHAR(1024) NOT NULL DEFAULT '' COMMENT '小程序 token',
    `config_json` VARCHAR(4096) NOT NULL DEFAULT '{}' COMMENT '配置 JSON',
    `create_dept` BIGINT        DEFAULT NULL COMMENT '创建部门',
    `create_by`   BIGINT        DEFAULT NULL COMMENT '创建者',
    `create_time` DATETIME      DEFAULT NULL COMMENT '创建时间',
    `update_by`   BIGINT        DEFAULT NULL COMMENT '更新者',
    `update_time` DATETIME      DEFAULT NULL COMMENT '更新时间',
    CONSTRAINT `pk_id` PRIMARY KEY (`id`),
    UNIQUE KEY `uk_tenant_id_sys_user_id` (`tenant_id`, `sys_user_id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT = '自习室用户设置表';

-- ----------------------------
-- 自习室套餐记录表
-- ----------------------------
CREATE TABLE `study_room_package`
(
    `id`                   BIGINT         NOT NULL COMMENT '主键',
    `tenant_id`            VARCHAR(20)    NOT NULL DEFAULT '000000' COMMENT '租户编号',
    `package_id`           BIGINT         NOT NULL DEFAULT 0 COMMENT '套餐 ID',
    `package_name`         VARCHAR(512)   NOT NULL DEFAULT '' COMMENT '套餐名称',
    `package_type`         INT            NOT NULL DEFAULT 0 COMMENT '套餐类型编码',
    `price`                DECIMAL(10, 2) NOT NULL DEFAULT 0.00 COMMENT '实际售价（元）',
    `original_price`       DECIMAL(10, 2) NOT NULL DEFAULT 0.00 COMMENT '原价（元）',
    `total_hours`          INT            NOT NULL DEFAULT 0 COMMENT '可用总小时数：小时=1、天=24、月=720；0 表示无法换算',
    `max_per_buy_num`      INT            NOT NULL DEFAULT 0 COMMENT '限购数量（最多购买份数）',
    `on_sale`              TINYINT        NOT NULL DEFAULT 0 COMMENT '是否在售：0 在售，1 不在售',
    `create_dept`          BIGINT         DEFAULT NULL COMMENT '创建部门',
    `create_by`            BIGINT         DEFAULT NULL COMMENT '创建者',
    `create_time`          DATETIME       DEFAULT NULL COMMENT '创建时间',
    `update_by`            BIGINT         DEFAULT NULL COMMENT '更新者',
    `update_time`          DATETIME       DEFAULT NULL COMMENT '更新时间',
    CONSTRAINT `pk_id` PRIMARY KEY (`id`),
    UNIQUE KEY `uk_tenant_id_package_id` (`tenant_id`, `package_id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT = '自习室套餐记录表';

-- ----------------------------
-- 自习室套餐可用门店与座位区域关联表
-- ----------------------------
CREATE TABLE `study_room_package_venue_area`
(
    `id`           BIGINT       NOT NULL COMMENT '主键',
    `tenant_id`    VARCHAR(20)  NOT NULL DEFAULT '000000' COMMENT '租户编号',
    `package_id`   BIGINT       NOT NULL DEFAULT 0 COMMENT '套餐 ID',
    `package_name` VARCHAR(512) NOT NULL DEFAULT '' COMMENT '套餐名称',
    `venue_id`     BIGINT       NOT NULL DEFAULT 0 COMMENT '门店 ID',
    `venue_name`   VARCHAR(128) NOT NULL DEFAULT '' COMMENT '门店名称',
    `area_id`      BIGINT       NOT NULL DEFAULT 0 COMMENT '座位区域 ID',
    `area_name`    VARCHAR(128) NOT NULL DEFAULT '' COMMENT '座位区域名称',
    `create_dept`  BIGINT       DEFAULT NULL COMMENT '创建部门',
    `create_by`    BIGINT       DEFAULT NULL COMMENT '创建者',
    `create_time`  DATETIME     DEFAULT NULL COMMENT '创建时间',
    `update_by`    BIGINT       DEFAULT NULL COMMENT '更新者',
    `update_time`  DATETIME     DEFAULT NULL COMMENT '更新时间',
    CONSTRAINT `pk_id` PRIMARY KEY (`id`),
    UNIQUE KEY `uk_tenant_id_package_id_venue_id_area_id` (`tenant_id`, `package_id`, `venue_id`, `area_id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT = '自习室套餐可用门店与座位区域关联表';

-- ----------------------------
-- 自习室门店库表
-- ----------------------------
CREATE TABLE `study_room_venue`
(
    `id`            BIGINT       NOT NULL COMMENT '主键',
    `tenant_id`     VARCHAR(20)  NOT NULL DEFAULT '000000' COMMENT '租户编号',
    `venue_id`      BIGINT       NOT NULL DEFAULT 0 COMMENT '门店 ID',
    `venue_name`    VARCHAR(128) NOT NULL DEFAULT '' COMMENT '门店名称',
    `venue_address` VARCHAR(512) NOT NULL DEFAULT '' COMMENT '门店地址',
    `venue_lat`     DOUBLE       NOT NULL DEFAULT 0 COMMENT '纬度',
    `venue_lng`     DOUBLE       NOT NULL DEFAULT 0 COMMENT '经度',
    `create_dept`   BIGINT       DEFAULT NULL COMMENT '创建部门',
    `create_by`     BIGINT       DEFAULT NULL COMMENT '创建者',
    `create_time`   DATETIME     DEFAULT NULL COMMENT '创建时间',
    `update_by`     BIGINT       DEFAULT NULL COMMENT '更新者',
    `update_time`   DATETIME     DEFAULT NULL COMMENT '更新时间',
    CONSTRAINT `pk_id` PRIMARY KEY (`id`),
    UNIQUE KEY `uk_tenant_id_venue_id` (`tenant_id`, `venue_id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT = '自习室门店表';

-- ----------------------------
-- 自习室门店区域表
-- ----------------------------
CREATE TABLE `study_room_venue_area`
(
    `id`          BIGINT       NOT NULL COMMENT '主键',
    `tenant_id`   VARCHAR(20)  NOT NULL DEFAULT '000000' COMMENT '租户编号',
    `venue_id`    BIGINT       NOT NULL DEFAULT 0 COMMENT '门店 ID',
    `venue_name`  VARCHAR(128) NOT NULL DEFAULT '' COMMENT '门店名称',
    `area_id`     BIGINT       NOT NULL DEFAULT 0 COMMENT '区域 ID',
    `area_name`   VARCHAR(128) NOT NULL DEFAULT '' COMMENT '区域名称',
    `create_dept` BIGINT       DEFAULT NULL COMMENT '创建部门',
    `create_by`   BIGINT       DEFAULT NULL COMMENT '创建者',
    `create_time` DATETIME     DEFAULT NULL COMMENT '创建时间',
    `update_by`   BIGINT       DEFAULT NULL COMMENT '更新者',
    `update_time` DATETIME     DEFAULT NULL COMMENT '更新时间',
    CONSTRAINT `pk_id` PRIMARY KEY (`id`),
    UNIQUE KEY `uk_tenant_id_venue_id_area_id` (`tenant_id`, `venue_id`, `area_id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT = '自习室门店区域表';
