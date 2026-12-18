# GWT Template

Mẫu dự án GWT (Google Web Toolkit) hiện đại dùng **GWT `2.13.1`** (`org.gwtproject`), **Elemental2 `1.4.0`**, **Tailwind CSS `4.3.5`**, chạy trên **Java 21 LTS** với **Maven Wrapper `3.9.16`** và các công cụ kiểm soát chất lượng tự động.

## Phiên bản chính

- **GWT BOM / artifacts**: `org.gwtproject:gwt` `2.13.1` (`gwt-user`, `gwt-dev`)
- **GWT Maven Plugin**: `net.ltgt.gwt.maven:gwt-maven-plugin` `1.3.0` (`packaging=gwt-app`)
- **Elemental2**: `com.google.elemental2:elemental2-dom` `1.4.0`
- **Spotless Maven Plugin**: `com.diffplug.spotless:spotless-maven-plugin` `3.12.0`
- **Maven Compiler / WAR Plugin**: `3.14.0` / `3.4.0`
- **Maven Wrapper**: Apache Maven `3.9.16` (`wrapperVersion=3.3.4`)
- **Tailwind CSS / CLI**: `tailwindcss` `4.3.5`, `@tailwindcss/cli` `4.3.5`
- **Prettier**: `prettier` `3.10.3`, `prettier-plugin-tailwindcss` `0.8.1`
- **Git hooks & Commitlint**: `husky` `9.1.7`, `lint-staged` `17.7.0`, `@commitlint/cli` `21.3.0`, `@commitlint/config-conventional` `21.3.0`

## Yêu cầu môi trường

- **JDK**: OpenJDK 21 LTS (xem `.java-version`). Toolchain chạy trên JDK 21; `maven.compiler.release` và GWT `sourceLevel` đặt ở mức `17` để tương thích đầy đủ với GWT `2.13.1` (records, switch expressions, pattern matching).
- **Node.js**: `>= 22` (xem `.nvmrc`) và `npm`.
- Không cần cài `mvn` toàn cục vì dự án đi kèm `mvnw` / `mvnw.cmd`.

## Bắt đầu nhanh (Quick Start)

```bash
npm install
cp .env.example .env
npm run dev
```

Mở trình duyệt tại `http://localhost:5000` (hoặc giá trị `PORT` trong `.env`).

> **Lưu ý GWT 2.13+**: `DevMode` mặc định chỉ phục vụ tệp tĩnh (Jetty 9 launcher cũ đã bị loại bỏ). `npm run dev` tự động đồng bộ `EnvConfig.java` từ `.env`, biên dịch Tailwind CSS v4 + module GWT (`-Pdev`) và phục vụ thư mục `target/gwt-template` qua Node HTTP server trên cổng `PORT`.

## Biến môi trường (`.env`)

| Biến           | Mặc định                    | Mô tả                                                    |
| -------------- | --------------------------- | -------------------------------------------------------- |
| `PORT`         | `5000`                      | Cổng HTTP cho `npm run dev` và `npm run preview`         |
| `APP_URL`      | `http://localhost:5000`     | URL gốc của ứng dụng, được đồng bộ vào `EnvConfig.java`  |
| `API_BASE_URL` | `http://localhost:8000/api` | URL gốc của backend API dùng bởi `ExampleApi`            |
| `APP_NAME`     | `GWT Template`              | Tên hiển thị ứng dụng                                    |
| `APP_ENV`      | `development`               | Nhãn môi trường (`development`, `staging`, `production`) |

Có thể ghi đè tạm thời cổng khi chạy bằng biến môi trường tiến trình (ví dụ PowerShell: `$env:PORT='5003'; npm run preview`) mà không cần sửa `.env`.

## Cấu trúc thư mục

```text
gwt_template/
├── .github/pull_request_template.md
├── .husky/
├── .mvn/wrapper/maven-wrapper.properties
├── .vscode/
├── scripts/
│   ├── build.mjs
│   ├── dev.mjs
│   ├── format.mjs
│   ├── generate-env-config.mjs
│   ├── lint.mjs
│   ├── preview.mjs
│   ├── run-mvn.mjs
│   ├── serve.mjs
│   ├── tailwind.mjs
│   └── type-check.mjs
├── src/
│   └── main/
│       ├── java/com/example/gwtapp/
│       │   ├── App.java
│       │   ├── components/ui/Badge.java
│       │   ├── config/EnvConfig.java      # Tự sinh từ .env (gitignored)
│       │   └── features/example/
│       │       ├── api/ExampleApi.java
│       │       ├── components/ExampleCard.java
│       │       ├── schemas/ExampleItemValidator.java
│       │       ├── services/ExampleService.java
│       │       └── types/ExampleItem.java
│       ├── resources/com/example/gwtapp/App.gwt.xml
│       └── webapp/
│           ├── css/input.css
│           └── index.html
├── AGENTS.md
├── CLAUDE.md
├── package.json
└── pom.xml
```

## Các lệnh `npm`

| Lệnh                 | Chức năng                                                                                    |
| -------------------- | -------------------------------------------------------------------------------------------- |
| `npm run dev`        | Sinh `EnvConfig.java`, build Tailwind CSS v4 (dev), chạy `mvnw -Pdev package`, mở server     |
| `npm run build`      | Sinh `EnvConfig.java`, build Tailwind CSS v4 (minify), chạy `mvnw clean package -DskipTests` |
| `npm run preview`    | Phục vụ bản build trong `target/gwt-template` trên cổng `PORT`                               |
| `npm run type-check` | Sinh `EnvConfig.java` và kiểm tra biên dịch Java (`mvnw test-compile`)                       |
| `npm run lint`       | Chạy `mvnw spotless:check` và `prettier --check`                                             |
| `npm run format`     | Tự động định dạng Java (Spotless / Google Java Format) và web/config/md (Prettier)           |

## Quy ước Commit (Conventional Commits)

Dự án sử dụng **Husky** + **lint-staged** + **Commitlint** (`@commitlint/config-conventional`):

```text
feat: add example filtering service
fix: handle missing root element gracefully
chore: update spotless plugin configuration
docs: update environment table in README
```
