import fs from 'node:fs';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

const rootDir = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');

export function loadEnv() {
  const env = {};
  for (const filename of ['.env.example', '.env']) {
    const filePath = path.join(rootDir, filename);
    if (!fs.existsSync(filePath)) continue;
    const lines = fs.readFileSync(filePath, 'utf8').split(/\r?\n/);
    for (const rawLine of lines) {
      const line = rawLine.trim();
      if (!line || line.startsWith('#')) continue;
      const eqIndex = line.indexOf('=');
      if (eqIndex <= 0) continue;
      const key = line.slice(0, eqIndex).trim();
      let value = line.slice(eqIndex + 1).trim();
      if (
        (value.startsWith('"') && value.endsWith('"')) ||
        (value.startsWith("'") && value.endsWith("'"))
      ) {
        value = value.slice(1, -1);
      }
      env[key] = value;
    }
  }
  return {
    PORT: process.env.PORT ?? env.PORT ?? '5000',
    APP_URL: process.env.APP_URL ?? env.APP_URL ?? 'http://localhost:5000',
    API_BASE_URL: process.env.API_BASE_URL ?? env.API_BASE_URL ?? 'http://localhost:8000/api',
    APP_NAME: process.env.APP_NAME ?? env.APP_NAME ?? 'GWT Template',
    APP_ENV: process.env.APP_ENV ?? env.APP_ENV ?? 'development',
  };
}

function escapeJavaString(value) {
  return String(value).replace(/\\/g, '\\\\').replace(/"/g, '\\"');
}

export function generateEnvConfig() {
  const env = loadEnv();
  const outPath = path.join(rootDir, 'src/main/java/com/example/gwtapp/config/EnvConfig.java');
  fs.mkdirSync(path.dirname(outPath), { recursive: true });
  const content = `package com.example.gwtapp.config;

/** Generated from .env by scripts/generate-env-config.mjs. Do not edit manually. */
public final class EnvConfig {

  public static final int PORT = ${Number.parseInt(env.PORT, 10) || 5000};
  public static final String APP_URL = "${escapeJavaString(env.APP_URL)}";
  public static final String API_BASE_URL = "${escapeJavaString(env.API_BASE_URL)}";
  public static final String APP_NAME = "${escapeJavaString(env.APP_NAME)}";
  public static final String APP_ENV = "${escapeJavaString(env.APP_ENV)}";

  private EnvConfig() {}
}
`;
  fs.writeFileSync(outPath, content, 'utf8');
  return env;
}

if (process.argv[1] && path.resolve(process.argv[1]) === fileURLToPath(import.meta.url)) {
  generateEnvConfig();
}
