# Java Greeting Demo

一个最小的 Java 17 命令行项目，用来演示如何把本地代码完整地提交并推送到 GitHub。

远程仓库：<https://github.com/Dyy3620/java-greeting-demo>

## 功能

- 根据命令行参数输出问候语
- 参数为空时默认问候 `World`
- 使用 JUnit 5 编写单元测试
- 自带 GitHub Actions 持续集成配置

## 环境要求

- JDK 17 或更高版本
- Maven 3.8 或更高版本

检查环境：

```bash
java -version
mvn -version
```

## 快速开始

```bash
# 运行测试
mvn clean test

# 打包
mvn clean package

# 运行
java -jar target/greeting-demo-1.0.0.jar
java -jar target/greeting-demo-1.0.0.jar 小明
```

预期输出：

```text
Hello, World!
Hello, 小明!
```

查看帮助：

```bash
java -jar target/greeting-demo-1.0.0.jar --help
```

## 项目结构

```text
.
├── .github/workflows/ci.yml              # GitHub Actions 构建配置
├── .gitignore                            # 忽略构建产物和 IDE 文件
├── pom.xml                               # Maven 项目配置
├── README.md
└── src
    ├── main/java/com/example/greeting
    │   ├── Greeter.java                  # 问候语逻辑
    │   └── GreetingApp.java              # 程序入口
    └── test/java/com/example/greeting
        └── GreeterTest.java              # 单元测试
```

## 提交到远程仓库

```bash
git add .
git commit -m "feat: add Java greeting demo"
git branch -M main
git remote add origin https://github.com/Dyy3620/java-greeting-demo.git
git push -u origin main
```

推送到 Gitee 时，只需把 `origin` 换成对应的 Gitee 仓库地址即可。

## 许可证

本项目仅用于学习与演示。
