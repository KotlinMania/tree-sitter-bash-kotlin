package io.github.kotlinmania.treesitterbash

import java.io.File

internal object TreeSitterBashJniBridge {
    init {
        loadNativeLibrary()
    }

    private fun loadNativeLibrary() {
        val mapped = System.mapLibraryName("treesitterbash_jni")
        val pathSep = System.getProperty("path.separator") ?: ":"
        val libPathProp = System.getProperty("java.library.path") ?: ""
        for (dirEntry in libPathProp.split(pathSep)) {
            if (dirEntry.isEmpty()) {
                continue
            }
            val candidate = File(dirEntry, mapped)
            if (candidate.isFile) {
                System.load(candidate.absolutePath)
                return
            }
        }
        System.loadLibrary("treesitterbash_jni")
    }

    @JvmStatic
    external fun nativeLanguageAddress(): Long

    @JvmStatic
    external fun nativeAbiVersion(): Int

    @JvmStatic
    external fun nativeSymbolCount(): Int

    @JvmStatic
    external fun nativeTokenCount(): Int

    @JvmStatic
    external fun nativeExternalTokenCount(): Int

    @JvmStatic
    external fun nativeFieldCount(): Int
}

internal actual fun nativeLanguagePointer(): Long = TreeSitterBashJniBridge.nativeLanguageAddress()
