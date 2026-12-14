-- inspection-service: chengpinjianyan (成品检验)
CREATE TABLE IF NOT EXISTS `chengpinjianyan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `chengpinbianhao` varchar(200) DEFAULT NULL COMMENT '成品编号',
  `chengpinmingcheng` varchar(200) DEFAULT NULL COMMENT '成品名称',
  `kuanshishifoufuheyangyi` varchar(200) DEFAULT NULL COMMENT '款式是否符合样衣',
  `chicunguigefuheyaoqiu` varchar(200) DEFAULT NULL COMMENT '尺寸规格符合要求',
  `fengheshifouguizhengpingfu` varchar(200) DEFAULT NULL COMMENT '缝合是否规整平服',
  `mianliaoshifouyouhuai` varchar(200) DEFAULT NULL COMMENT '面料是否有坏',
  `xiantoushifouxiujing` varchar(200) DEFAULT NULL COMMENT '线头是否修净',
  `shifouhege` varchar(200) DEFAULT NULL COMMENT '是否合格',
  `jianyanshijian` datetime DEFAULT NULL COMMENT '检验时间',
  `jianyanren` varchar(200) DEFAULT NULL COMMENT '检验人',
  PRIMARY KEY (`id`),
  UNIQUE KEY `chengpinbianhao` (`chengpinbianhao`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='成品检验';
