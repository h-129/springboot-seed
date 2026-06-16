# Spring Boot Seed 🌱

一个基于 Spring Boot 3.x 的快速开发脚手架，集成了常用的开发组件和最佳实践。开箱即用，让你能够快速启动新项目！

## ✨ 特性

- 🚀 **最新技术栈**: Spring Boot 3.5.15 + Java 17
- 🔐 **认证授权**: 集成 Sa-Token，支持多种登录方式（密码、微信、短信等）
- 💾 **数据库**: MyBatis-Plus + MySQL，支持逻辑删除、分页等
- 🔒 **安全**: BCrypt 密码加密，跨域配置
- 🛠️ **工具类**: 集成 Hutool 工具库，提供丰富的工具方法
- 💾 **Redis**: Jackson 序列化配置，数据以 JSON 格式存储
- 🎯 **策略模式**: 可扩展的登录策略设计，轻松添加新的登录方式
- 📦 **统一响应**: 统一的 Result 封装和全局异常处理
- ⚡ **快速开发**: 完善的工具类和配置，减少重复工作

## 🛠️ 技术栈

| 技术           | 版本     | 说明     |
|--------------|--------|--------|
| Spring Boot  | 3.5.15 | 核心框架   |
| Java         | 17     | 运行环境   |
| MyBatis-Plus | 3.5.15 | ORM 框架 |
| MySQL        | 8.3.0  | 数据库    |
| Sa-Token     | 1.45.0 | 权限认证   |
| Lombok       | -      | 简化代码   |
| Redis        | -      | 缓存中间件  |
| Hutool       | -      | Java 工具类库 |
| jBCrypt      | 0.4    | 密码加密   |

## 📦 项目结构

```
src/main/java/cn/okcl/seed/
├── common/              # 通用类（统一响应 Result）
├── config/              # 配置类（Sa-Token、CORS、MyBatis-Plus）
├── constants/           # 常量定义
├── controller/          # 控制器层
├── enums/               # 枚举类
├── exception/           # 异常类
├── factory/             # 工厂类（策略工厂）
├── handler/             # 处理器（全局异常处理）
├── mapper/              # Mapper 接口
├── model/               # 数据模型
│   ├── dto/             # 数据传输对象
│   ├── entity/          # 实体类
│   └── vo/              # 视图对象
├── service/             # 服务层
│   └── impl/            # 服务实现
├── strategy/            # 策略模式
│   └── impl/            # 具体策略实现
└── utils/               # 工具类
```

## 🚀 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+
- Redis 6.0+（可选）

### 配置检查清单

在运行项目前，请确保已完成以下配置：

- [ ] 已安装 JDK 17 并配置环境变量
- [ ] 已安装 MySQL 并创建数据库
- [ ] 已安装 Redis（可选）
- [ ] 已复制 `application-local.yml.example` 为 `application-local.yml`
- [ ] 已配置数据库连接信息（用户名、密码、数据库名）
- [ ] 已配置 Redis 连接信息（如果使用）

### 安装步骤

1. **克隆项目**

```bash
git clone https://github.com/h-129/springboot-seed.git
cd springboot-seed
```

2. **配置数据库和 Redis**

项目已提供配置示例文件，位于 `src/main/resources/application-local.yml.example`

**步骤：**

a. 复制示例配置文件：
```bash
cp src/main/resources/application-local.yml.example src/main/resources/application-local.yml
```

b. 修改 `application-local.yml` 中的配置：

```yaml
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    username: root              # 修改为你的数据库用户名
    password: your_password     # 修改为你的数据库密码
    url: jdbc:mysql://localhost:3306/your_database_name?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai&useSSL=false
  
  data:
    redis:
      host: localhost           # 修改为你的 Redis 地址
      port: 6379
      password:                 # 如果有密码则填写，没有则留空
      database: 0               # 使用的数据库编号
```

**注意事项：**
- ⚠️ `application-local.yml` 已被加入 `.gitignore`，不会提交到 Git，请妥善保管
- ⚠️ 如果不需要 Redis，可以注释掉 `spring.data.redis` 相关配置
- ⚠️ 首次使用需要创建数据库：`CREATE DATABASE your_database_name CHARACTER SET utf8mb4;`

4. **构建并运行**

```bash
mvn clean package
java -jar target/springboot-seed-0.0.1-SNAPSHOT.jar
```

或使用 Maven 直接运行：

```bash
mvn spring-boot:run
```

5. **访问接口**

默认端口：`8259`  
Context Path：`/api`

测试接口：`http://localhost:8259/api/user/login`

## 📖 核心功能说明

### 1. 多登录方式策略模式

项目采用策略模式支持多种登录方式，无需修改现有代码即可轻松扩展：

- 密码登录
- 微信登录
- 短信验证码登录
- 邮箱登录

**添加新登录方式只需 3 步：**

