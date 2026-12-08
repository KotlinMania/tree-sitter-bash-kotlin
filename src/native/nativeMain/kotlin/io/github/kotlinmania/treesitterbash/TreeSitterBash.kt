package io.github.kotlinmania.treesitterbash

import io.github.kotlinmania.treesitterbash.cinterop.treesitterbash_language
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.toLong

/** Resolve the grammar through the bundled Tree-sitter Bash C library. */
@OptIn(ExperimentalForeignApi::class)
internal actual fun nativeLanguagePointer(): Long = checkNotNull(treesitterbash_language()).rawValue.toLong()
