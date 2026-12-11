#ifndef _GNU_SOURCE
#define _GNU_SOURCE
#endif

#include <stdbool.h>
#include <stdint.h>

#if defined(__has_include)
#  if __has_include(<jni.h>)
#    include <jni.h>
#    define KM_HAS_JNI_H 1
#  endif
#endif

#ifndef KM_HAS_JNI_H
typedef uint8_t jboolean;
typedef int8_t jbyte;
typedef uint16_t jchar;
typedef int16_t jshort;
typedef int32_t jint;
typedef int64_t jlong;
typedef float jfloat;
typedef double jdouble;
typedef jint jsize;
typedef void* jobject;
typedef jobject jclass;
typedef const void* JNIEnv;
#ifdef _WIN32
#  define JNIEXPORT __declspec(dllexport)
#  define JNICALL __stdcall
#else
#  define JNIEXPORT __attribute__((visibility("default")))
#  define JNICALL
#endif
#endif

#include "treesitterbash_wrapper.c"

JNIEXPORT jlong JNICALL Java_io_github_kotlinmania_treesitterbash_TreeSitterBashJniBridge_nativeLanguageAddress(
    JNIEnv* km_env,
    jclass km_clazz
) {
    (void)km_env;
    (void)km_clazz;
    return (jlong)(uintptr_t)treesitterbash_language();
}

JNIEXPORT jint JNICALL Java_io_github_kotlinmania_treesitterbash_TreeSitterBashJniBridge_nativeAbiVersion(
    JNIEnv* km_env,
    jclass km_clazz
) {
    (void)km_env;
    (void)km_clazz;
    return (jint)treesitterbash_abi_version();
}

JNIEXPORT jint JNICALL Java_io_github_kotlinmania_treesitterbash_TreeSitterBashJniBridge_nativeSymbolCount(
    JNIEnv* km_env,
    jclass km_clazz
) {
    (void)km_env;
    (void)km_clazz;
    return (jint)treesitterbash_symbol_count();
}

JNIEXPORT jint JNICALL Java_io_github_kotlinmania_treesitterbash_TreeSitterBashJniBridge_nativeTokenCount(
    JNIEnv* km_env,
    jclass km_clazz
) {
    (void)km_env;
    (void)km_clazz;
    return (jint)treesitterbash_token_count();
}

JNIEXPORT jint JNICALL Java_io_github_kotlinmania_treesitterbash_TreeSitterBashJniBridge_nativeExternalTokenCount(
    JNIEnv* km_env,
    jclass km_clazz
) {
    (void)km_env;
    (void)km_clazz;
    return (jint)treesitterbash_external_token_count();
}

JNIEXPORT jint JNICALL Java_io_github_kotlinmania_treesitterbash_TreeSitterBashJniBridge_nativeFieldCount(
    JNIEnv* km_env,
    jclass km_clazz
) {
    (void)km_env;
    (void)km_clazz;
    return (jint)treesitterbash_field_count();
}
