import { execFileSync } from 'node:child_process';
import { readdir, readFile } from 'node:fs/promises';
import { fileURLToPath } from 'node:url';

const resources = new URL('../src/main/resources/', import.meta.url);
const files = (await readdir(resources)).filter(file => file.endsWith('.theme.json'));
if (!files.length) throw new Error('No themes found');

function checkDuplicateKeys(json, file) {
	const objects = [];
	for (const [token, quoted, colon] of json.matchAll(/("(?:[^"\\]|\\.)*")(\s*:)?|[{}]/g)) {
		if (token === '{') objects.push(new Set());
		if (token === '}') objects.pop();
		if (colon) {
			const key = JSON.parse(quoted);
			const keys = objects.at(-1);
			if (keys.has(key)) throw new Error(`${file}: duplicate key "${key}"`);
			keys.add(key);
		}
	}
}

const themes = [];
for (const file of files) {
	const json = await readFile(new URL(file, resources), 'utf8');
	let theme;
	try {
		theme = JSON.parse(json);
	} catch (error) {
		throw new SyntaxError(`${file}: ${error.message}`, { cause: error });
	}
	checkDuplicateKeys(json, file);
	if (typeof theme?.name !== 'string' || !theme.name.trim()) throw new Error(`${file}: missing theme name`);
	const scheme = file.replace(/\.theme\.json$/, '.xml');
	if (theme.editorScheme !== '/' + scheme) {
		throw new Error(`${file}: expected editorScheme to be "/${scheme}"`);
	}
	themes.push(file, theme.name, scheme);
}

execFileSync('java', ['scripts/ValidateSchemes.java', fileURLToPath(resources), ...themes], { stdio: 'inherit' });
