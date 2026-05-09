package com.example.admin.controller;

import com.example.admin.entity.User;
import com.example.admin.service.UserService;
import com.example.admin.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户控制器 - RESTful API示例
 *
 * 【这是什么？】
 * Controller是控制器层，负责：
 * 1. 接收HTTP请求（路由）
 * 2. 解析请求参数
 * 3. 调用Service处理业务
 * 4. 封装响应返回前端
 *
 * 【类比理解】
 * Controller ≈ 餐厅前台服务员
 * - 接收客人订单（HTTP请求）
 * - 传给厨房处理（调用Service）
 * - 把菜端给客人（返回响应）
 *
 * 【RESTful API设计】
 * REST是一种API设计风格，用URL和HTTP方法表示操作：
 *
 * ┌─────────────────────────────────────────────┐
 * │ HTTP方法 │ URL          │ 操作     │ 说明   │
 * ├──────────┼──────────────┼──────────┼────────┤
 * │ GET      │ /users       │ 查询全部 │ 只读   │
 * │ GET      │ /users/1     │ 查询一个 │ 只读   │
 * │ POST     │ /users       │ 新增     │ 创建   │
 * │ PUT      │ /users/1     │ 更新     │ 修改   │
 * │ DELETE   │ /users/1     │ 删除     │ 删除   │
 * └─────────────────────────────────────────────┤
 *
 * 【运行逻辑 - 完整流程】
 * 1. 前端发起HTTP请求：GET http://localhost:8080/api/users
 * 2. Tomcat服务器收到请求
 * 3. Spring根据URL和方法找到对应的Controller方法
 *    URL匹配：/api/users → UserController
 *    方法匹配：GET → list()方法
 * 4. 执行list()方法代码
 * 5. 调用userService.list()获取数据
 * 6. Service查询数据库，返回用户列表
 * 7. Controller把数据封装成Result对象
 * 8. Spring把Result对象转成JSON字符串
 * 9. 返回JSON响应给前端
 * 10. 前端收到：{"code":200,"message":"操作成功","data":[...]}
 */

/**
 * @RestController - Spring注解
 *
 * 【作用】标记这是一个REST风格的控制器
 *
 * 【组成】
 * @RestController = @Controller + @ResponseBody
 *
 * @Controller      - 标记这是控制器组件
 * @ResponseBody    - 方法的返回值直接作为响应体（不跳转页面）
 *
 * 【运行逻辑】
 * 1. Spring扫描到@RestController
 * 2. 知道这是控制器，注册为Bean
 * 3. 映射URL到方法
 * 4. 返回值自动转JSON（通过Jackson库）
 *
 * 【对比】
 * @Controller - 传统用法，返回视图页面（HTML）
 * @RestController - REST API，返回数据（JSON）
 */
@RestController

/**
 * @RequestMapping - Spring注解
 *
 * 【作用】定义基础URL路径
 *
 * 【参数】"/api/users" - 所有方法的URL都以此为前缀
 *
 * 【URL映射】
 * 类上：@RequestMapping("/api/users")
 * 方法上：@GetMapping
 * 最终URL：/api/users + "" = /api/users
 *
 * 方法上：@GetMapping("/{id}")
 * 最终URL：/api/users + "/{id}" = /api/users/{id}
 *
 * 【运行逻辑】
 * 请求到来时：
 * 1. Spring先匹配类上的路径：/api/users
 * 2. 匹配到UserController
 * 3. 再匹配方法上的路径
 * 4. 找到对应方法执行
 */
@RequestMapping("/api/users")
public class UserController {

    /**
     * 注入UserService
     *
     * 【这是什么？】
     * userService是一个属性（成员变量）
     * 类型是UserService接口
     *
     * 【运行逻辑】
     * 1. Spring启动时，创建UserServiceImpl实例
     * 2. Controller创建时，需要UserService属性
     * 3. Spring找到UserServiceImpl（实现了UserService）
     * 4. 把实例赋值给userService属性
     * 5. Controller就可以用userService调用方法了
     *
     * 【类比】
     * @Autowired ≈ 自动给你分配一个助手
     * 你不用自己找助手，Spring帮你找好并送来
     */

