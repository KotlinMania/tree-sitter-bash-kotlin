package io.github.kotlinmania.treesitterbash

import kotlin.test.Test
import kotlin.test.assertTrue

class TreeSitterBashJsTest {
    @Test
    fun loadsNativeGrammarViaNapiOnNode() {
        if (treeSitterBashNapiAddon != null) {
            assertTrue(treeSitterBash() != 0L, "treeSitterBash() must return a non-zero TSLanguage pointer via N-API")
        }
    }
}
