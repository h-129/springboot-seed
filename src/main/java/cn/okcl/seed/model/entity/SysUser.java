package cn.okcl.seed.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 *
 * @TableName sys_user
 */
@TableName(value = "sys_user")
@Data
public class SysUser {
    /**
     * ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     *
     */
    private String username;

    /**
     *
     */
    private String password;

    /**
     *
     */
    private String nickname;

    /**
     * 0:, 1:, 2:
     */
    private Integer gender;

    /**
     *
     */
    private String email;

    /**
     *
     */
    private String phone;

    /**
     * URL
     */
    private String avatar;

    /**
     * : admin, user
     */
    private String role;

    /**
     * /
     */
    private Date createTime;

    /**
     *
     */
    private Date updateTime;

    /**
     * 0:, 1:
     */
    @TableLogic
    private Integer isDelete;
}