    /**
     * @Autowired - Spring注解
     *
     * 【作用】自动注入依赖（依赖注入/DI）
     *
     * 【运行逻辑】
     * 1. Spring扫描Controller，发现@Autowired属性
     * 2. 查找容器中类型为UserService的Bean
     * 3. 找到UserServiceImpl（实现了UserService接口）
     * 4. 通过反射把Bean赋值给userService属性
     * 5. Controller实例化完成，userService已可用
     *
     * 【为什么叫"注入"？】
     * 不是你自己创建（new UserServiceImpl()）
     * 而是Spring"注入"给你（外部给你）
     * 这叫依赖注入（Dependency Injection）
     *
     * 【好处】
     * - 不用自己创建对象
     * - Spring管理生命周期
     * - 方便替换实现类
     * - 解耦（Controller只依赖接口）
     */
    @Autowired
    private UserService userService;  // 声明属性，Spring会自动赋值

    /**
     * 查询所有用户
     *
     * 【URL】GET /api/users
     *
     * 【HTTP方法】GET - 查询操作，不修改数据
     *
     * 【运行逻辑】
     * 1. 前端请求：GET http://localhost:8080/api/users
     * 2. Tomcat收到请求
     * 3. Spring匹配URL：/api/users → UserController
     * 4. Spring匹配方法：GET → list()方法
     * 5. 执行list()方法
     *    ↓
     *    userService.list()
     *    ↓
     *    ServiceImpl.list()
     *    ↓
     *    baseMapper.selectList(null)
     *    ↓
     *    执行SQL：SELECT * FROM sys_user
     *    ↓
     *    返回List<User>
     *    ↓
     * 6. 封装成Result对象
     * 7. Result转JSON：{"code":200,"message":"操作成功","data":[...]}
     * 8. 返回给前端
     *
     * 【返回值】Result<List<User>>
     * - Result：统一响应格式
     * - List<User>：用户列表（多个用户对象）
     */

    /**
     * @GetMapping - Spring注解
     *
     * 【作用】映射GET请求到这个方法
     *
     * 【参数】空 - URL就是类上的/api/users
     *
     * 【等价写法】
     * @RequestMapping(method = RequestMethod.GET)
     * @GetMapping 更简洁
     *
     * 【RESTful规范】
     * GET用于查询，不修改数据
     * 安全操作，可重复调用
     */
    @GetMapping
    public Result<List<User>> list() {

        // 调用Service的list方法，查询所有用户
        // userService.list() 实际执行：
        //   ServiceImpl.list() → baseMapper.selectList(null) → SELECT * FROM sys_user
        // 返回：List<User> 用户列表
        List<User> users = userService.list();

        // 封装成功响应
        // Result.success(users) 创建：
        //   {"code":200,"message":"操作成功","data":[user1,user2,...]}
        // 返回给Spring，Spring转成JSON响应
        return Result.success(users);
    }

    /**
     * 根据ID查询用户
     *
     * 【URL】GET /api/users/{id}
     * 例如：GET /api/users/1
     *
     * 【运行逻辑】
     * 1. 前端请求：GET http://localhost:8080/api/users/1
     * 2. Spring匹配URL：/api/users/{id}
     * 3. {id}是路径变量，提取URL中的"1"赋给id参数
     * 4. 执行getById(1L)
     *    ↓
     *    userService.getById(1L)
     *    ↓
     *    SELECT * FROM sys_user WHERE id = 1
     *    ↓
     *    返回User对象（或null）
     * 5. 判断user是否为null
     * 6. 封装响应返回
     *
     * 【路径变量】
     * URL中的{id}是动态的
     * /api/users/1  → id=1
     * /api/users/2  → id=2
     * /api/users/99 → id=99
     */

