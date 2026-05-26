
# 共享自习室系统

基于 `RuoYi-Vue 3.9.1` 二次开发的共享自习室管理系统，围绕学习室运营场景实现了学习室管理、区域与座位管理、预约规则配置、学习打卡、积分体系、社区互动、用户中心和统计分析等功能。项目采用前后端分离架构，后端基于 Spring Boot，前端基于 Vue 2 与 Element UI，适合课程设计、毕业设计、教学演示或中小型共享自习室业务原型。

## 项目概述

当前仓库在标准若依后台能力之上，扩展了一套完整的共享自习室业务模块，已包含以下核心场景：

- 学习室管理：维护学习室编号、名称、房间类型、楼层、面积、容量、开放时间和状态
- 区域与座位管理：支持按学习室划分座位区域、批量生成座位、区分普通座/靠窗座/VIP 座，并查看座位占用情况
- 预约管理：按日期、时间段和座位类型查询可用座位，完成预约、取消、签到和签退
- 预约规则配置：支持限制预约天数、单次时长、每日次数、取消截止时间、迟到扣分和缺席扣分
- 学习打卡与积分：支持每日打卡、连续打卡统计、预约积分累计、积分增减和积分记录追踪
- 社区互动：支持发帖、评论、点赞、经验分享、学习打卡交流
- 用户中心：提供“我的预约”“我的打卡”“我的积分”等个人视图
- 数据统计：展示预约趋势、打卡趋势、学习室预约统计、时段预约分布、使用率和排行榜

## 技术栈

### 后端

| 技术 | 版本/说明 |
| --- | --- |
| Java | `1.8` |
| Spring Boot | `2.5.15` |
| Spring Security | 权限认证与访问控制 |
| JWT | 登录令牌认证 |
| MyBatis | 数据访问层 |
| Druid | 数据源连接池 |
| Redis | 缓存与会话辅助 |
| Quartz | 定时任务调度 |
| PageHelper | 分页插件 |
| Swagger / Springfox | 接口文档能力 |
| Maven | 多模块构建管理 |

### 前端

| 技术 | 版本/说明 |
| --- | --- |
| Vue | `2.6.12` |
| Vue CLI | `4.4.6` |
| Element UI | `2.15.14` |
| Vue Router | `3.4.9` |
| Vuex | `3.6.0` |
| Axios | 接口请求 |
| ECharts | 统计图表 |
| Sass | 样式预处理 |

## 项目结构

```text
shared-study-room
├── bin                  # Windows 构建/清理/运行辅助脚本
├── doc                  # 项目文档与 README 截图资源
├── ruoyi-admin          # Web 服务入口、控制器、配置文件
├── ruoyi-common         # 通用工具与基础封装
├── ruoyi-framework      # 安全、日志、权限、Redis 等基础框架
├── ruoyi-generator      # 代码生成模块
├── ruoyi-quartz         # 定时任务模块
├── ruoyi-system         # 系统服务与共享自习室业务实现
├── ruoyi-ui             # Vue 2 前端项目
├── sql                  # 数据库初始化脚本
├── pom.xml              # Maven 父工程
├── ry.bat               # Windows 下的 Jar 管理脚本
└── ry.sh                # Linux 下的 Jar 管理脚本
```

## 业务模块拆分

| 模块 | 前端视图 | 后端入口 | 说明 |
| --- | --- | --- | --- |
| 统计分析 | `ruoyi-ui/src/views/studyroom/statistics` | `StudyRoomStatisticsController` | 预约趋势、打卡趋势、使用率、排行榜 |
| 学习室管理 | `ruoyi-ui/src/views/studyroom/room` | `StudyRoomController` | 学习室信息维护与座位查看 |
| 座位管理 | `ruoyi-ui/src/views/studyroom/seat` | `SeatController` | 座位详情、状态管理、批量新增 |
| 座位区域管理 | `ruoyi-ui/src/views/studyroom/area` | `SeatAreaController` | 区域编号、行列数、位置布局 |
| 预约管理 | `ruoyi-ui/src/views/studyroom/reservation` | `ReservationController` | 可用座位查询、预约、取消、签到、签退 |
| 预约规则配置 | `ruoyi-ui/src/views/studyroom/rule` | `ReservationRuleController` | 天数/时长/次数/扣分规则 |
| 积分管理 | `ruoyi-ui/src/views/studyroom/points` | `UserPointsController`、`PointsRecordController` | 积分同步、手动加减分、记录查询 |
| 学习打卡 | `ruoyi-ui/src/views/studyroom/my-checkin` | `StudyCheckinController` | 每日打卡、连续打卡与学习时长统计 |
| 社区互动 | `ruoyi-ui/src/views/studyroom/community` | `CommunityPostController`、`CommunityCommentController` | 发帖、评论、点赞、分享 |
| 用户中心 | `ruoyi-ui/src/views/studyroom/my-reservation`、`my-checkin`、`my-points` | 复用预约/积分/打卡接口 | 个人预约、个人积分、个人打卡视图 |

