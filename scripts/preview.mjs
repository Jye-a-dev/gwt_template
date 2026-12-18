import { loadEnv } from './generate-env-config.mjs';
import { startStaticServer } from './serve.mjs';

const env = loadEnv();
const port = Number.parseInt(env.PORT, 10);
if (!Number.isInteger(port) || port <= 0) {
  console.error(`Invalid PORT: ${env.PORT}`);
  process.exit(1);
}

startStaticServer({ port });
