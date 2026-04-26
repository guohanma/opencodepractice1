# Demo Project

Spring Boot + Spring MVC REST API

## Build

```bash
mvn package -DskipTests
```

## Run

```bash
java -cp "target/demo-1.0.0.jar:target/lib/*" com.example.demo.DemoApplication
```

## API

- `GET /api/users` - 获取用户列表
- `GET /api/user/{id}` - 获取单个用户
- `POST /api/user` - 创建用户
- `PUT /api/user` - 更新用户
- `DELETE /api/user/{id}` - 删除用户