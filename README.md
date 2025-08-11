# Spring Boot + Spring Security + JWT + MyBatis + MySQL Demo

这是一个完整的Spring Boot项目示例，集成了Spring Security、JWT认证、MyBatis和MySQL数据库。

## 技术栈

- **Spring Boot 2.7.14** - 主框架
- **Spring Security** - 安全框架
- **JWT** - JSON Web Token认证
- **MyBatis** - ORM框架
- **MySQL** - 数据库
- **Maven** - 依赖管理

## 项目结构

```
src/main/java/com/zhenmaitang/clinic_sys/
├── config/                 # 配置类
│   └── SecurityConfig.java
├── controller/             # 控制器
│   ├── AuthController.java
│   └── UserController.java
├── dto/                   # 数据传输对象
│   ├── ApiResponse.java
│   ├── LoginRequest.java
│   ├── LoginResponse.java
│   └── UserRegistrationRequest.java
├── entity/                # 实体类
│   └── User.java
├── mapper/                # MyBatis Mapper接口
│   └── UserMapper.java
├── security/              # 安全相关
│   ├── CustomUserDetailsService.java
│   └── JwtAuthenticationFilter.java
├── service/               # 服务层
│   ├── AuthService.java
│   ├── UserService.java
│   └── impl/
│       ├── AuthServiceImpl.java
│       └── UserServiceImpl.java
├── util/                  # 工具类
│   └── JwtUtil.java
└── ClinicSystemApplication.java
```

## 功能特性

- ✅ 用户注册和登录
- ✅ JWT令牌认证
- ✅ 基于角色的权限控制（RBAC：`roles`、`user_roles` 表）
- ✅ 用户管理（CRUD操作）
- ✅ 密码加密存储
- ✅ 统一API响应格式
- ✅ 跨域支持

## 数据库设计

- `users`：用户基础信息
- `roles`：角色表（如 `ADMIN`、`USER`）
- `user_roles`：用户与角色多对多关联

初始化脚本位于 `src/main/resources/schema.sql`，包括：
- 创建数据库与三张表
- 预置两个角色（`ADMIN`/`USER`）
- 预置两个用户（`admin`/`user`）
- 建立默认的用户-角色关联

## 快速开始

### 1. 环境要求

- Java 8+
- Maven 3.6+
- MySQL 5.7+

### 2. 数据库配置

1. 创建MySQL数据库
2. 执行 `src/main/resources/schema.sql` 脚本
3. 修改 `application.yml` 中的数据库连接信息

### 3. 运行项目

```bash
mvn clean compile
mvn spring-boot:run
```

项目将在 `http://localhost:8080` 启动

### 4. 测试API

#### 健康检查
```bash
GET http://localhost:8080/api/auth/public/health
```

#### 用户注册
```bash
POST http://localhost:8080/api/auth/register
Content-Type: application/json

{
    "username": "testuser",
    "password": "password123",
    "email": "test@example.com",
    "fullName": "测试用户"
}
```

#### 用户登录
```bash
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
    "username": "admin",
    "password": "admin123"
}
```

#### 获取用户列表（需要ADMIN角色）
```bash
GET http://localhost:8080/api/users
Authorization: Bearer <your-jwt-token>
```

## 默认用户

- 管理员：`admin` / `admin123`
- 普通用户：`user` / `user123`

## 安全配置

- 使用JWT进行无状态认证
- 密码使用BCrypt加密
- 基于角色的访问控制
- CSRF保护已禁用（JWT场景下）
- 会话管理设置为无状态

## 注意事项

1. 生产环境中请修改JWT密钥
2. 数据库密码请使用强密码
3. 建议启用HTTPS
4. 根据实际需求调整JWT过期时间

## 许可证

MIT License 