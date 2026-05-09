package com.example.admin.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.admin.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户Mapper接口
 *
 * 【这是什么？】
 * Mapper是数据访问层接口，负责操作数据库。
 * 它定义了"如何操作数据库表"的方法。
 *
 * 【类比理解】
 * Mapper ≈ 数据库操作的"菜单"
 * 你点菜（调用方法），服务员（MyBatis）帮你执行SQL
 *
 * 【为什么是接口？】
 * 只定义方法签名（方法名、参数、返回值）
 * 不写具体代码（MyBatis-Plus自动实现）
 *
 * 【运行逻辑】
 * 1. Spring启动时，扫描到@Mapper注解
 * 2. MyBatis-Plus创建这个接口的"代理对象"（动态实现类）
 * 3. 把代理对象注册到Spring容器（称为Bean）
 * 4. Service层通过@Autowired注入这个Mapper
 * 5. 调用Mapper方法时，代理对象执行对应SQL
 * 6. SQL执行结果自动转换成实体类对象返回
 *
 * 【继承BaseMapper的好处】
 * BaseMapper<User>已提供以下方法（不用写代码！）：
 *
 * ┌────────────────────────────────────────────┐
 * │ 方法名          │ 功能        │ SQL示例    │
 * ├────────────────┼────────────┼───────────┤
 * │ insert(entity) │ 插入一条    │ INSERT... │
 * │ deleteById(id) │ 按ID删除    │ DELETE... │
 * │ updateById(e)  │ 按ID更新    │ UPDATE... │
 * │ selectById(id) │ 按ID查询    │ SELECT... │
 * │ selectList(w)  │ 条件查询    │ SELECT... │
 * │ selectPage(p,w)│ 分页查询    │ SELECT... │
 * └────────────────────────────────────────────┘
 */

/**
 * @Mapper - MyBatis注解
 *
 * 【作用】标记这是一个Mapper接口
 *
 * 【运行逻辑】
 * 1. Spring扫描到@Mapper
 * 2. 知道这是数据访问层组件
 * 3. 让MyBatis创建代理实现类
 * 4. 注册到Spring容器
 *
 * 【替代方式】
 * 也可以在启动类加 @MapperScan("com.example.admin.mapper")
 * 这样整个包下的接口都会被扫描，不用每个都加@Mapper
 */
@Mapper

/**
 * extends BaseMapper<User> - 继承基础Mapper
 *
 * 【这是什么？】
 * BaseMapper是MyBatis-Plus提供的基础接口
 * 里面已经定义了常用的CRUD方法
 *
 * 【泛型<User>】
 * User表示这个Mapper操作哪个实体类
 * BaseMapper<User> = 操作User表的Mapper
 * BaseMapper<Product> = 操作Product表的Mapper
 *
 * 【继承的好处】
 * 不用写任何代码，就有了增删改查方法！
 * 例如：
 * userMapper.insert(user);  // 自动执行INSERT INTO sys_user...
 * userMapper.selectById(1); // 自动执行SELECT * FROM sys_user WHERE id=1
 */
public interface UserMapper extends BaseMapper<User> {

    /**
     * 这里是空的！
     *
     * 【为什么空？】
     * 因为继承BaseMapper已经有了基础CRUD方法
     *
     * 【什么时候需要写？】
     * 复杂查询，BaseMapper无法满足时：
     *
     * 例如：按用户名和状态查询
     * @Select("SELECT * FROM sys_user WHERE username = #{username} AND status = #{status}")
     * List<User> findByUsernameAndStatus(String username, Integer status);
     *
     * 或者写在XML文件：src/main/resources/mapper/UserMapper.xml
     */

    // 类结束
}