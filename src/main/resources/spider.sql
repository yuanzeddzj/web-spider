
DROP TABLE IF EXISTS `app_context`;
CREATE TABLE `app_context`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `domain_name` varchar(255) DEFAULT NULL COMMENT '域名',
  `description` varchar(255) DEFAULT NULL COMMENT '网站描述',
  `enable` int(11) DEFAULT NULL COMMENT '是否启用 1启用',
  `open_proxy` int(11) DEFAULT NULL COMMENT '是否开启代理  0不开启  1从多个中选择一个  2启用代理池',
  `open_cookie` int(11) DEFAULT NULL COMMENT '是否开启cookie  0不开启  1从多个中选择一个  2启用cookie池',
  `open_token` int(11) DEFAULT NULL COMMENT '是否开启token  0不开启  1从多个中选择一个  2启用token池',
  `html_encoding` varchar(20) DEFAULT NULL COMMENT '字符编码方式',
  `delay_time` bigint(255) DEFAULT NULL COMMENT '请求时延',
  `retry_times` int(11) DEFAULT NULL COMMENT '重试次数',
  `common_header` longtext COMMENT '公共头部  json',
  `decode_type` int(11) DEFAULT NULL COMMENT '解码类型 0不启用 1gzip解码',
  `create_time` int(10) DEFAULT NULL COMMENT '创建时间',
  `modify_time` int(10) DEFAULT NULL COMMENT '修改时间',
  `del` int(11) DEFAULT NULL COMMENT '逻辑删除标志 1删除',
  PRIMARY KEY (`id`) 
);

-- ----------------------------
-- Table structure for auth_value
-- ----------------------------
DROP TABLE IF EXISTS `auth_value`;
CREATE TABLE `auth_value`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `domain_name` varchar(255) DEFAULT NULL COMMENT '域名',
  `value` varchar(255) DEFAULT NULL COMMENT 'token值 或者 cookie值',
  `auth_type` int(11) DEFAULT NULL COMMENT '1 cookie  2 token',
  `enable` int(11) DEFAULT NULL COMMENT '是否启用 1是',
  `create_time` int(11) DEFAULT NULL,
  `modify_time` int(11) DEFAULT NULL,
  `del` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`) 
) ;

-- ----------------------------
-- Table structure for request_config
-- ----------------------------
DROP TABLE IF EXISTS `request_config`;
CREATE TABLE `request_config`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `url_pattern` varchar(255) DEFAULT NULL COMMENT 'url 匹配模式',
  `domain_name` varchar(255) DEFAULT NULL COMMENT '域名',
  `current_header` longtext COMMENT '当前模式的头部',
  `extend_header` int(11) DEFAULT NULL COMMENT '是否继承公共头部 1是',
  `user_agent` int(11) DEFAULT NULL COMMENT '用户表示  1电脑 2手机 3平板',
  `decode_type` int(11) DEFAULT NULL COMMENT '解码类型 0不启用 1gzip解码',
  `create_time` int(11) DEFAULT NULL COMMENT '创建时间',
  `modify_time` int(11) DEFAULT NULL COMMENT '修改时间',
  `del` int(11) DEFAULT NULL COMMENT '逻辑删除标志 1删除',
  PRIMARY KEY (`id`) 
) ;

-- ----------------------------
-- Table structure for resolve_rule
-- ----------------------------
DROP TABLE IF EXISTS `resolve_rule`;
CREATE TABLE `resolve_rule`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `domain_name` varchar(255) DEFAULT NULL COMMENT '域名',
  `url_pattern` varchar(255) DEFAULT NULL COMMENT 'url 匹配模式',
  `content_type` int(11) DEFAULT NULL COMMENT '文本类型 1html 2json',
  `parse_type` int(11) DEFAULT NULL COMMENT '1-css、2-re、3-xpath、4-json key',
  `value_type` int(11) DEFAULT NULL COMMENT '1-属性 2-值',
  `attr_key` varchar(255) DEFAULT NULL COMMENT '属性key',
  `only_one` int(11) DEFAULT NULL COMMENT '选择器的结果是一个对象  1 是  0否',
  `url_direct_request` int(11) DEFAULT NULL COMMENT '当值为url时，是否直接请求 1是 2否',
  `bind_request` int(11) DEFAULT NULL COMMENT '当再次请求值url时，是否将当前url加入refer',
  `file_direct_download` int(11) DEFAULT NULL COMMENT '当值为file url时，是否直接下载  1是 2否',
  `create_time` int(11) DEFAULT NULL COMMENT '创建时间',
  `modify_time` int(11) DEFAULT NULL COMMENT '修改时间',
  `del` int(11) DEFAULT NULL COMMENT '逻辑删除标志 1删除 ',
  PRIMARY KEY (`id`) 
) ;

-- ----------------------------
-- Table structure for task
-- ----------------------------
DROP TABLE IF EXISTS `task`;
CREATE TABLE `task`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `taskModelId` int(11) DEFAULT NULL COMMENT '任务模型id',
  `parent_id` int(11) DEFAULT NULL COMMENT '如果是子任务，则具有父任务id',
  `url` varchar(255) DEFAULT NULL COMMENT '链接',
  `instance_id` varchar(50) DEFAULT NULL COMMENT '实例 id  uuid',
  `parent_url` varchar(255) DEFAULT NULL COMMENT '父链接  refer',
  `domain_name` varchar(255) DEFAULT NULL COMMENT '域名',
  `status` int(11) DEFAULT NULL COMMENT '任务状态 -2人工停止 -1失败 0未开始  1进行中 2完成',
  `depth` int(11) DEFAULT NULL COMMENT '当前深度',
  `error_msg` longtext NOT NULL COMMENT '消息 json',
  `request_config` longtext COMMENT '请求配置 json',
  `resolve_rule` longtext COMMENT '解析配置 json',
  `request_value` longtext COMMENT '请求值',
  `resolve_value` longtext COMMENT '解析值',
  `start_time` int(11) DEFAULT NULL COMMENT '任务开始时间',
  `end_time` int(11) DEFAULT NULL COMMENT '任务完成时间',
  `del` int(11) DEFAULT NULL COMMENT '逻辑删除 1删除',
  PRIMARY KEY (`id`) 
) ;

-- ----------------------------
-- Table structure for task_model
-- ----------------------------
DROP TABLE IF EXISTS `task_model`;
CREATE TABLE `task_model`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `url` varchar(255) DEFAULT NULL COMMENT '链接',
  `domain_name` varchar(255) DEFAULT NULL COMMENT '域名',
  `executeTimes` int(11) DEFAULT NULL COMMENT '累计执行次数',
  `enable` int(11) DEFAULT NULL COMMENT '是否开启',
  `task_type` int(11) DEFAULT NULL COMMENT '任务类型 1定时任务 2立即任务 3子任务',
  `schedule_value` varchar(255) DEFAULT NULL COMMENT '定时任务 调度值',
  `childDepth` int(11) DEFAULT NULL COMMENT '子任务递归深度 最深',
  `create_time` int(11) DEFAULT NULL COMMENT '创建时间',
  `modify_time` int(11) DEFAULT NULL COMMENT '修改时间',
  `del` int(11) DEFAULT NULL COMMENT '逻辑删除',
  PRIMARY KEY (`id`) 
) ;
SET FOREIGN_KEY_CHECKS = 1;
