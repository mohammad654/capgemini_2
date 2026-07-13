
#include <iostream>
#include <cctype> // for toupper
#include <cstring> // for strlen
#include "../src/my_lib.cc"
// #include "../include/my_lib.h"

#include "gtest/gtest.h"

TEST(sample_test_case, sample_test)
{
    EXPECT_EQ(1, 1);
}
TEST(factorial_sample_test, sample_test1)
{
    EXPECT_EQ(factorial(1), 1);
}

TEST(to_upper, test_to_upper_case) {
    // Set up | Given | Arrange
    char input_string[] = "mohammad";
    // Execute | When | Act
    to_upper(input_string);
    // Then | Assert
    EXPECT_STREQ("MOHAMMAD", input_string);
}


TEST(AccountTest, TestEmptyAccount)
{
  Account account;
  double balance = account.getBalance();
  ASSERT_EQ(0, balance);
}
TEST(AccountTest, TestDeposit)
{
  Account account;
  account.deposit(10.5);
  ASSERT_EQ(10.5, account.getBalance());
}
// ------------------------------
class AccountTestFixture: public testing::Test
{
  public:
   void SetUp() override;
  protected:
   Account account;
};

void AccountTestFixture::SetUp(){
    std::cout<<"SetUp called \n";
    account.deposit(10.5);
}      
TEST_F(AccountTestFixture, Test_setup)
{
      ASSERT_EQ(10.5, account.getBalance());
}

TEST_F(AccountTestFixture, TestDeposit)
{
      ASSERT_EQ(10.5, account.getBalance());
}

TEST_F(AccountTestFixture, TestEmptyAccount)
{
  double balance = account.getBalance();
  ASSERT_EQ(10.5, balance);
}