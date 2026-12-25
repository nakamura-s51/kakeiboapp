DROP TABLE IF EXISTS records; -- （カテゴリーの番号を外部キーとしているため先に消す）
DROP TABLE IF EXISTS categories;

-- カテゴリー
CREATE TABLE categories (
  -- 番号
  id serial PRIMARY KEY,
  -- 名前（食費など）
  name VARCHAR(20) NOT NULL,
  -- INCOME（収入）か、EXPENSE（支出）か
  type VARCHAR(10) NOT NULL
);

-- 記録
CREATE TABLE records (
  -- 番号
  id serial PRIMARY KEY,
  -- 日付
  record_date date NOT NULL,
  -- カテゴリー（外部キー）
  category_id integer NOT NULL REFERENCES categories(id),
  -- 金額（円）
  amount  integer NOT NULL,
  -- メモ
  memo VARCHAR(100),
  -- 登録日時
  created_at timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  -- 更新日時
  updated_at timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP
);
