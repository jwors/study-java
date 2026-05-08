# Java 全栈学习计划（前端转后端）

> 适合：前端开发者转向 Java 后端
> 目标：就业导向
> 周期：约 18 周（4-6 个月）

---

## 整体规划

| 阶段 | 时长 | 重点 | 目标 |
|------|------|------|------|
| 第一阶段 | 4周 | Java 基础 | 掌握语法和 OOP |
| 第二阶段 | 3周 | 数据库 + 持久层 | 能操作数据库 |
| 第三阶段 | 4周 | Spring Boot | 能写 REST API |
| 第四阶段 | 3周 | 企业级技术 | 分布式、缓存、消息队列 |
| 第五阶段 | 4周 | 项目实战 | 完整项目经验 |

---

## 第一阶段：Java 基础（4周）

### Week 1：语法入门

**Day 1-2: 环境搭建**
- JDK 安装配置
- IDE 选择（推荐 IntelliJ IDEA）
- 第一个程序

**Day 3-5: 基础语法**
- 变量、数据类型
- 运算符、流程控制
- 数组

**Day 6-7: 字符串与常用类**
- String 特性（与 JS 的区别重点）
- StringBuilder
- 日期时间 API

---

### Week 2：面向对象

**Day 1-2: 类与对象**
- 类的定义、构造方法
- 封装、继承、多态
- 与 JS class 对比

**Day 3-4: 接口与抽象类**
- 接口定义与实现
- 抽象类
- 多接口实现

**Day 5-7: 内部类与枚举**
- 静态/成员/匿名内部类
- 枚举使用
- 实践练习

---

### Week 3：集合框架

**Day 1-2: List 与 Set**
- ArrayList、LinkedList
- HashSet、TreeSet
- 对比 JS 数组

**Day 3-4: Map**
- HashMap、TreeMap
- 遍历方式
- 对比 JS Object/Map

**Day 5-7: 泛型与工具类**
- 泛型类、方法
- Collections 工具类
- 综合练习

---

### Week 4：异常与 IO

**Day 1-2: 异常处理**
- try-catch-finally
- 自定义异常
- 与 JS Error 对比

**Day 3-5: IO 流**
- 文件读写
- 字节流/字符流
- 序列化

**Day 6-7: 新特性（Java 8+）**
- Lambda 表达式
- Stream API（重点，类似 JS 数组方法）
- Optional

---

## 第二阶段：数据库与持久层（3周）

### Week 5：MySQL 基础

**Day 1-2: 数据库基础**
- 安装配置
- DDL：建库建表
- 数据类型

**Day 3-4: DML 与查询**
- INSERT、UPDATE、DELETE
- SELECT 基础查询
- WHERE、ORDER BY、LIMIT

**Day 5-7: 进阶查询**
- 多表 JOIN
- 子查询
- 聚合函数
- 索引基础

---

### Week 6：JDBC 与连接池

**Day 1-3: JDBC**
- 连接数据库
- CRUD 操作
- PreparedStatement（防 SQL 注入）
- 事务管理

**Day 4-5: 连接池**
- HikariCP
- 配置优化

**Day 6-7: 练习项目**
- 控制台学生管理系统
- JDBC + MySQL 实战

---

### Week 7：MyBatis

**Day 1-2: MyBatis 入门**
- XML 配置
- Mapper 接口
- 基础 CRUD

**Day 3-4: 动态 SQL**
- if、choose、foreach
- SQL 片段

**Day 5-7: MyBatis-Plus**
- 自动生成 CRUD
- 条件构造器
- 分页插件

---

## 第三阶段：Spring Boot 核心（4周）

### Week 8：Spring 基础

**Day 1-2: IoC 与 DI**
- 控制反转概念
- 依赖注入方式
- Bean 管理

**Day 3-4: AOP**
- 面向切面编程
- 注解方式实现
- 应用场景（日志、事务）

**Day 5-7: Spring Boot 入门**
- 自动配置原理
- 配置文件（application.yml）
- 多环境配置

---

### Week 9：Spring MVC

**Day 1-2: REST API 开发**
- @RestController
- HTTP 方法映射
- 参数绑定

**Day 3-4: 请求与响应**
- @RequestBody、@RequestParam
- @PathVariable
- JSON 序列化

**Day 5-7: 拦截器与异常**
- HandlerInterceptor
- 全局异常处理
- 统一响应格式

---

### Week 10：Spring Boot 整合

**Day 1-2: 整合 MyBatis-Plus**
- 配置数据源
- Mapper 扫描
- 分页配置

**Day 3-4: 参数校验**
- validation 注解
- 自定义校验

