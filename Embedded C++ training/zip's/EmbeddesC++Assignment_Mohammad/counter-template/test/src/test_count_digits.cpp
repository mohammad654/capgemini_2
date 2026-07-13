
#include "gtest/gtest.h"
#include "counter.h"

TEST(count_digits, hello_world){
    // int count_digit=count_digits("hello world", 11);
	// if ( count_digit == 0 )
	// 	    printf("ERROR: 'hello world' should not contain digits\n");


        EXPECT_TRUE(count_digits("hello world", 11)==0);
    }

TEST(count_digits, hello_world1){
    EXPECT_TRUE(count_digits("hello world 1", 13)==1);
    }

TEST(count_digits, hello_world10){
    EXPECT_FALSE(count_digits("hello world 1", 13)==10);
    }
TEST(count_digits, hello_world111){
    EXPECT_TRUE(count_digits("hello world 111", 16)==3);
    }