    /**
     * @GetMapping("/{id}") - 映射GET请求
     *
     * 【参数】"/{id}" - 路径变量
     *
     * 【URL匹配】
     * 类路径：/api/users
     * 方法路径：/{id}
     * 最终URL：/api/users/{id}
     *
     * 【匹配示例】
     * /api/users/1     → 匹配成功，id=1
     * /api/users/abc   → 匹配成功，但abc无法转Long，报错
     * /api/users       → 不匹配（没有id部分）
     */
    @GetMapping("/{id}")

    /**
     * @PathVariable - Spring注解
     *
     * 【作用】提取URL路径中的变量值
     *
     * 【运行逻辑】
     * URL：/api/users/123
     * 路径变量：{id}
     * 提取值：123
     * 赋值给参数：Long id = 123L
     *
     * 【参数类型】Long
     * URL中的123是字符串
     * Spring自动转换成Long类型
     *
     * 【注意】
     * 方法参数名id要和URL中的{id}同名
     * 或者用@PathVariable("id")指定名字
     */
    public Result<User> getById(@PathVariable Long id) {

        // 调用Service查询
        // userService.getById(id) 实际执行：
        //   SELECT * FROM sys_user WHERE id = ?
        // 返回：User对象（查到）或 null（没查到）
        User user = userService.getById(id);

        // 判断是否查到用户
        // null表示数据库中没有这条记录
        if (user == null) {

            // 查不到，返回失败响应
            // {"code":500,"message":"用户不存在","data":null}
            return Result.fail("用户不存在");
        }

        // 查到了，返回成功响应
        // {"code":200,"message":"操作成功","data":{id:1,username:"admin",...}}
        return Result.success(user);
    }

    /**
     * 新增用户
     *
     * 【URL】POST /api/users
     *
     * 【HTTP方法】POST - 创建新资源
     *
     * 【请求体】JSON格式
     * {
     *   "username": "newuser",
     *   "password": "123456",
     *   "nickname": "新用户"
     * }
     *
     * 【运行逻辑】
     * 1. 前端发送POST请求，带JSON数据
     * 2. Tomcat收到请求体（JSON字符串）
     * 3. Spring解析JSON，转换成User对象
     *    @RequestBody负责这个转换
     * 4. user对象属性：username="newuser", password="123456"
     * 5. 执行add(user)
     *    ↓
     *    userService.save(user)
     *    ↓
     *    INSERT INTO sys_user (username,password,...) VALUES ('newuser','123456',...)
     *    ↓
     *    数据库插入记录，id自增
     * 6. 返回成功响应
     *
     * 【返回值】Result<String>
     * 返回字符串消息，不是用户对象
     * 因为新增后，前端只需要知道成功与否
     */

    /**
     * @PostMapping - Spring注解
     *
     * 【作用】映射POST请求到这个方法
     *
     * 【RESTful规范】
     * POST用于创建新资源
     * URL是集合路径（不带id）
     * 因为新建的资源还没有id
     *
     * 【请求体】
     * POST请求通常带数据（请求体）
     * 用@RequestBody接收
     */
    @PostMapping

    /**
     * @RequestBody - Spring注解
     *
     * 【作用】把请求体(JSON)转换成Java对象
     *
     * 【运行逻辑】
     * 请求体内容：
     *   {"username":"newuser","password":"123456"}
     *
     * Spring使用Jackson库：
     *   解析JSON
     *   找到User类的属性username、password
     *   设置值：user.setUsername("newuser")
     *         user.setPassword("123456")
     *   返回User对象
     *
     * 【转换规则】
     * JSON的key → Java属性名
     * JSON的value → Java属性值
     * 类型自动匹配
     *
     * 【注意】
     * JSON的key必须和Java属性名一致
     * 不一致的属性不会被赋值（为null）
     */
    public Result<String> add(@RequestBody User user) {

        // user对象已由@RequestBody填充好数据
        // 例如：user.username="newuser", user.password="123456"

        // 调用Service保存用户
        // userService.save(user) 实际执行：
        //   INSERT INTO sys_user (username,password,nickname,email,phone) VALUES (...)
        // 返回：boolean（true=成功，false=失败）
        boolean success = userService.save(user);

        // 根据结果返回不同响应
        // 三元运算符：条件 ? 真值 : 假值
        // success为true → Result.success("添加成功")
        // success为false → Result.fail("添加失败")
        return success ? Result.success("添加成功") : Result.fail("添加失败");
    }

