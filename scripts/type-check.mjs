import { generateEnvConfig } from './generate-env-config.mjs';
import { runMvn } from './run-mvn.mjs';

generateEnvConfig();
runMvn(['test-compile']);
