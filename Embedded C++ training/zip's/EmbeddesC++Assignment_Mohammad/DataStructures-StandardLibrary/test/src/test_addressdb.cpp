#include "gtest/gtest.h"
#include "address_db.h"

TEST(AddressDB, InitiallyThereAreNoPersons)
{
	AddressDB addressDb;
	EXPECT_EQ(addressDb.get_number_of_persons(), 0);
}

// ID
TEST(AddressDB, add_new_employee_between_1_1000)
{
	AddressDB addressDb;
	EXPECT_TRUE(addressDb.checkId(1));
}
TEST(AddressDB, validId) {
	AddressDB addressDb;
    EXPECT_TRUE(addressDb.checkId(1));
    EXPECT_TRUE(addressDb.checkId(500));
    EXPECT_TRUE(addressDb.checkId(1000));
}
TEST(AddressDB, invalid_id) {
	AddressDB addressDb;
    EXPECT_FALSE(addressDb.checkId(0));
    EXPECT_FALSE(addressDb.checkId(1001));
}


//Full_name 
TEST(AddressDB, valid_full_name) {
		AddressDB addressDb;
    EXPECT_TRUE(addressDb.checkFullName("Mohammad"));
}

TEST(AddressDB, invalid_full_name) {
	AddressDB addressDb;
    EXPECT_FALSE(addressDb.checkFullName(""));
    EXPECT_FALSE(addressDb.checkFullName("ThisFullNameIsTooLong"));
}

TEST(AddressDB, add_employee_higher_1000)
{
	AddressDB addressDb;
	EXPECT_FALSE(addressDb.checkId(1001));
}

// check_employee

TEST(AddressDB, add_1_employees) {
    AddressDB addressDb;
    EXPECT_TRUE(addressDb.add_person(1, "Rink"));
}


TEST(AddressDB, check_employee_number)
{
    AddressDB addressDb;
    addressDb.add_person(1, "Rink");
    addressDb.add_person(2, "Preetam");
    EXPECT_EQ(addressDb.get_number_of_persons(),2);
}

TEST(AddressDB, add_address)
{
    AddressDB addressDb;
    addressDb.add_person(1, "Rink");
 
    ASSERT_TRUE(addressDb.get_current_address(1));

}

TEST(AddressDB, get_address_number)
{
    AddressDB addressDb;
    addressDb.add_person(1, "Rink");
    addressDb.change_address(1,"testaddres1",{11,2011});
    ASSERT_EQ( addressDb.get_number_of_addresses(1),1);
}


TEST(AddressDB, get_current_address)
{
    AddressDB addressDb;
    addressDb.add_person(1, "Rink");
    addressDb.change_address(1,"Einhoven",{11,2023});
    EXPECT_STREQ(addressDb.get_current_address(1),"Einhoven");
}