## 快速开始

### 环境要求

| 项目 | 要求 |
| --- | --- |
| JDK | `1.8` |
| Maven | `3.x` |
| Node.js | `>= 8.9`，仓库内 `volta` 锁定为 `18.12.0` |
| MySQL | 可用 MySQL 实例 |
| Redis | 默认配置为 `localhost:6379` |

### 1. 初始化数据库

创建数据库 `ry-vue`，然后执行初始化脚本：

```bash
mysql -u root -p ry-vue < sql/ry-vue.sql
```

### 2. 修改后端配置

按需调整以下配置文件中的数据库、Redis、上传目录等参数：

- [application-druid.yml](/E:/ai/shared-study-room/ruoyi-admin/src/main/resources/application-druid.yml)
- [application.yml](/E:/ai/shared-study-room/ruoyi-admin/src/main/resources/application.yml)

当前仓库内的默认开发配置为：

- MySQL：`jdbc:mysql://localhost:3306/ry-vue`
- 数据库账号：`root / root`
- Redis：`localhost:6379`
- 上传目录：`D:/ruoyi/uploadPath`
- 后端端口：`8080`

### 3. 启动后端

在项目根目录执行：

```bash
mvn clean package -DskipTests
java -jar ruoyi-admin/target/ruoyi-admin.jar
```

也可以使用仓库自带脚本：

- Windows 构建：`bin/package.bat`
- Windows 清理：`bin/clean.bat`
- Linux 运行管理：`./ry.sh start|stop|restart|status`
- Windows 运行管理：`ry.bat`

### 4. 启动前端

```bash
cd ruoyi-ui
npm install
npm run dev
```

前端开发服务器默认端口为 `80`，接口代理到 `http://localhost:8080`。

### 5. 访问系统

| 服务 | 地址 |
| --- | --- |
| 前端入口 | `http://localhost` |
| 后端接口 | `http://localhost:8080` |
| 登录页 | `http://localhost/login` |

当前仓库原始 `README.md` 中给出的体验账号为：`admin / admin123`。

## 界面截图

### 登录与管理端

| 登录页 | 统计分析 |
| --- | --- |
| <img src="doc/images/login.png" width="420" /> | <img src="doc/images/dashboard.png" width="420" /> |

| 学习室管理 | 座位管理 |
| --- | --- |
| <img src="doc/images/room-management.png" width="420" /> | <img src="doc/images/seat-management.png" width="420" /> |

| 预约管理 | 座位区域管理 |
| --- | --- |
| <img src="doc/images/reservation-page.png" width="420" /> | <img src="doc/images/area-management.png" width="420" /> |

| 预约规则配置 | 积分管理 |
| --- | --- |
| <img src="doc/images/rule-management.png" width="420" /> | <img src="doc/images/points-management.png" width="420" /> |

社区互动

<img src="doc/images/community-page.png" width="520" />

### 用户中心

| 我的预约 | 我的打卡 |
| --- | --- |
| <img src="doc/images/my-reservations.png" width="420" /> | <img src="doc/images/my-checkins.png" width="420" /> |

我的积分

<img src="doc/images/my-points.png" width="520" />

## 相关文档

- [若依环境使用手册.docx](/E:/ai/shared-study-room/doc/若依环境使用手册.docx)
- [sql/ry-vue.sql](/E:/ai/shared-study-room/sql/ry-vue.sql)
- [application.yml](/E:/ai/shared-study-room/ruoyi-admin/src/main/resources/application.yml)
- [application-druid.yml](/E:/ai/shared-study-room/ruoyi-admin/src/main/resources/application-druid.yml)

## 致谢

本项目基于 `RuoYi-Vue 3.9.1` 进行二次开发，感谢若依团队提供成熟的后台管理框架与工程化基础能力。

## 许可证

项目根目录附带 [LICENSE](/E:/ai/shared-study-room/LICENSE)，前端 `package.json` 也声明使用 `MIT` 协议。若用于课程设计或二次发布，建议保留原始开源说明并补充你自己的项目版权信息。

## 联系方式

<img src="doc/images/联系作者.jpg" width="260" />
