
add_executable(executable_test test_main.cc)

target_link_libraries(executable_test gtest gtest_main)

include(GoogleTest)


gtest_discover_tests(executable_test)