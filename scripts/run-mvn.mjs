import { spawnSync } from 'node:child_process';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

const rootDir = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');

export function runMvn(args) {
  const isWindows = process.platform === 'win32';
  const mvnw = path.join(rootDir, isWindows ? 'mvnw.cmd' : 'mvnw');
  const result = spawnSync(mvnw, args, {
    cwd: rootDir,
    stdio: 'inherit',
    shell: isWindows,
  });
  if (result.error) {
    console.error(result.error);
    process.exit(1);
  }
  if (typeof result.status === 'number' && result.status !== 0) {
    process.exit(result.status);
  }
}

if (process.argv[1] && path.resolve(process.argv[1]) === fileURLToPath(import.meta.url)) {
  runMvn(process.argv.slice(2));
}
