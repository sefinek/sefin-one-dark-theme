import { spawnSync } from 'node:child_process';

const task = process.argv[2];
if (!['buildPlugin', 'runIde', 'verifyPlugin'].includes(task)) throw new Error('Unknown Gradle task');

const result = process.platform === 'win32'
	? spawnSync('cmd.exe', ['/d', '/c', 'gradlew.bat', task], { stdio: 'inherit' })
	: spawnSync('./gradlew', [task], { stdio: 'inherit' });
if (result.error) throw result.error;
process.exitCode = result.status ?? 1;
