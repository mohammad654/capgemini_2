#include "gtest/gtest.h"
#include "address_db.h"

TEST(AddressDB, InitiallyThereAreNoPersons)
{
	AddressDB addressDb;
	EXPECT_EQ(addressDb.get_number_of_persons(), 0);
}


TEST(AddressDB, add_new_employee_between_1_1000)
{
	AddressDB addressDb;
	EXPECT_TRUE(addressDb.add_person(1,"test"));
}


// ID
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

TEST(AddressDB, invalid_ull_name) {
	AddressDB addressDb;
    EXPECT_FALSE(addressDb.checkFullName(""));
    EXPECT_FALSE(addressDb.checkFullName("ThisFullNameIsTooLong"));
}

TEST(AddressDB, add_employee_higher_1000)
{
	AddressDB addressDb;
	EXPECT_FALSE(addressDb.add_person(1001,"test"));
}
TEST(AddressDB, check_employee_number)
{
    AddressDB addressDb;
    addressDb.add_person(1, "test");
    addressDb.add_person(2, "test");
    EXPECT_FALSE(addressDb.get_number_of_persons() == 1);
}


TEST(AddressDB, add_3_employees)
{
	AddressDB addressDb;
	addressDb.add_person(1, "test");
	addressDb.add_person(2, "test");
	addressDb.add_person(3, "test");
	ASSERT_EQ(addressDb.get_number_of_persons(), 3);
}

TEST(AddressDB, get_al_address)
{
    AddressDB addressDb;
	addressDb.add_person(1, "test");
    EXPECT_TRUE(addressDb.get_al_address(1));
	EXPECT_FALSE(addressDb.get_al_address(10));

}

TEST(AddressDB, get_al_address_date)
{
    AddressDB addressDb;
	addressDb.add_person(1, "test");

	struct Date date;
	date.month=10;
	date.year=2022;

	addressDb.change_address(1,"test",date);	
	

    EXPECT_TRUE(addressDb.change_address(1,"Eindhoven1",date));
	date.month=1;
	date.year=2011;
	EXPECT_TRUE(addressDb.change_address(1,"Eindhoven2",date));
	date.month=10;
	date.year=2023;
    EXPECT_TRUE(addressDb.change_address(1,"Eindhoven3",date));

}

TEST(AddressDB, get_number_of_addresses)
{
    AddressDB addressDb;
	addressDb.add_person(1, "test");

	struct Date date;
	date.month=10;
	date.year=2022;
	addressDb.change_address(1,"Eindhoven1",date);	
	date.month=1;
	date.year=2011;
	addressDb.change_address(1,"Eindhoven2",date);
    date.month=10;
	date.year=2023;
	addressDb.change_address(1,"Eindhoven3",date); 
	EXPECT_TRUE(addressDb.get_number_of_addresses(1)==3);
}







// TEST(test_suite_name ,test_case_name)
// {
	// test
// }
