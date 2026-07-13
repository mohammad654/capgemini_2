#include "gtest/gtest.h"
#include "counter.h"

TEST(count_spaces, hello_world)
{
	if (count_spaces("hello world", 11) != 1)
		printf("ERROR: 'hello world' should contain only one space\n");
}

TEST(count_spaces, multiple_spaces_between_words)
{
	if (count_spaces("a  b", 4) != 2)
		printf("ERROR: 'a  b' should have 2 spaces\n");
}

TEST(count_spaces, empty_string)
{
	if (count_spaces("", 0) != 0)
		printf("ERROR: '' should have no spaces\n");
}