    /**
     * 更新用户
     *
     * 【URL】PUT /api/users/{id}
     * 例如：PUT /api/users/1
     *
     * 【HTTP方法】PUT - 更新资源
     *
     * 【请求体】JSON格式（要更新的字段）
     * {
     *   "nickname": "新昵称",
     *   "email": "new@email.com"
     * }
     *
     * 【运行逻辑】
     * 1. 前端请求：PUT /api/users/1
     * 2. URL提取id=1
     * 3. 请求体解析成User对象
     * 4. 手动设置user.id=1（确保更新正确的记录）
     * 5. 执行update(user)
     *    ↓
     *    userService.updateById(user)
     *    ↓
     *    UPDATE sys_user SET nickname='新昵称',email='new@email.com' WHERE id=1
     * 6. 返回响应
     */

    /**
     * @PutMapping("/{id}") - 映射PUT请求
     *
     * 【RESTful规范】
     * PUT用于更新资源
     * URL带id（指定更新哪个资源）
     *
     * 【与POST区别】
     * POST /users    - 创建（无id）
     * PUT  /users/1  - 更新（有id）
     */
    @PutMapping("/{id})

    /**
     * 方法参数说明
     *
     * @PathVariable Long id     - URL路径中的id
     * @RequestBody User user    - 请求体JSON转成的对象
     *
     * 【为什么有两个参数？】
     * URL提供id（指定更新谁）
     * 请求体提供数据（更新的内容）
     *
     * 【为什么不直接用请求体的id？】
     * 安全考虑：确保URL和请求体的id一致
     * 防止前端篡改id导致更新错误记录
     */
    public Result<String> update(@PathVariable Long id, @RequestBody User user) {

        // 设置id，确保更新正确的记录
        // user对象来自请求体，可能没有id字段
        // 强制设置为URL中的id
        // 例如：user.id = 1
        user.setId(id);

        // 调用Service更新
        // userService.updateById(user) 实际执行：
        //   UPDATE sys_user SET username=?,password=?,... WHERE id=?
        // 只更新非null的字段
        // 返回：boolean（true=成功，false=失败）
        boolean success = userService.updateById(user);

        // 返回结果
        return success ? Result.success("更新成功") : Result.fail("更新失败");
    }

    /**
     * 删除用户
     *
     * 【URL】DELETE /api/users/{id}
     * 例如：DELETE /api/users/1
     *
     * 【HTTP方法】DELETE - 删除资源
     *
     * 【运行逻辑】
     * 1. 前端请求：DELETE /api/users/1
     * 2. URL提取id=1
     * 3. 执行delete(1L)
     *    ↓
     *    userService.removeById(1L)
     *    ↓
     *    DELETE FROM sys_user WHERE id = 1
     * 4. 返回响应
     *
     * 【无请求体】
     * DELETE操作通常不带请求体
     * 只需要知道删除谁（URL中的id）
     */

    /**
     * @DeleteMapping("/{id}") - 映射DELETE请求
     *
     * 【RESTful规范】
     * DELETE用于删除资源
     * URL带id（指定删除哪个）
     *
     * 【危险操作】
     * 删除不可恢复，实际项目要：
     * - 确认对话框
     * - 权限检查
     * - 软删除（标记删除，不真删除）
     */
    @DeleteMapping("/{id})
    public Result<String> delete(@PathVariable Long id) {

        // 调用Service删除
        // userService.removeById(id) 实际执行：
        //   DELETE FROM sys_user WHERE id = ?
        // 返回：boolean（true=成功，false=失败）
        boolean success = userService.removeById(id);

        // 返回结果
        return success ? Result.success("删除成功") : Result.fail("删除失败");
    }

    // 类结束
}