```java
// 1. 创建策略类
@Component
public class SmsLoginStrategy implements LoginStrategy {
    @Override
    public String getLoginType() {
        return "sms";
    }

    @Override
    public SysUser login(UserLoginDto dto) {
        // 实现短信登录逻辑
    }
}

// 2. 在枚举中添加类型
SMS("sms","短信验证码登录")

// 3. 完成！工厂自动注册
```

### 2. Sa-Token 认证

```java
// 登录
StpUtil.login(userId);

String token = StpUtil.getTokenValue();

// 校验登录
StpUtil.

checkLogin();

// 获取当前用户 ID
Long userId = StpUtil.getLoginIdAsLong();
```

### 3. Redis 配置与使用

项目已配置好 RedisTemplate，使用 Jackson 序列化，支持 JSON 格式存储：

```java
@Service
public class UserService {
    
    @Resource
    private RedisTemplate<String, Object> redisTemplate;
    
    // 存储数据
    public void save(String key, Object value) {
        redisTemplate.opsForValue().set(key, value);
    }
    
    // 获取数据
    public Object get(String key) {
        return redisTemplate.opsForValue().get(key);
    }
    
    // 设置过期时间
    public void saveWithExpire(String key, Object value, long seconds) {
        redisTemplate.opsForValue().set(key, value, seconds, TimeUnit.SECONDS);
    }
}
```

**Redis 中存储效果：**
```json
// Key: "user:1"
// Value: {
//   "@class": "cn.okcl.seed.model.entity.SysUser",
//   "id": 1,
//   "username": "admin",
//   "nickname": "管理员"
// }
```

### 4. Hutool 工具类使用

项目已集成 Hutool，可直接使用各种工具类：

```java
import cn.hutool.core.util.StrUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.crypto.digest.DigestUtil;

// 字符串工具
if (StrUtil.isNotBlank(str)) { ... }

// 日期工具
String dateStr = DateUtil.now();

// 加密工具
String md5 = DigestUtil.md5Hex(password);
```

更多 Hutool 用法请参考：[Hutool 官方文档](https://hutool.cn/docs/)

### 5. 统一响应格式

所有接口返回统一的 Result 格式：

```json
{
  "code": 200,
  "msg": "ok",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIs..."
  }
}
```

### 4. 全局异常处理

```java
// 业务异常
throw new BusinessException(ResultCode.BAD_REQUEST, "错误信息");

// 自动被全局异常处理器捕获并返回统一格式
```

## ⚙️ 配置说明

### 主要配置文件

- `application.yml` - 主配置文件（服务器端口、Sa-Token 等）
- `application-local.yml` - 本地环境配置（数据库、Redis）**（需自行创建，已忽略 Git）**
- `application-dev.yml` - 开发环境配置（可选）
- `application-prod.yml` - 生产环境配置（可选）

### 必须配置的项目

#### 1. 数据库配置

```yaml
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    username: root              # 数据库用户名
    password: your_password     # 数据库密码
    url: jdbc:mysql://localhost:3306/your_database?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai
```

**首次使用需要：**
```sql
CREATE DATABASE your_database_name CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

#### 2. Redis 配置（可选）

```yaml
spring:
  data:
    redis:
      host: localhost           # Redis 地址
      port: 6379                # Redis 端口
      password:                 # Redis 密码（如果有）
      database: 0               # 使用的数据库编号
```

如果不使用 Redis，可以注释掉以上配置。

#### 3. Sa-Token 配置

已在 `application.yml` 中配置好，可根据需要修改：

```yaml
sa-token:
  token-name: sa-token
  timeout: 2592000          # token 有效期 30 天
  is-concurrent: true       # 是否允许同时登录
  is-share: false           # 是否共用 token
  token-style: uuid         # token 风格
  is-read-header: true      # 从 header 读取 token
  is-read-cookie: false     # 不从 cookie 读取 token
```

### 配置示例

项目提供了配置示例文件：`src/main/resources/application-local.yml.example`

**使用方法：**
```bash
cp src/main/resources/application-local.yml.example src/main/resources/application-local.yml
# 然后编辑 application-local.yml 填入你的配置
```

⚠️ **重要提示**：`application-local.yml` 已被加入 `.gitignore`，不会提交到 Git，请妥善保管你的配置文件。

### Sa-Token 配置

```yaml
sa-token:
  token-name: sa-token
  timeout: 2592000          # token 有效期 30 天
  is-concurrent: true       # 允许同时登录
  is-share: false           # 每次登录新建 token
  token-style: uuid         # token 风格
  is-read-header: true      # 从 header 读取 token
```

## 🤝 贡献

欢迎提交 Issue 和 Pull Request！

## 📄 开源协议

本项目遵循 MIT 开源协议。详见 [LICENSE](LICENSE) 文件。

## 👨‍💻 作者

**野猪凌梦**

- GitHub: [@h-129](https://github.com/h-129)

## 🌟 Star History

如果这个项目对你有帮助，请给它一个 ⭐️！

---

**Happy Coding! 🎉**
