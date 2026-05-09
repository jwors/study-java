package com.example.admin.vo;

import lombok.Data;

/**
 * 统一响应结果封装类
 *
 * 【这是什么？】
 * VO（View Object）是返回给前端的数据对象。
 * Result类用于统一封装API响应格式。
 *
 * 【为什么需要统一格式？】
 * 前端需要知道：请求是否成功？返回什么数据？错误信息是什么？
 *
 * 统一格式后，前端可以这样处理：
 * {
 *   "code": 200,      ← 状态码（判断成功/失败）
 *   "message": "成功", ← 提示信息
 *   "data": {...}     ← 实际数据
 * }
 *
 * 【运行逻辑】
 * 1. Controller调用Result.success(data)
 * 2. Result创建一个响应对象，设置code=200
 * 3. Controller返回这个Result对象
 * 4. Spring自动把对象转成JSON字符串
 * 5. 前端收到JSON响应
 *
 * 【前端处理示例】
 * fetch('/api/users')
 *   .then(res => res.json())
 *   .then(result => {
 *     if (result.code === 200) {
 *       console.log(result.data);  // 处理数据
 *     } else {
 *       alert(result.message);     // 显示错误
 *     }
 *   });
 */

/**
 * @Data - Lombok注解
 *
 * 自动生成：
 * - getter/setter（前端需要访问code、message、data）
 * - toString（日志打印时方便查看）
 */
@Data
public class Result<T> {  // <T>是泛型，表示data可以是任意类型

    /**
     * 状态码字段
     *
     * 【常用值】
     * 200 - 成功
     * 400 - 请求参数错误
     * 401 - 未登录/认证失败
     * 403 - 无权限
     * 500 - 服务器内部错误
     *
     * 【Integer类型】
     * Integer是int的包装类，可以为null
     */
    private Integer code;

    /**
     * 消息字段
     *
     * 【作用】告诉用户发生了什么
     * 成功："操作成功"
     * 失败："用户不存在"、"密码错误"
     *
     * 【String类型】
     * 字符串，最常用的类型
     */
    private String message;

    /**
     * 数据字段
     *
     * 【泛型<T>】
     * T表示任意类型，创建对象时指定
     * Result<User>        - data是单个用户对象
     * Result<List<User>>  - data是用户列表
     * Result<String>      - data是字符串消息
     *
     * 【为什么用泛型？】
     * 一个Result类可以封装各种类型的数据
     * 不需要为每种数据类型写不同的Result类
     */
    private T data;

    /**
     * 成功响应方法（带数据）
     *
     * 【这是什么？】
     * static静态方法，可以直接调用，不需要创建对象
     * Result.success(user) ← 直接调用
     *
     * 【泛型<T>】
     * 方法签名：<T>表示这是泛型方法
     * 返回值：Result<T>，T与参数data的类型一致
     * 参数：T data，可以是任意类型的数据
     *
     * 【运行逻辑】
     * 1. Controller调用：Result.success(userList)
     * 2. 方法创建Result对象（new Result<>())
     * 3. 设置code=200, message="操作成功", data=userList
     * 4. 返回Result对象给Controller
     * 5. Controller返回给前端
     * 6. 前端收到：{"code":200,"message":"操作成功","data":[...]}
     *
     * 【使用示例】
     * return Result.success(user);           // 单个用户
     * return Result.success(userList);       // 用户列表
     * return Result.success("删除成功");     // 字符串消息
     */
    public static <T> Result<T> success(T data) {

        // 创建Result对象（泛型实例）
        // new Result<>() ← 空的<>让Java自动推断类型
        Result<T> result = new Result<>();

        // 设置状态码为200（HTTP成功状态码）
        result.setCode(200);

        // 设置消息
        result.setMessage("操作成功");

        // 设置数据（传入的参数）
        result.setData(data);

        // 返回封装好的结果对象
        return result;
    }

    /**
     * 成功响应方法（无数据）
     *
     * 【作用】有些操作不需要返回数据，只返回成功状态
     * 例如：删除操作，只告诉用户"删除成功"即可
     *
     * 【运行逻辑】
     * 调用上面的success方法，data传null
     * Result.success(null) → {"code":200,"message":"操作成功","data":null}
     *
     * 【使用示例】
     * return Result.success();  // 删除成功时使用
     */
    public static <T> Result<T> success() {

        // 调用上面的success方法，data参数传null
        // 方法重载：同名方法，参数不同
        return success(null);
    }

    /**
     * 失败响应方法
     *
     * 【参数】message - 错误信息，告诉用户为什么失败
     *
     * 【运行逻辑】
     * 1. Controller调用：Result.fail("用户不存在")
     * 2. 方法创建Result对象
     * 3. 设置code=500, message="用户不存在"
     * 4. 返回Result对象
     * 5. 前端收到：{"code":500,"message":"用户不存在","data":null}
     *
     * 【使用示例】
     * if (user == null) {
     *     return Result.fail("用户不存在");
     * }
     */
    public static <T> Result<T> fail(String message) {

        // 创建Result对象
        Result<T> result = new Result<>();

        // 设置状态码为500（服务器错误）
        result.setCode(500);

        // 设置错误消息（传入的参数）
        result.setMessage(message);

        // data不设置，默认为null
        // 失败时一般不返回数据

        // 返回结果对象
        return result;
    }

    /**
     * 失败响应方法（自定义状态码）
     *
     * 【参数】
     * code    - 自定义状态码（例如400、401、403）
     * message - 错误信息
     *
     * 【什么时候用？】
     * 不同错误类型用不同状态码：
     * - 400：参数错误（前端传错参数）
     * - 401：未登录（需要先登录）
     * - 403：无权限（登录了但不能访问）
     *
     * 【使用示例】
     * return Result.fail(401, "请先登录");
     * return Result.fail(403, "无权限访问");
     */
    public static <T> Result<T> fail(Integer code, String message) {

        // 创建Result对象
        Result<T> result = new Result<>();

        // 设置自定义状态码
        result.setCode(code);

        // 设置错误消息
        result.setMessage(message);

        // 返回结果对象
        return result;
    }

    // 类结束
}