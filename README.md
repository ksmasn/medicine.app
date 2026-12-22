# Medicine App

### 毎日の服薬記録

## 概要

日々の服薬管理
確実な記録・管理をサポート

日常的な服薬管理をデジタル化し、安心して過ごせるようにする。

- 薬品の登録
- 薬品の検索

シンプルな服薬管理アプリ



## ローカル環境での起動方法

./gradlewbootRun

## ER図

```
mermaid
erDiagram
 medicin  ||--o{ history : records
 medicine {
   int id PK
   string name
}

 history {
   int id PK
   int medicine_id FK
   date taken_date
}
```

## 主な技術

- Java
- Spring Boot
- HTML
- CSS


