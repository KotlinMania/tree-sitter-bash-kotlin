#ifndef TREESITTERBASH_WRAPPER_H
#define TREESITTERBASH_WRAPPER_H

#include <stdint.h>

#ifdef __cplusplus
extern "C" {
#endif

const void* treesitterbash_language(void);
uint32_t treesitterbash_abi_version(void);
uint32_t treesitterbash_symbol_count(void);
uint32_t treesitterbash_token_count(void);
uint32_t treesitterbash_external_token_count(void);
uint32_t treesitterbash_field_count(void);

#ifdef __cplusplus
}
#endif

#endif /* TREESITTERBASH_WRAPPER_H */
