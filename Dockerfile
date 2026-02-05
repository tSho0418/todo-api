
# 開発用イメージ
FROM gradle:8-jdk17 AS dev
WORKDIR /app

# ソースコードをコピー（初回ビルド用）
COPY . .

# bootRunで起動（ホットリロード有効）
CMD ["gradle", "bootRun"]