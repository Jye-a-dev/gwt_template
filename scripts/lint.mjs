import { spawnSync } from 'node:child_process';
import path from 'node:path';
import { fileURLToPath } from 'node:url';
import { generateEnvConfig } from './generate-env-config.mjs';
import { runMvn } from './run-mvn.mjs';

const rootDir = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');
const isWindows = process.platform === 'win32';
const prettier = path.join(
  rootDir,
  'node_modules',
  '.bin',
  isWindows ? 'prettier.cmd' : 'prettier',
);

generateEnvConfig();
runMvn(['spotless:check']);

const result = spawnSync(prettier, ['--check', '**/*.{html,css,json,mjs,md}'], {
  cwd: rootDir,
  stdio: 'inherit',
  shell: isWindows,
});
if (result.status !== 0) {
  process.exit(result.status ?? 1);
}
