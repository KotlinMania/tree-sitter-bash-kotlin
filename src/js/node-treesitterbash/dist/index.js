// Entry point for the tree-sitter-bash N-API native module.
// Shared between Kotlin/JS (nodeMain) and Kotlin/WASM (wasmJsMain via Node.js).

const platformMap = { darwin: 'macos', linux: 'linux', win32: 'windows' };
const archMap = { arm64: 'aarch64', x64: 'x86_64' };
const hostSlug =
    platformMap[process.platform] && archMap[process.arch]
        ? `${platformMap[process.platform]}-${archMap[process.arch]}`
        : null;

const preferDebug =
    process.env.KOTLINMANIA_FFI_DEBUG === '1' ||
    String(process.env.KOTLINMANIA_FFI_DEBUG || '').toLowerCase() === 'true';

const candidates = [];
if (hostSlug) {
    if (preferDebug) {
        candidates.push(`./prebuilds/${hostSlug}/debug/treesitterbash_native.node`);
        candidates.push(`./prebuilds/${hostSlug}/treesitterbash_native.node`);
    } else {
        candidates.push(`./prebuilds/${hostSlug}/treesitterbash_native.node`);
        candidates.push(`./prebuilds/${hostSlug}/debug/treesitterbash_native.node`);
    }
}
if (preferDebug) {
    candidates.push('./build/Debug/treesitterbash_native.node');
    candidates.push('./build/Release/treesitterbash_native.node');
} else {
    candidates.push('./build/Release/treesitterbash_native.node');
    candidates.push('./build/Debug/treesitterbash_native.node');
}

let loaded = null;
const errors = [];
for (const candidate of candidates) {
    try {
        loaded = require(candidate);
        break;
    } catch (err) {
        errors.push(`${candidate}: ${err.message}`);
    }
}
if (!loaded) {
    throw new Error(
        'Could not load treesitterbash_native addon. ' +
        'Run `npm install` or `node-gyp rebuild` in src/js/node-treesitterbash/dist directory.\n' +
        errors.join('\n')
    );
}
module.exports = loaded;
