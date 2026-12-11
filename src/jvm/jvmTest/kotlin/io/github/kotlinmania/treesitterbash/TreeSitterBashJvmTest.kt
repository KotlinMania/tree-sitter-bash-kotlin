package io.github.kotlinmania.treesitterbash

import kotlin.test.Test
import kotlin.test.assertTrue

class TreeSitterBashJvmTest {
    @Test
    fun loadsNativeGrammarViaJni() {
        assertTrue(treeSitterBash() != 0L, "treeSitterBash() must return a non-zero TSLanguage pointer via JNI")
        assertTrue(TreeSitterBashJniBridge.nativeAbiVersion() > 0, "nativeAbiVersion() must be positive")
        assertTrue(TreeSitterBashJniBridge.nativeSymbolCount() > 0, "nativeSymbolCount() must be positive")
        assertTrue(TreeSitterBashJniBridge.nativeTokenCount() > 0, "nativeTokenCount() must be positive")
        assertTrue(TreeSitterBashJniBridge.nativeFieldCount() > 0, "nativeFieldCount() must be positive")
    }
}
