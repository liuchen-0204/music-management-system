# 🎵 音乐管理系统（Music Management System）

基于 **Spring Boot 3.1 + Java 17 + Thymeleaf + Spring Data JPA + H2 数据库** 的 Web 版音乐收藏管理系统。支持歌曲的录入、编辑、删除、按歌名 / 艺术家 / 流派搜索，并提供一个粉色系、带交互动画的前端页面。

---

## ✨ 功能特性

- **音乐档案管理**：新增、编辑、删除歌曲记录。
- **多维度搜索**：支持按歌曲名、艺术家、流派模糊查询（忽略大小写）。
- **完整字段记录**：歌名、艺术家、专辑、发行年份、流派、时长（秒）、1–5 星评分、备注、添加日期。
- **评分展示**：星级评分直观展示。
- **交互式前端**：表单焦点高亮、卡片展开动画、操作提示消息、搜索框自动聚焦等。
- **内嵌 H2 数据库**：开箱即用，无需单独安装数据库；可通过 H2 控制台直接查看数据。
- **自动记录添加日期**：新音乐保存时自动写入当前日期。

---

## 🛠️ 技术栈

| 分层    | 技术                                                                                    |
| ----- | ------------------------------------------------------------------------------------- |
| 后端框架  | Spring Boot 3.1.0                                                                     |
| 开发语言  | Java 17                                                                               |
| Web 层 | Spring MVC（Thymeleaf 模板引擎）                                                            |
| 持久层   | Spring Data JPA（Hibernate）                                                            |
| 数据库   | H2 Database（内存模式）                                                                     |
| 简化代码  | Lombok                                                                                |
| 前端    | HTML + CSS（`static/css/style.css`）+ 原生 JavaScript（`static/js/app.js`），Font Awesome 图标 |
| 构建工具  | Maven                                                                                 |

---

## 📁 项目结构

```
music-management-system/
├── pom.xml                                  # Maven 依赖与构建配置
├── mvnw / mvnw.cmd                          # Maven Wrapper（Linux / Windows）
├── src/
│   ├── main/
│   │   ├── java/com/music/
│   │   │   ├── MusicApplication.java        # Spring Boot 启动类
│   │   │   ├── model/Music.java             # 音乐实体类（JPA 映射）
│   │   │   ├── repository/MusicRepository.java  # 数据访问层（JPA Repository）
│   │   │   ├── service/MusicService.java    # 业务逻辑层
│   │   │   └── controller/MusicController.java # Web 控制层（页面路由）
│   │   └── resources/
│   │       ├── application.properties       # 服务端口、数据库、JPA、Thymeleaf 配置
│   │       ├── templates/index.html         # 主页面（Thymeleaf 模板）
│   │       └── static/
│   │           ├── css/style.css
│   │           ├── js/app.js
│   │           └── favicon.ico
│   └── test/java/...                        # 单元测试
└── target/                                  # 编译输出（构建后生成）
```

### 分层说明（典型 MVC 结构）

- **Model（实体层）**：`Music.java` 对应数据库 `music` 表，使用 `@Entity`、`@Data` 等注解。
- **Repository（持久层）**：`MusicRepository.java` 继承 `JpaRepository`，内置增删改查，并声明按艺术家 / 歌名 / 流派的模糊查询方法。
- **Service（业务层）**：`MusicService.java` 封装对 Repository 的调用，供 Controller 使用。
- **Controller（控制层）**：`MusicController.java` 处理页面请求与表单提交，返回 Thymeleaf 视图。

---

## 🗃️ 数据模型（Music 实体）

| 字段                | 类型        | 说明                |
| ----------------- | --------- | ----------------- |
| `id`              | Long      | 主键，自增             |
| `title`           | String    | 歌曲名称（必填）          |
| `artist`          | String    | 艺术家（必填）           |
| `album`           | String    | 专辑名称              |
| `releaseYear`     | Integer   | 发行年份              |
| `genre`           | String    | 流派（流行 / 摇滚 / 古典等） |
| `durationSeconds` | Integer   | 时长（秒）             |
| `rating`          | Integer   | 评分，1–5            |
| `notes`           | String    | 备注（长文本）           |
| `addedDate`       | LocalDate | 添加日期，保存时自动写入当天    |

---

## 🔗 Web 接口路由

| 请求方式 | 路径                                          | 说明               |
| ---- | ------------------------------------------- | ---------------- |
| GET  | `/`                                         | 首页，展示全部音乐收藏与添加表单 |
| POST | `/add`                                      | 提交新增音乐           |
| GET  | `/edit/{id}`                                | 进入某首音乐的编辑状态      |
| POST | `/update`                                   | 提交更新后的音乐信息       |
| GET  | `/delete/{id}`                              | 删除指定音乐（前端二次确认）   |
| GET  | `/search?query=关键词&type=title/artist/genre` | 按指定类型搜索          |

> 应用上下文路径为 `/music`，因此页面完整地址为 `http://localhost:8080/music/`。

---

## 🚀 快速开始

### 环境要求

- JDK 17 及以上
- Maven 3.8+（或直接使用项目自带的 `mvnw` / `mvnw.cmd`，无需本地安装 Maven）

### 1. 克隆 / 打开项目

```bash
cd music-management-system
```

### 2. 启动应用

**方式一：使用 Maven Wrapper（推荐，无需预装 Maven）**

macOS / Linux：

```bash
./mvnw spring-boot:run
```

Windows：

```bash
mvnw.cmd spring-boot:run
```

**方式二：使用本地 Maven**

```bash
mvn spring-boot:run
```

### 3. 访问系统

启动成功后，控制台输出：

```
========================================
音乐管理系统已启动!
访问地址: http://localhost:8080/music/
========================================
```

浏览器打开：

- 音乐管理页面：<http://localhost:8080/music/>
- H2 数据库控制台：<http://localhost:8080/music/h2-console>
  - JDBC URL：`jdbc:h2:mem:musicdb`
  - 用户名：`sa`
  - 密码：（留空）

### 4. 打包成可执行 Jar（可选）

```bash
mvn clean package
java -jar target/music-management-system-1.0.0.jar
```

---

## ⚙️ 主要配置（`application.properties`）

```properties
# 服务端口与上下文路径
server.port=8080
server.servlet.context-path=/music

# H2 内存数据库（重启后数据清空，适合演示与开发）
spring.datasource.url=jdbc:h2:mem:musicdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# H2 控制台
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Thymeleaf
spring.thymeleaf.cache=false
spring.thymeleaf.encoding=UTF-8
```

> 说明：当前使用 H2 **内存数据库**，应用重启后已有数据会重置。如需持久化存储，可将 `spring.datasource.url` 改为 H2 文件模式，或切换为 MySQL / PostgreSQL 等外部数据库并引入对应驱动依赖。

---

## 👥 项目成员

刘晨

---

## 📝 备注

- 本项目为课程实践 / 作业性质的 Web 管理系统，代码遵循标准 Spring Boot 分层结构，便于二次扩展。
- 后续可扩展方向：用户登录与权限管理、音乐文件 / 封面上传、收藏歌单、数据持久化到 MySQL、RESTful API 与前后端分离等。
