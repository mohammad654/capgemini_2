add_executable(counter_test
    src/test_count_spaces.cpp
    src/test_load_file.cpp
    src/test_count_digits.cpp
    src/test_count_uppercase.cpp

)
target_link_libraries(counter_test PRIVATE counter_lib)
target_link_libraries(counter_test PRIVATE GTest::gtest GTest::gtest_main GTest::gmock GTest::gmock_main)

include(GoogleTest)
gtest_discover_tests(counter_test)