# SmartScheduleApp (Java + SQLite)

一个用于手机端的智能日程提醒管理 App 框架，核心技术为 Java + SQLite。

## 当前框架包含

- Java 分层结构：`ui` / `data` / `reminder`
- SQLite 本地数据库（建表、CRUD）
- 提醒调度器（`AlarmManager`）+ 广播接收器（通知提醒）
- 基础主页和 ViewModel 骨架

## 包结构

- `com.example.smartschedule.data.model`：实体模型
- `com.example.smartschedule.data.db`：SQLite 数据库帮助类
- `com.example.smartschedule.data.repository`：数据访问和业务封装
- `com.example.smartschedule.reminder`：提醒调度和通知
- `com.example.smartschedule.ui.main`：主页面和 ViewModel

## 后续建议

1. 补充 `RecyclerView` 展示日程列表
2. 增加新增/编辑日程页面
3. 增加“智能提醒策略”模块（如根据用户习惯提前提醒）
4. 增加重复提醒规则（每天/每周）
5. 可选升级到 Room（仍基于 SQLite）
