package io.github.kotlinmania.treesitterbash

import kotlin.test.Test
import kotlin.test.assertTrue

class TreeSitterBashNativeTest {
    @Test
    fun loadsNativeGrammarViaCinterop() {
        assertTrue(treeSitterBash() != 0L, "treeSitterBash() must return a non-zero TSLanguage pointer via cinterop")
    }
}
