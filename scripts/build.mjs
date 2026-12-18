import { generateEnvConfig } from './generate-env-config.mjs';
import { runMvn } from './run-mvn.mjs';
import { buildCss } from './tailwind.mjs';

generateEnvConfig();
buildCss({ minify: true });
runMvn(['clean', 'package', '-DskipTests']);
