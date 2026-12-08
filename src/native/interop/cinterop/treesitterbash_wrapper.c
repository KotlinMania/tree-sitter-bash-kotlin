#ifndef _GNU_SOURCE
#define _GNU_SOURCE
#endif

#ifndef TREE_SITTER_HIDE_SYMBOLS
#define TREE_SITTER_HIDE_SYMBOLS 1
#endif

#include "treesitterbash_wrapper.h"

#if defined(__clang__)
#pragma clang diagnostic push
#pragma clang diagnostic ignored "-Wunused-parameter"
#pragma clang diagnostic ignored "-Wunused-value"
#pragma clang diagnostic ignored "-Wmissing-field-initializers"
#pragma clang diagnostic ignored "-Wsign-compare"
#elif defined(__GNUC__)
#pragma GCC diagnostic push
#pragma GCC diagnostic ignored "-Wunused-parameter"
#pragma GCC diagnostic ignored "-Wunused-value"
#pragma GCC diagnostic ignored "-Wmissing-field-initializers"
#pragma GCC diagnostic ignored "-Wsign-compare"
#endif

#include "grammar/scanner.c"
#include "grammar/parser.c"

#if defined(__clang__)
#pragma clang diagnostic pop
#elif defined(__GNUC__)
#pragma GCC diagnostic pop
#endif

const void* treesitterbash_language(void) {
    return (const void*)tree_sitter_bash();
}

uint32_t treesitterbash_abi_version(void) {
    const TSLanguage* lang = tree_sitter_bash();
    return lang != NULL ? lang->abi_version : 0U;
}

uint32_t treesitterbash_symbol_count(void) {
    const TSLanguage* lang = tree_sitter_bash();
    return lang != NULL ? lang->symbol_count : 0U;
}

uint32_t treesitterbash_token_count(void) {
    const TSLanguage* lang = tree_sitter_bash();
    return lang != NULL ? lang->token_count : 0U;
}

uint32_t treesitterbash_external_token_count(void) {
    const TSLanguage* lang = tree_sitter_bash();
    return lang != NULL ? lang->external_token_count : 0U;
}

uint32_t treesitterbash_field_count(void) {
    const TSLanguage* lang = tree_sitter_bash();
    return lang != NULL ? lang->field_count : 0U;
}
