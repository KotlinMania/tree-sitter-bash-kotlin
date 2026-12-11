package io.github.kotlinmania.treesitterbash

import kotlin.test.Test
import kotlin.test.assertTrue

class TreeSitterBashWasmJsTest {
    @Test
    fun loadsNativeGrammarViaNapiOnNode() {
        if (treeSitterBashNapiAvailable) {
            assertTrue(treeSitterBash() != 0L, "treeSitterBash() must return a non-zero TSLanguage pointer via N-API")
        }
    }
}
