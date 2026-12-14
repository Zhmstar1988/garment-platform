package com.garment.auth.entity.do;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.garment.common.core.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * Token DO - 映射原始 token 表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("token")
public class TokenDO extends BaseEntity {

    @TableField(value = "userid")
    private Long userid;

    @TableField(value = "username")
    private String username;

    @TableField(value = "tablename")
    private String tablename;

    @TableField(value = "role")
    private String role;

    @TableField(value = "token")
    private String token;

    @TableField(value = "expiratedtime")
    private LocalDateTime expiratedtime;
}
