-- payroll-service: gongzi (工资)
CREATE TABLE IF NOT EXISTS `gongzi` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `gongzinianyue` datetime DEFAULT NULL COMMENT '工资年月',
  `jibengongzi` int(11) DEFAULT NULL COMMENT '基本工资',
  `jiangjin` int(11) DEFAULT NULL COMMENT '奖金',
  `fakuan` int(11) DEFAULT NULL COMMENT '罚款',
  `yingfagongzi` varchar(200) DEFAULT NULL COMMENT '应发工资',
  `jiesuanriqi` datetime DEFAULT NULL COMMENT '结算日期',
  `zhanghao` varchar(200) DEFAULT NULL COMMENT '账号',
  `xingming` varchar(200) DEFAULT NULL COMMENT '姓名',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工资';
