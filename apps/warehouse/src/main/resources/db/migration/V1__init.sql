-- warehouse-service: chengyicangku (成衣仓库) + chengyichuku (成衣出库)

CREATE TABLE IF NOT EXISTS `chengyicangku` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `chengpinbianhao` varchar(200) DEFAULT NULL COMMENT '成品编号',
  `chengpinmingcheng` varchar(200) DEFAULT NULL COMMENT '成品名称',
  `shifouhege` varchar(200) DEFAULT NULL COMMENT '是否合格',
  `jianyanren` varchar(200) DEFAULT NULL COMMENT '检验人',
  `jianyanshijian` datetime DEFAULT NULL COMMENT '检验时间',
  `shuliang` varchar(200) DEFAULT NULL COMMENT '数量',
  `rukushijian` datetime DEFAULT NULL COMMENT '入库时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成衣仓库';

CREATE TABLE IF NOT EXISTS `chengyichuku` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `chengpinbianhao` varchar(200) DEFAULT NULL COMMENT '成品编号',
  `chengpinmingcheng` varchar(200) DEFAULT NULL COMMENT '成品名称',
  `shifouhege` varchar(200) DEFAULT NULL COMMENT '是否合格',
  `jianyanren` varchar(200) DEFAULT NULL COMMENT '检验人',
  `jianyanshijian` datetime DEFAULT NULL COMMENT '检验时间',
  `shuliang` varchar(200) DEFAULT NULL COMMENT '数量',
  `chukushijian` datetime DEFAULT NULL COMMENT '出库时间',
  `chukuquxiang` varchar(200) DEFAULT NULL COMMENT '出库去向',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成衣出库';
