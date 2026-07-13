cmake_minimum_required(VERSION 3.22)

# name of project  
project(CppProjectTemplate VERSION 1.0.0 LANGUAGES C CXX) # c++=cxx

# add_library(Library STATIC src/my_lib.cc)
# add_executable(Executable app/main.cc)
# target_link_libraries( Executable PUBLIC Library)

# variable
set(LIBRARY_NAEM Library)
set(EXECUTABLE_NAME Executable)

set(CMAKE_CXX_STANDARD           17)
set(CMAKE_CXX_STANDARD_REQUIRED  ON)
set(CMAKE_CXX_EXTENSIONS         OFF)

enable_testing()

add_subdirectory(googletest)

add_subdirectory(configured)
add_subdirectory(tests)

add_subdirectory(src)
add_subdirectory(app)



option( ENABLE_SANITIZE_ADDR "Enabel ...." ON) 
option(ENABLE_RANITIZE_UNDEF "Enabel ...." ON) 
if(ENABLE_SANITIZE_ADDR OR ENABLE_RANITIZE_UNDEF)
    
endif()



