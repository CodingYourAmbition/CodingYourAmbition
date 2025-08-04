# LocalDateTime格式化解决方案

## 问题描述
后端实体中的LocalDateTime类型变量返回给前端时格式为`2025-07-30T10:12:37`，中间带有T分隔符，需要处理成更友好的格式如`2025-07-30 10:12:37`。

## 解决方案

### 方法一：全局配置ObjectMapper（推荐）
**文件：** `DateTimeFormatConfig.java`

通过Spring配置全局的Jackson ObjectMapper，统一处理所有LocalDateTime的序列化格式。

**优点：** 
- 全局生效，一次配置处处使用
- 代码简洁，维护方便

**缺点：**
- 影响所有LocalDateTime字段
- 灵活性较差

### 方法二：自定义序列化器
**文件：** `CustomLocalDateTimeSerializer.java`

创建自定义的LocalDateTime序列化器，可以更灵活地控制序列化行为。

**优点：**
- 灵活可控
- 可以添加复杂的格式化逻辑

**缺点：**
- 需要在每个需要的字段上添加注解

### 方法三：注解方式格式化
**文件：** `UserEntity.java`

使用`@JsonFormat`注解或`@JsonSerialize`注解在实体字段上指定格式化方式。

**优点：**
- 精确控制每个字段的格式
- 支持不同字段使用不同格式

**缺点：**
- 需要在每个字段上添加注解
- 代码略显冗余

### 方法四：DTO转换方式（最推荐）
**文件：** `UserDTO.java`

在DTO层进行日期时间格式转换，将LocalDateTime转换为String。

**优点：**
- 完全控制返回给前端的数据格式
- 不影响实体类的设计
- 便于版本控制和API设计

**缺点：**
- 需要额外的DTO类
- 需要转换逻辑

### 方法五：配置文件方式
**文件：** `application.yml`

通过Spring Boot配置文件设置Jackson的日期时间格式。

**优点：**
- 配置简单
- 无需编写Java代码

**缺点：**
- 全局生效，灵活性差
- 配置项有限

## 使用示例

### Controller示例
**文件：** `UserController.java`

展示了如何在实际项目中使用这些解决方案。

### API测试

1. **获取单个用户（Entity方式）**
   ```
   GET /api/users/entity/1
   ```

2. **获取单个用户（DTO方式）**
   ```
   GET /api/users/dto/1
   ```

3. **获取用户列表**
   ```
   GET /api/users/list
   ```

4. **创建用户**
   ```
   POST /api/users/create
   Content-Type: application/json
   
   {
     "username": "新用户",
     "createTime": "2025-01-20 15:30:00",
     "birthDate": "1995-03-15"
   }
   ```

## 格式化效果对比

### 原始格式（带T）
```json
{
  "createTime": "2025-07-30T10:12:37"
}
```

### 格式化后
```json
{
  "createTime": "2025-07-30 10:12:37"
}
```

## 推荐方案

**生产环境推荐使用方法四（DTO转换）+ 方法一（全局配置）的组合：**

1. 使用DTO模式设计API接口，便于版本控制和数据格式管理
2. 配置全局ObjectMapper作为兜底方案
3. 对于特殊需求的字段，使用注解方式精确控制

这样既保证了代码的整洁性，又提供了足够的灵活性来应对各种业务需求。
