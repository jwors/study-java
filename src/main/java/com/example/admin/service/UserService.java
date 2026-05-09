package com.example.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.admin.entity.User;

/**
 * 用户服务接口
 *
 * 【这是什么？】
 * Service是业务逻辑层接口。
 * 它定义了"业务处理"的方法。
 *
 * 【类比理解】
 * Controller = 前台接待员（接收请求）
 * Service    = 后台处理员（处理业务）
 * Mapper     = 数据库管理员（存取数据）
 *
 * 【为什么需要Service层？】
 * Controller只负责接收请求、返回响应
 * 具体业务逻辑（计算、校验、组合操作）写在Service
 *
 * 例如：
 * - 用户注册：检查用户名是否存在 → 密码加密 → 保存用户 → 发送欢迎邮件
 * - 这些步骤要组合多个Mapper操作，写在Service
 *
 * 【运行逻辑】
 * 1. Controller调用Service的方法
 * 2. Service执行业务逻辑（可能调用多个Mapper）
 * 3. Service把结果返回给Controller
 * 4. Controller封装成响应返回前端
 *
 * 【接口 vs 实现类】
 * UserService.java    - 接口（定义方法签名）
 * UserServiceImpl.java - 实现类（写具体代码）
 *
 * 为什么分两个？
 * 1. 规范：先定义接口，再实现
 * 2. 解耦：Controller只依赖接口，不关心具体实现
 * 3. 扩展：可以有多个实现类（例如不同的业务逻辑）
 */

/**
 * extends IService<User> - 继承MyBatis-Plus的服务接口
 *
 * 【这是什么？】
 * IService是MyBatis-Plus提供的服务层基础接口
 * 继承后，获得更多便捷方法（比BaseMapper更丰富）
 *
 * 【IService提供的方法】
 * ┌─────────────────────────────────────────────┐
 * │ 方法名              │ 功能           │
 * ├─────────────────────┼────────────────┤
 * │ save(entity)        │ 保存一条       │
 * │ saveBatch(list)     │ 批量保存       │
 * │ saveOrUpdate(e)     │ 存在更新否则插入│
 * │ removeById(id)      │ 按ID删除       │
 * │ removeByIds(ids)    │ 批量删除       │
 * │ updateById(e)       │ 按ID更新       │
 * │ getById(id)         │ 按ID查询       │
 * │ list()              │ 查询全部       │
 * │ listByIds(ids)      │ 按ID集合查询   │
 * │ page(page, wrapper) │ 分页查询       │
 * │ count()             │ 统计总数       │
 * └─────────────────────────────────────────────┤
 *
 * 【泛型<User>】
 * User表示这个Service处理哪种实体
 */
public interface UserService extends IService<User> {

    /**
     * 这里是空的！
     *
     * 【为什么空？】
     * 因为继承IService已经有了丰富的方法
     *
     * 【什么时候需要写？】
     * 自定义业务逻辑时，例如：
     *
     * // 用户注册（包含多个步骤的业务逻辑）
     * boolean register(User user);
     *
     * // 检查用户名是否存在
     * boolean existsByUsername(String username);
     *
     * // 修改密码（需要验证旧密码）
     * boolean changePassword(Long userId, String oldPwd, String newPwd);
     */

    // 接口结束
}