package io.github.kotlinmania.treesitterbash

// Hide Node.js `require` from webpack's static browser scanner (AGENTS.md §10).
internal val treeSitterBashNapiAddon: dynamic =
    js(
        "(function() { if (typeof globalThis !== 'undefined' && typeof globalThis.__km_napi_treesitterbash !== 'undefined') return globalThis.__km_napi_treesitterbash; if (typeof process === 'undefined' || !process.versions || !process.versions.node) return null; var mod = process.getBuiltinModule ? process.getBuiltinModule('module') : (process.mainModule && process.mainModule.constructor); var req = (mod && mod.createRequire) ? mod.createRequire((process.cwd ? process.cwd() : '.') + '/package.json') : (process.mainModule ? process.mainModule.require : null); if (!req) return null; try { var pkg = req('@kotlinmania/treesitterbash-native-bindings'); if (typeof globalThis !== 'undefined') globalThis.__km_napi_treesitterbash = pkg; return pkg; } catch (_) {} var fs = req('fs'); var path = req('path'); var dir = process.cwd ? process.cwd() : '.'; var rels = ['node-treesitterbash/index.js', 'kotlin/node-treesitterbash/index.js', 'src/js/node-treesitterbash/dist/index.js', 'treesitterbash_native.node', 'build/node-ffi/treesitterbash_native.node', 'build/node-ffi/release/treesitterbash_native.node', 'build/node-ffi/debug/treesitterbash_native.node', 'src/js/node-treesitterbash/build/Release/treesitterbash_native.node', 'src/js/node-treesitterbash/build/Debug/treesitterbash_native.node', 'src/js/node-treesitterbash/dist/build/Release/treesitterbash_native.node', 'src/js/node-treesitterbash/dist/build/Debug/treesitterbash_native.node']; for (var d = 0; d < 8; d++) { for (var i = 0; i < rels.length; i++) { var c = path.resolve(dir, rels[i]); if (fs.existsSync(c)) { var loaded = req(c); if (typeof globalThis !== 'undefined') globalThis.__km_napi_treesitterbash = loaded; return loaded; } } var parent = path.dirname(dir); if (parent === dir) break; dir = parent; } if (typeof globalThis !== 'undefined') globalThis.__km_napi_treesitterbash = null; return null; })()",
    )

@Suppress("UNUSED_PARAMETER")
private fun readSignedAddressString(addon: dynamic): String =
    js("BigInt.asIntN(64, addon.nativeLanguageAddress()).toString()") as String

internal actual fun nativeLanguagePointer(): Long {
    val addon =
        treeSitterBashNapiAddon
            ?: throw UnsupportedOperationException(
                "tree-sitter-bash N-API addon is only available in Node.js environments.",
            )
    return readSignedAddressString(addon).toLong()
}
