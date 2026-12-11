@file:OptIn(ExperimentalWasmJsInterop::class)

package io.github.kotlinmania.treesitterbash

// Hide Node.js `require` from webpack's static browser scanner (AGENTS.md §10).
@JsFun(
    "() => { if (typeof globalThis.__km_napi_treesitterbash !== 'undefined') return globalThis.__km_napi_treesitterbash !== null; if (typeof process === 'undefined' || !process.versions || !process.versions.node) { globalThis.__km_napi_treesitterbash = null; return false; } var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) { globalThis.__km_napi_treesitterbash = null; return false; } try { globalThis.__km_napi_treesitterbash = req('@kotlinmania/treesitterbash-native-bindings'); return true; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-treesitterbash/index.js', 'kotlin/node-treesitterbash/index.js', 'src/js/node-treesitterbash/dist/index.js', 'treesitterbash_native.node', 'build/node-ffi/treesitterbash_native.node', 'build/node-ffi/release/treesitterbash_native.node', 'build/node-ffi/debug/treesitterbash_native.node', 'src/js/node-treesitterbash/build/Release/treesitterbash_native.node', 'src/js/node-treesitterbash/build/Debug/treesitterbash_native.node', 'src/js/node-treesitterbash/dist/build/Release/treesitterbash_native.node', 'src/js/node-treesitterbash/dist/build/Debug/treesitterbash_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { globalThis.__km_napi_treesitterbash = req(c); return true; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } globalThis.__km_napi_treesitterbash = null; return false; }",
)
private external fun initTreeSitterBashNapiAddon(): Boolean

@JsFun("() => BigInt.asIntN(64, globalThis.__km_napi_treesitterbash.nativeLanguageAddress()).toString()")
private external fun wasmTreeSitterBashNativeLanguageAddress(): String

internal val treeSitterBashNapiAvailable: Boolean = initTreeSitterBashNapiAddon()

internal actual fun nativeLanguagePointer(): Long {
    if (!treeSitterBashNapiAvailable) {
        throw UnsupportedOperationException(
            "tree-sitter-bash N-API addon is only available in Node.js environments.",
        )
    }
    return wasmTreeSitterBashNativeLanguageAddress().toLong()
}
