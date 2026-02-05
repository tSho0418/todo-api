# 設計

## Todoリスト

### 要件

- タスクを管理できる
- タスクの優先度がわかる
- 中長期的な目標に短期的な目標がネストされている
  - 短期的な目標をすべて完了すると中長期的な目標も完了となる
- プログレスバーで視覚化

### API設計

REST API

- GET /api/tasks ...すべてのタスクを取得
- GET /api/task/id ...単一のタスクを取得
- POST /api/tasks ...タスクの登録
- PUT /api/task/id ...タスクの変更
- DELETE /api/task/id ... タスクの削除（完了）

### DB設計

taskテーブル

| カラム | 型 | 制約 |
| ---------- | -------- | ----------- |
| id | int | primaryKey, autoIncrement, allowNull(false) |
| title | String | allowNull(false) |
| description | String | allowNull(true) |
| priority | int | min:1, max:3 , allowNull(false), defaultValue=1 |
| deadline | date | allowNull(false) |
| belongsTo | int | allowNull(false), defaultValue=null |

### 技術選定

バックエンド

- Spring Boot
- Spring Data JPA
- Postgres

フロントエンド

- Next.js
- zod
