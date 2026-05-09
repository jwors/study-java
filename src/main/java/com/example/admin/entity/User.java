package com.example.admin.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户实体类
 *
 * 【这是什么？】
 * 实体类(Entity)是用来映射数据库表的Java类。
 * 一张数据库表 → 一个实体类
 * 表的一行数据 → 一个实体类对象
 * 表的一列 → 实体类的一个字段（属性）
 *
 * 【对应关系示例】
 * 数据库表 sys_user:
 * ┌────┬──────────┬──────────┬───────────┐
 * │ id │ username │ password │ nickname  │
 * └────┬──────────┬──────────┬───────────┤
 * │  1 │ admin    │ 123456   │ 管理员    │
 * └────┴──────────┴──────────┴───────────┘
 *
 * Java对象:
 * User user = new User();
 * user.setId(1L);
 * user.setUsername("admin");
 * user.setPassword("123456");
 * user.setNickname("管理员");
 *
 * 【运行逻辑】
 * 1. Mapper查询数据库，得到ResultSet(结果集)
 * 2. MyBatis-Plus自动把ResultSet转换成实体类对象
 * 3. 字段名对应：数据库username → Java对象username属性
 * 4. Service层拿到实体对象，进行业务处理
 * 5. Controller把实体对象转成JSON返回给前端
 */

/**
 * @Data - Lombok注解
 *
 * 【这是什么？】
 * Lombok是一个简化代码的工具库。
 * 加上@Data注解，Lombok会自动生成以下方法：
 *
 * - getter方法：getXxx()，用于获取属性值
 * - setter方法：setXxx()，用于设置属性值
 * - toString()：将对象转成字符串，方便打印
 * - equals()：判断两个对象是否相等
 * - hashCode()：生成对象的哈希码
 * - requiredArgsConstructor：必需参数的构造方法
 *
 * 【为什么要用？】
 * 传统Java需要手动写getter/setter，代码很长：
 *
 * public String getUsername() {
 *     return username;
 * }
 * public void setUsername(String username) {
 *     this.username = username;
 * }
 * // 每个属性都要写两遍，很繁琐
 *
 * 用@Data一行搞定！IDEA会显示这些方法存在（可以在outline看到）
 */
@Data

/**
 * @TableName - MyBatis-Plus注解
 *
 * 【作用】指定这个实体类对应哪个数据库表
 *
 * 【参数】"sys_user" - 表名
 *
 * 【如果不写】默认会根据类名推断：
 * 类名User → 表名user（驼峰转下划线：SysUser → sys_user）
 *
 * 【为什么要写】明确指定，避免歧义
 */
@TableName("sys_user")
public class User {  // class关键字声明一个类，public表示公开访问

    /**
     * 主键ID字段
     *
     * 【数据库】BIGINT类型，自增
     * 【Java】Long类型（注意：Java的Long是包装类，可以表示null）
     *
     * 【类型对应】
     * 数据库          Java
     * ──────────────────────
     * BIGINT    →    Long
     * INT       →    Integer
     * VARCHAR   →    String
     * DATETIME  →    LocalDateTime
     * BOOLEAN   →    Boolean
     */

    /**
     * @TableId - MyBatis-Plus注解
     *
     * 【作用】标记这个字段是主键
     *
     * 【参数】type = IdType.AUTO - 主键策略：自增
     *
     * 【主键策略说明】
     * IdType.AUTO     - 数据库自增（MySQL的AUTO_INCREMENT）
     * IdType.INPUT    - 手动输入
     * IdType.ASSIGN_ID - 自动分配ID（雪花算法生成的Long型ID）
     * IdType.ASSIGN_UUID - 自动分配UUID
     *
     * 【运行逻辑】
     * 插入新记录时，如果type=AUTO：
     * 1. 不需要手动设置id
     * 2. MyBatis-Plus会忽略id字段
     * 3. 数据库自动生成下一个ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;  // private表示私有，只能在类内部访问
                      // Long是包装类（可以null），long是基本类型（不能null）

    /**
     * 用户名字段
     *
     * 【数据库】VARCHAR(50)，不能为空，唯一
     * 【Java】String类型
     *
     * 【命名规则】
     * 数据库：下划线命名（user_name）
     * Java：驼峰命名（userName）
     * MyBatis-Plus自动转换
     *
     * 【private的作用】
     * 封装：属性不能直接访问，只能通过getter/setter
     * 这样可以控制访问权限，保护数据安全
     */
    private String username;  // String是字符串类型，最常用

    /**
     * 密码字段
     *
     * 【注意】实际项目中密码应该加密存储！
     * 这里用明文是为了学习演示
     *
     * 【安全建议】
     * - 使用BCryptPasswordEncoder加密
     * - 永远不要存储明文密码
     */
    private String password;

    /**
     * 昵称字段
     *
     * 【数据库】VARCHAR(50)，可以为空
     * 【Java】String，可以为null
     */
    private String nickname;

    /**
     * 邮箱字段
     */
    private String email;

    /**
     * 手机号字段
     */
    private String phone;

    /**
     * 状态字段
     *
     * 【数据库】INT，默认值为1
     * 【Java】Integer（包装类，可以null）
     *
     * 【业务含义】
     * 0 - 禁用（用户被封禁）
     * 1 - 正常（用户可用）
     *
     * 【为什么用Integer而不是int？】
     * int是基本类型，必须有值，不能为null
     * Integer是包装类，可以为null（表示未设置）
     * 查询数据库时，如果字段为NULL，Integer可以接收null
     */
    private Integer status;

    /**
     * 创建时间字段
     *
     * 【类型】LocalDateTime - Java 8新日期时间API
     *
     * 【为什么不用Date？】
     * Date是旧API，设计不好：
     * - 月份从0开始（1月=0）
     * - 多线程不安全
     * - 时区处理麻烦
     *
     * LocalDateTime是新API：
     * - 更清晰易用
     * - 不可变对象（线程安全）
     * - 时区明确
     *
     * 【数据库】DATETIME类型，默认值为CURRENT_TIMESTAMP
     *           （插入记录时自动填充当前时间）
     */
    private LocalDateTime createTime;

    /**
     * 更新时间字段
     *
     * 【数据库】DATETIME，自动更新：
     *           ON UPDATE CURRENT_TIMESTAMP
     *           （每次修改记录时自动更新为当前时间）
     *
     * 【运行逻辑】
     * 1. 插入新记录：create_time和update_time都是当前时间
     * 2. 更新记录：update_time自动变成当前时间
     * 3. 不需要Java代码手动设置（数据库自动处理）
     */
    private LocalDateTime updateTime;

    // 类结束
}