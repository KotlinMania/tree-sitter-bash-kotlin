{
  "targets": [
    {
      "target_name": "treesitterbash_native",
      "sources": [
        "../src/treesitterbash_bindings.cpp",
        "../../../native/interop/cinterop/treesitterbash_wrapper.c"
      ],
      "include_dirs": [
        "<!@(node -p \"require('node-addon-api').include\")",
        "../../../native/interop/cinterop",
        "../../../native/interop/cinterop/grammar"
      ],
      "dependencies": [
        "<!(node -p \"require('node-addon-api').gyp\")"
      ],
      "cflags!": [ "-fno-exceptions" ],
      "cflags_cc!": [ "-fno-exceptions" ],
      "defines": [ "NAPI_DISABLE_CPP_EXCEPTIONS", "TREE_SITTER_HIDE_SYMBOLS=1" ],
      "xcode_settings": {
        "GCC_ENABLE_CPP_EXCEPTIONS": "YES",
        "CLANG_CXX_LIBRARY": "libc++",
        "MACOSX_DEPLOYMENT_TARGET": "10.15"
      }
    }
  ]
}
