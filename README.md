# Medicine App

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