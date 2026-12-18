import { generateEnvConfig } from './generate-env-config.mjs';
import { runMvn } from './run-mvn.mjs';
import { startStaticServer } from './serve.mjs';
import { buildCss } from './tailwind.mjs';

const env = generateEnvConfig();
const port = Number.parseInt(env.PORT, 10);
if (!Number.isInteger(port) || port <= 0) {
  console.error(`Invalid PORT: ${env.PORT}`);
  process.exit(1);
}

buildCss({ minify: false });
runMvn(['-Pdev', 'package', '-DskipTests']);
startStaticServer({ port });
