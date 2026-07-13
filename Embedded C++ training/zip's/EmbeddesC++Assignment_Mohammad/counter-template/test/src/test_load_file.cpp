#include "gtest/gtest.h"
#include <fstream>
#include "counter.h"

namespace
{
    std::string GetPathToDataFile(const char* path)
    {
        return std::string("../../test/data/") + path;
    }
}

TEST(load_file, hello_bin)
{
	char buffer[5000];
	size_t size = load_file(GetPathToDataFile("hello.bin").c_str(), buffer);
    ASSERT_EQ(size, 47);
	ASSERT_EQ(memcmp("Hello Capgemini world!\nThis is an example file.", buffer, 47), 0);
}

TEST(load_file, empty_bin)
{
	char buffer[5000];
	size_t size = load_file(GetPathToDataFile("empty.bin").c_str(), buffer);
    ASSERT_EQ(size, 0);
}

//C:\Users\mshikhi8\Downloads\counter-template\counter-template\CMakeLists.txt
//g++ main.cpp -o main.exe
//./main.exe
TEST(load_file, maxBytes)
{
   	char buffer[5000];
	size_t size = load_file(GetPathToDataFile("maxBytes.bin").c_str(), buffer);
    EXPECT_LE(size,5000);
}
