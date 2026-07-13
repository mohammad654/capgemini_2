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
    EXPECT_TRUE(addressDb.add_person(1,"mohmmad"));
}


TEST(AddressDB, check_employee_number)
{
    AddressDB addressDb;
    addressDb.add_person(1, "Rink");
    addressDb.add_person(2, "Preetam");
    ASSERT_EQ(addressDb.num_employees, 2);
}


TEST(AddressDB, SearchEmployee) {  
    AddressDB addressDb;
    addressDb.add_person(1, "Sam");
    addressDb.add_person(2, "Rene");
    EXPECT_EQ(addressDb.search_employee(1, addressDb.employee), addressDb.employee); 
}
TEST(AddressDB, get_al_employee)
{
    AddressDB addressDb;
    addressDb.add_person(1, "Rink");
    addressDb.add_person(2, "Rink");
     Employee* employee= addressDb.get_al_employees(2);
    ASSERT_EQ(employee->id,1);
    EXPECT_STREQ(employee->full_name,"Rink");

}

TEST(AddressDB, add_address)
{
    AddressDB addressDb;
    addressDb.add_person(1, "Rink");
    Employee* employee= addressDb.get_al_employees(1);
    struct Date date;
    date.month=10;
    date.year=2001;
    addressDb.change_address(employee->id,"testaddres1",date);
    ASSERT_EQ(employee->num_address,1);
}

TEST(AddressDB, get_address_number)
{
    AddressDB addressDb;
    addressDb.add_person(1, "Rink");
    Employee* employee= addressDb.get_al_employees(1);
    struct Date date;
    date.month=10;
    date.year=2001;
    addressDb.change_address(employee->id,"testaddres1",date);
    date.month=1;
    date.year=2011;
    addressDb.change_address(employee->id,"testaddres2",date);
    ASSERT_EQ(addressDb.get_number_of_addresses(1),2);
}


TEST(AddressDB, get_current_address)
{
    AddressDB addressDb;
    addressDb.add_person(1, "Rink");
    Employee* employee= addressDb.get_al_employees(1);
    struct Date date;
    date.month=10;
    date.year=2001;
    addressDb.change_address(employee->id,"testaddres1",date);
    date.month=1;
    date.year=2011;
    addressDb.change_address(employee->id,"testaddres2",date);
    ASSERT_STREQ(addressDb.get_current_address(1),"testaddres2");
}



// TEST(test_suite_name ,test_case_name)
// {
	// test
// }
