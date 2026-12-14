-- order-service: dingdan (订单)
CREATE TABLE IF NOT EXISTS `dingdan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `dingdanbianhao` varchar(200) DEFAULT NULL COMMENT '订单编号',
  `kehuxingming` varchar(200) DEFAULT NULL COMMENT '客户姓名',
  `lianxidianhua` varchar(200) DEFAULT NULL COMMENT '联系电话',
  `shengchanwupin` varchar(200) DEFAULT NULL COMMENT '生产物品',
  `shengchanshuliang` varchar(200) DEFAULT NULL COMMENT '生产数量',
  `shengchanyuanliao` longtext COMMENT '生产原料',
  `xiadanshijian` datetime DEFAULT NULL COMMENT '下单时间',
  `shengchanjindu` varchar(200) DEFAULT NULL COMMENT '生产进度',
  PRIMARY KEY (`id`),
  UNIQUE KEY `dingdanbianhao` (`dingdanbianhao`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单';
