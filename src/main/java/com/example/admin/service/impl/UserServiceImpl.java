package com.example.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.admin.entity.User;
import com.example.admin.mapper.UserMapper;
import com.example.admin.service.UserService;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现类
 *
 * 【这是什么？】
 * 这是UserService接口的具体实现。
 * 接口只声明方法，实现类才写具体代码。
 *
 * 【类比理解】
 * UserService.java     = 菜单（列出有什么菜）
 * UserServiceImpl.java = 厨房（做菜的具体过程）
 *
 * 【命名规范】
 * 接口：XxxService
 * 实现：XxxServiceImpl（后面加Impl）
 *
 * 【运行逻辑】
 * 1. Spring启动时，扫描到@Service
 * 2. 创建UserServiceImpl的实例（对象）
 * 3. 注册到Spring容器（称为Bean）
 * 4. Controller通过@Autowired注入UserService接口
 * 5. Spring自动找到UserServiceImpl这个实现类
 * 6. Controller调用方法时，实际执行的是Impl中的代码
 */

/**
 * @Service - Spring注解
 *
 * 【作用】标记这是一个服务层组件
 *
 * 【运行逻辑】
 * 1. Spring扫描到@Service
 * 2. 知道这是业务逻辑层组件
 * 3. 创建实例并注册到容器
 * 4. Controller可以通过@Autowired注入使用
 *
 * 【其他类似注解】
 * @Controller  - 控制器层
 * @Service     - 服务层
 * @Repository  - 数据访问层（Mapper一般用@Mapper）
 * @Component   - 通用组件
 *
 * 以上注解效果相同，只是语义不同（告诉开发者这是哪层组件）
 */
@Service

/**
 * extends ServiceImpl<UserMapper, User> - 继承MyBatis-Plus的服务实现类
 *
 * 【这是什么？】
 * ServiceImpl是IService接口的基础实现
 * 已经实现了IService定义的所有方法
 *
 * 【两个泛型参数】
 * UserMapper - 这个Service使用哪个Mapper
 * User       - 这个Service处理哪种实体
 *
 * 【继承的好处】
 * 不用写任何代码，就有了save、remove、update、list等方法！
 *
 * 【运行逻辑】
 * 例如调用 userService.save(user)：
 * 1. 实际执行ServiceImpl的save方法
 * 2. ServiceImpl内部调用 baseMapper.insert(user)
 * 3. baseMapper是UserMapper的代理
 * 4. UserMapper代理执行 INSERT INTO sys_user...
 * 5. 数据库插入记录
 * 6. 返回成功
 *
 * 【链路图】
 * Controller → Service → ServiceImpl → baseMapper → SQL
 */
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    /**
     * 这里是空的！
     *
     * 【为什么空？】
     * 因为继承ServiceImpl已经实现了IService的所有方法
     *
     * 【ServiceImpl内部有什么？】
     * 它有一个属性：baseMapper（自动注入的Mapper）
     * 所有方法都通过baseMapper操作数据库
     *
     * 例如ServiceImpl的save方法内部：
     * public boolean save(T entity) {
     *     return baseMapper.insert(entity) > 0;
     * }
     *
     * 【什么时候需要写代码？】
     * 自定义业务逻辑，例如：
     *
     * @Override  // 重写父类方法
     * public boolean save(User user) {
     *     // 自定义逻辑：密码加密
     *     user.setPassword(encryptPassword(user.getPassword()));
     *     // 然后调用父类的保存方法
     *     return super.save(user);
     * }
     *
     * 或者添加新方法：
     *
     * public boolean register(User user) {
     *     // 1. 检查用户名是否存在
     *     if (lambdaQuery().eq(User::getUsername, user.getUsername()).exists()) {
     *         return false;  // 用户名已存在
     *     }
     *     // 2. 密码加密
     *     user.setPassword(encrypt(user.getPassword()));
     *     // 3. 保存用户
     *     return save(user);
     * }
     */

    // 类结束
}