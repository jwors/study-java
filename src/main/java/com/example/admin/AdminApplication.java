package com.example.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 后台管理系统启动类
 *
 * 【这是什么？】
 * 这是整个程序的入口，就像一个APP的"主函数"。
 * 当你点击IDEA的运行按钮时，Java会从这个类的main方法开始执行。
 *
 * 【运行逻辑】
 * 1. 程序启动时，Java虚拟机(JVM)找到并执行main方法
 * 2. SpringApplication.run() 会启动Spring框架
 * 3. Spring框架自动扫描当前包(com.example.admin)及其子包下的所有组件
 * 4. 自动创建并管理这些组件（称为"Bean"，类似实例化的对象）
 * 5. 启动内嵌的Tomcat服务器（默认端口8080）
 * 6. 程序开始监听HTTP请求，等待用户访问
 *
 * 【注解详解】
 * @SpringBootApplication 是一个"组合注解"，相当于三个注解合在一起：
 *
 *   @Configuration    - 声明这是一个配置类，Spring会读取它的配置
 *   @EnableAutoConfiguration - 自动配置：Spring根据依赖自动设置常用配置
 *                              （例如：有MySQL依赖就自动配置数据库连接）
 *   @ComponentScan    - 组件扫描：自动扫描同包及子包下的@Controller、@Service等
 *                       （这样不用手动一个个注册）
 */
@SpringBootApplication  // 这一行让Spring自动配置并扫描组件
public class AdminApplication {

    /**
     * main方法 - 程序入口
     *
     * 【这是什么？】
     * main是Java程序的固定入口方法。
     * 方法签名固定：public static void main(String[] args)
     *
     * 【参数说明】
     * public - 公开的，任何地方都能访问
     * static - 静态的，不需要创建对象就能调用
     * void   - 无返回值
     * main   - 方法名，固定写法
     * String[] args - 命令行参数数组（可以接收启动时传入的参数）
     *
     * 【执行流程】
     * 1. JVM启动，加载这个类
     * 2. 执行main方法
     * 3. 调用SpringApplication.run()
     * 4. Spring开始初始化（扫描组件、创建Bean、启动服务器）
     * 5. 服务器启动成功，程序进入"等待请求"状态
     */
    public static void main(String[] args) {

        // 启动Spring应用
        // 参数1：AdminApplication.class - 告诉Spring这是主配置类
        // 参数2：args - 命令行参数（可以传给Spring）
        // 返回值：ConfigurableApplicationContext - Spring的上下文（管理所有Bean的容器）
        SpringApplication.run(AdminApplication.class, args);

        // 打印启动成功提示（这只是普通打印，不是必需的）
        // System.out是标准输出流，println打印一行文字
        System.out.println("====================================");
        System.out.println("后台管理系统启动成功！");
        System.out.println("访问地址: http://localhost:8080");
        System.out.println("====================================");
    }
}