# AGENTS.md

## Stack & Versions

- GWT `2.13.1` (`org.gwtproject:gwt` BOM, `gwt-user`, `gwt-dev`)
- Maven plugin: `net.ltgt.gwt.maven:gwt-maven-plugin` `1.3.0` (`packaging=gwt-app`)
- Elemental2: `com.google.elemental2:elemental2-dom` `1.4.0`
- Toolchain: OpenJDK 21 LTS (`.java-version`), Maven Wrapper `3.9.16`, Java client release/source level `17`
- Node tooling: Node 22+ (`.nvmrc`), Tailwind CSS `4.3.5` (`@tailwindcss/cli`), Prettier `3.10.3` + `prettier-plugin-tailwindcss` `0.8.1`, Spotless `3.12.0`

## Architecture Rules

- Keep `src/main/java/com/example/gwtapp/App.java` as a thin `EntryPoint`.
- Place shared primitives under `components/ui/`.
- Place feature code under `features/<name>/` with `api/`, `components/`, `schemas/`, `services/`, and `types/`.
- Never hardcode ports or URLs in Java; read them from generated `config/EnvConfig.java` (synced from `.env` by `scripts/generate-env-config.mjs`).
- GWT 2.13+ DevMode defaults to static file serving; use `npm run dev` / `npm run preview` (`scripts/serve.mjs`) bound to `PORT` from `.env` (default `5000`).

## Forbidden Patterns

- Do NOT use `com.google.gwt` Maven groupId or `org.codehaus.mojo:gwt-maven-plugin`.
- Do NOT add `tailwind.config.js` (use `@import "tailwindcss";` in `src/main/webapp/css/input.css`).
- Do NOT add Internet Explorer workarounds or legacy quirks.
- Do NOT modify `.env` / `.env.example` default `PORT=5000` for temporary testing; override via process env (`PORT=5003`).
- Do NOT add extra `.md`, `.log`, or `.txt` files outside `README.md`, `AGENTS.md`, `CLAUDE.md`, and `.github/pull_request_template.md`.

## Commands & Verification

- `npm run type-check`: generates `EnvConfig.java` and runs `mvnw test-compile`.
- `npm run lint`: generates `EnvConfig.java`, runs `mvnw spotless:check` and Prettier `--check`.
- `npm run format`: applies Spotless and Prettier formatting.
- `npm run build`: generates `EnvConfig.java`, compiles minified Tailwind CSS v4, runs `mvnw clean package -DskipTests`.
- `npm run dev`: builds CSS + GWT (`-Pdev`) and serves `target/gwt-template` on `PORT`.
- Follow Conventional Commits (enforced by Husky + Commitlint).
