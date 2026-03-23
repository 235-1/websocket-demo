# Traffic Data Real-Time System（后端说明）

## 一、项目简介

本项目是一个基于 Spring Boot 的实时数据系统，具备以下能力：

- 模拟生成流量数据（QPS、响应时间、区域等）
- 数据持久化到 MySQL 数据库
- 提供历史数据查询接口（HTTP）
- 提供实时数据推送（WebSocket）

系统适用于数据大屏、监控系统等实时可视化场景。

------

## 二、技术栈

- Java 17
- Spring Boot
- Spring WebSocket
- Spring JDBC（JdbcTemplate）
- MySQL 8.0
- Maven

------

## 三、环境要求

在部署前，请确保具备以下环境：

1. JDK 17
2. Maven 3.x
3. MySQL 8.0

------

## 四、项目结构说明

```
com.example.websocketdemo
├── controller        # 接口层（HTTP接口）
├── service           # 业务逻辑层（数据生成+推送）
├── dao               # 数据访问层（数据库操作）
├── model             # 实体类（数据模型）
└── config            # 配置类（WebSocket配置等）
```

------

## 五、数据库配置

### 1. 创建数据库

```
CREATE DATABASE traffic_db DEFAULT CHARACTER SET utf8mb4;
```

------

### 2. 创建数据表

```
USE traffic_db;

CREATE TABLE traffic_data (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    time VARCHAR(20),
    qps INT,
    response_time DOUBLE,
    region VARCHAR(50)
);
```

------

### 3. 配置数据库连接

修改 `application.yml` 或 `application.properties`：

```
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/traffic_db?useSSL=false&serverTimezone=UTC
    username: 你的用户名
    password: 你的密码
    driver-class-name: com.mysql.cj.jdbc.Driver
```

------

## 六、核心功能说明

### 1. 数据生成

系统会自动生成模拟数据：

- 时间（随机或当前时间）
- QPS（50 ~ 200）
- 响应时间（50 ~ 150 ms）
- 区域（北京、上海、广州、深圳）

------

### 2. 数据入库

生成的数据会自动写入数据库表 `traffic_data`。

------

### 3. 实时推送

系统通过 WebSocket 每隔一段随机时间（0.5s ~ 5s）推送数据。

------

## 七、接口说明

### 1. 获取历史数据

**请求方式：**

```
GET /traffic/list
```

**返回示例：**

```
[
  {
    "id": 1,
    "time": "12:10:01",
    "qps": 120,
    "responseTime": 56.32,
    "region": "北京"
  }
]
```

**用途：**

- 页面初始化
- 加载历史数据

------

## 八、WebSocket说明

### 1. 连接地址

```
ws://localhost:8080/ws

只需要
var socket = new SockJS('/ws');
stompClient = Stomp.over(socket);
```

------

### 2. 订阅主题

```
/topic/traffic

只需要
stompClient.subscribe('/topic/traffic', function (msg) {
        console.log("收到消息：", msg.body); 

        var data = JSON.parse(msg.body);
    });
```

------

### 3. 推送数据格式

```
{
  "time": "12:10:05",
  "qps": 135,
  "responseTime": 72.15,
  "region": "上海"
}
```

------

## 九、前端开发说明

前端需要完成以下功能：

### 1. 初始化数据  历史数据 查询100 条

调用接口：

```
GET /traffic/list
```

用于：

- 初始化图表
- 绘制历史趋势

------

### 2. 实时数据接收

使用 WebSocket：

- 连接：`ws://localhost:8080/ws`
- 订阅：`/topic/traffic`

------

### 3. 数据更新逻辑

前端需要：

- 接收数据后更新图表
- 保留一定数量的数据（如最近100条）
- 实现折线图动态滚动

------

## 十、前端推荐技术

- Vue 3
- Axios（接口调用）
- SockJS + Stomp.js（WebSocket）
- ECharts（数据可视化）

------

## 十一、启动步骤

### 1. 启动数据库

确保 MySQL 已启动并创建好数据库与表。

------

### 2. 修改配置

更新数据库连接信息。

------

### 3. 启动项目

在项目根目录执行： 在这个目录执行![77424106172](C:\Users\肖炳旭\AppData\Local\Temp\1774241061729.png)

```
mvn clean install
mvn spring-boot:run
```

或直接在 IDE 中运行主类。

------

### 4. 验证接口

访问：

```
http://localhost:8080/traffic/list
```

------

### 5. 验证 WebSocket

前端连接：

```
ws://localhost:8080/ws
```

------

## 十二、注意事项

1. 确保数据库字段类型与 Java 类型一致

2. WebSocket 必须使用 `/ws` 进行连接

3. WebSocket 需要配合 SockJS 和 Stomp 使用

4. 后端启动后会自动开始数据生成

5. 如修改代码，请重新编译并启动项目

   ```
   mvn clean install
   mvn spring-boot:run
   ```

   ​