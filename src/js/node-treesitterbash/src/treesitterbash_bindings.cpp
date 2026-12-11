#include <napi.h>
#include <cstdint>
#include "treesitterbash_wrapper.h"

namespace {

Napi::Value NativeLanguageAddress(const Napi::CallbackInfo& info) {
    Napi::Env env = info.Env();
    return Napi::BigInt::New(env, static_cast<uint64_t>(reinterpret_cast<uintptr_t>(treesitterbash_language())));
}

Napi::Value NativeAbiVersion(const Napi::CallbackInfo& info) {
    return Napi::Number::New(info.Env(), treesitterbash_abi_version());
}

Napi::Value NativeSymbolCount(const Napi::CallbackInfo& info) {
    return Napi::Number::New(info.Env(), treesitterbash_symbol_count());
}

Napi::Value NativeTokenCount(const Napi::CallbackInfo& info) {
    return Napi::Number::New(info.Env(), treesitterbash_token_count());
}

Napi::Value NativeExternalTokenCount(const Napi::CallbackInfo& info) {
    return Napi::Number::New(info.Env(), treesitterbash_external_token_count());
}

Napi::Value NativeFieldCount(const Napi::CallbackInfo& info) {
    return Napi::Number::New(info.Env(), treesitterbash_field_count());
}

Napi::Object Init(Napi::Env env, Napi::Object exports) {
    exports.Set("nativeLanguageAddress", Napi::Function::New(env, NativeLanguageAddress));
    exports.Set("nativeAbiVersion", Napi::Function::New(env, NativeAbiVersion));
    exports.Set("nativeSymbolCount", Napi::Function::New(env, NativeSymbolCount));
    exports.Set("nativeTokenCount", Napi::Function::New(env, NativeTokenCount));
    exports.Set("nativeExternalTokenCount", Napi::Function::New(env, NativeExternalTokenCount));
    exports.Set("nativeFieldCount", Napi::Function::New(env, NativeFieldCount));
    return exports;
}

}  // namespace

NODE_API_MODULE(treesitterbash_native, Init)
