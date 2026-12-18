import { spawnSync } from 'node:child_process';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

const rootDir = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..');

export function buildCss({ minify = false } = {}) {
  const isWindows = process.platform === 'win32';
  const cli = path.join(
    rootDir,
    'node_modules',
    '.bin',
    isWindows ? 'tailwindcss.cmd' : 'tailwindcss',
  );
  const args = ['-i', 'src/main/webapp/css/input.css', '-o', 'src/main/webapp/css/app.css'];
  if (minify) args.push('--minify');
  const result = spawnSync(cli, args, {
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
