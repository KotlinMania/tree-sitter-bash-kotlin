package io.github.kotlinmania.treesitterbash

import java.io.File
import java.nio.file.Files

internal object TreeSitterBashJniBridge {
    init {
        loadNativeLibrary()
    }

    private fun loadNativeLibrary() {
        val osRaw = System.getProperty("os.name", "").lowercase()
        val archRaw = System.getProperty("os.arch", "").lowercase()
        val hostPlatform =
            when {
                osRaw.contains("win") -> "windows"
                osRaw.contains("mac") || osRaw.contains("darwin") -> "macos"
                else -> "linux"
            }
        val hostArch =
            when {
                archRaw == "aarch64" || archRaw == "arm64" -> "aarch64"
                archRaw == "amd64" || archRaw == "x86_64" -> "x86_64"
                else -> archRaw
            }
        val libFileName =
            when (hostPlatform) {
                "windows" -> "treesitterbash_jni.dll"
                "macos" -> "libtreesitterbash_jni.dylib"
                else -> "libtreesitterbash_jni.so"
            }
        val pathSep = System.getProperty("path.separator", ":")
        val libPathProp = System.getProperty("java.library.path", "")
        for (dirEntry in libPathProp.split(pathSep)) {
            if (dirEntry.isEmpty()) {
                continue
            }
            val candidate = File(dirEntry, libFileName)
            if (candidate.isFile) {
                System.load(candidate.absolutePath)
                return
            }
        }
        val preferDebug =
            System.getProperty("kotlinmania.ffi.debug", "").equals("true", ignoreCase = true) ||
                System.getenv("KOTLINMANIA_FFI_DEBUG").let { it == "1" || it.equals("true", ignoreCase = true) }
        val resourcePaths =
            if (preferDebug) {
                listOf(
                    "io/github/kotlinmania/treesitterbash/native/$hostPlatform-$hostArch/debug/$libFileName",
                    "io/github/kotlinmania/treesitterbash/native/$hostPlatform-$hostArch/$libFileName",
                )
            } else {
                listOf(
                    "io/github/kotlinmania/treesitterbash/native/$hostPlatform-$hostArch/$libFileName",
                    "io/github/kotlinmania/treesitterbash/native/$hostPlatform-$hostArch/debug/$libFileName",
                )
            }
        val stream =
            resourcePaths.firstNotNullOfOrNull { path ->
                TreeSitterBashJniBridge::class.java.classLoader?.getResourceAsStream(path)
            }
        if (stream != null) {
            val suffix = "." + libFileName.substringAfterLast('.')
            val extracted = Files.createTempFile("treesitterbash_jni-", suffix).toFile()
            extracted.deleteOnExit()
            stream.use { input ->
                extracted.outputStream().use { output ->
                    input.copyTo(output)
                }
            }
            System.load(extracted.absolutePath)
            return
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