**Day 5-7: 文件上传下载**
- MultipartFile
- 本地存储
- 异步处理

---

### Week 11：实战项目 v1

**Day 1-7: 用户管理系统**
- 用户 CRUD
- JWT 认证
- 角色权限
- 日志记录

---

## 第四阶段：企业级技术（3周）

### Week 12：Redis 缓存

**Day 1-2: Redis 基础**
- 数据类型
- 常用命令
- Spring Data Redis

**Day 3-4: 缓存应用**
- 缓存策略
- @Cacheable 注解
- 缓存穿透/雪崩

**Day 5-7: 分布式锁**
- Redisson
- 应用场景

---

### Week 13：消息队列

**Day 1-2: RabbitMQ 基础**
- 安装配置
- 队列、交换机
- 简单消息收发

**Day 3-5: Spring Boot 整合**
- 消息模板
- 监听器
- 死信队列

**Day 6-7: 实战场景**
- 异步处理
- 解耦系统

---

### Week 14：安全与部署

**Day 1-3: Spring Security**
- 认证与授权
- JWT 整合
- 权限注解

**Day 4-5: Docker 部署**
- Dockerfile 编写
- Docker Compose
- 多容器编排

**Day 6-7: Linux 基础**
- 常用命令
- 服务部署
- 日志查看

---

## 第五阶段：项目实战（4周）

### Week 15-16：电商后台 API

```
功能模块：
├── 用户模块
│   ├── 注册/登录
│   ├── 信息管理
│   └── 地址管理
├── 商品模块
│   ├── 商品 CRUD
│   ├── 分类管理
│   └── 库存管理
├── 订单模块
│   ├── 购物车
│   ├── 下单流程
│   └── 订单状态
└── 支付模块（模拟）
    ├── 支付接口
    └── 回调处理
```

### Week 17-18：项目完善

**Week 17:**
- 接口文档（Swagger/Knife4j）
- 单元测试
- 性能优化
- 异常处理完善

**Week 18:**
- 前后端联调
- Bug 修复
- 部署上线
- 项目文档

---

## 推荐学习资源

| 类型 | 资源 | 说明 |
|------|------|------|
| 视频 | B站尚硅谷/黑马程序员 | 系统完整 |
| 书籍 | 《Java核心技术》 | 权威参考 |
| 书籍 | 《Spring Boot实战》 | 框架入门 |
| 练习 | LeetCode | 算法题（用 Java） |
| 练习 | 牛客网 | 面试题库 |

---

## 每日学习建议

```
时间分配（每天 2-3 小时）：
├── 学习新知识：40%
├── 敲代码练习：40%
└── 总结复习：20%

注意事项：
1. 多敲代码，少看视频
2. 遇到问题先自己查，培养调试能力
3. 每周做一次知识总结
4. 记录踩坑和解决方案
```

---

## 学习成果检验

每个阶段结束后，检验自己是否能回答以下问题：

### 第一阶段检验
- [ ] Java 基本数据类型有哪些？String 为什么不可变？
- [ ] 重写和重载的区别？
- [ ] HashMap 底层原理？
- [ ] Lambda 和 Stream API 会用吗？

### 第二阶段检验
- [ ] 能独立设计数据库表结构吗？
- [ ] 索引什么时候会失效？
- [ ] MyBatis #{} 和 ${} 的区别？
- [ ] 事务的 ACID 特性理解吗？

### 第三阶段检验
- [ ] Spring IOC 容器如何管理 Bean？
- [ ] RESTful API 设计规范？
- [ ] 如何统一处理异常？
- [ ] 能独立完成一个 CRUD 模块吗？

### 第四阶段检验
- [ ] Redis 缓存穿透、击穿、雪崩解决方案？
- [ ] 消息队列的使用场景？
- [ ] JWT 认证流程？
- [ ] Docker 常用命令？

### 第五阶段检验
- [ ] 能独立完成一个完整项目吗？
- [ ] 能解决常见的线上问题吗？
- [ ] 能清晰讲解自己的项目吗？

---

## 面试准备重点

### Java 基础
- 集合框架原理
- 并发编程（线程池、锁）
- JVM 内存模型

### 框架
- Spring IOC/AOP 原理
- Spring Boot 自动配置
- MyBatis 缓存机制

### 数据库
- 索引优化
- 事务隔离级别
- SQL 调优

### 中间件
- Redis 数据结构与应用
- 消息队列可靠性保证
- 分布式锁实现

### 项目经验
- 项目难点与解决方案
- 系统设计思路
- 性能优化经验

---

**祝学习顺利！**