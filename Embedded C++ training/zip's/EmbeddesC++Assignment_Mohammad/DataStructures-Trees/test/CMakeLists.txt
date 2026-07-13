add_executable(addressdb_test
    src/test_addressdb.cpp
)
target_link_libraries(addressdb_test PRIVATE address_lib)
target_link_libraries(addressdb_test PRIVATE GTest::gtest GTest::gtest_main GTest::gmock GTest::gmock_main)

include(GoogleTest)
gtest_discover_tests(addressdb_test)