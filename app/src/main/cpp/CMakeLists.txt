cmake_minimum_required(VERSION 3.10.2)
project("edgecameraapp")

# ----------- OpenCV Setup -----------
# Path to the OpenCV Android SDK
set(OpenCV_DIR ${CMAKE_SOURCE_DIR}/opencv/OpenCV-android-sdk/sdk/native/jni)

# Find OpenCV
find_package(OpenCV REQUIRED)

message(STATUS "OpenCV libraries: ${OpenCV_LIBS}")
message(STATUS "OpenCV include dirs: ${OpenCV_INCLUDE_DIRS}")

# ----------- Native Library ----------
add_library(
        native-lib
        SHARED
        native-lib.cpp
)

# Include OpenCV headers
target_include_directories(native-lib PRIVATE ${OpenCV_INCLUDE_DIRS})

# ----------- Link Libraries ----------
target_link_libraries(
        native-lib
        ${OpenCV_LIBS}
        log
        android
)
