#pragma once

#include <cstdint>
#include <cstdio>
#include <map>
#include <string>
#include <vector>

#define MAX_NAME_LENGTH 100
#define MAX_LINE_LENGTH 200
#define MAX_ADDRESS 5
#define MAX_EMPLOYEES 10

using PersonID = uint16_t;

struct Date
{
    int month=0; 
    int year=0;
};

struct Address{
    char line[MAX_LINE_LENGTH+1];
    Date start={};
    Date end={};
};

struct Employee{
    PersonID id;
    char full_name[MAX_NAME_LENGTH + 1];
    std::vector<Address> addresses;
    size_t num_address=0;
};

class AddressDB
{
 private:
    std::map<PersonID, Employee> employees;    
public:

    bool add_person(PersonID person_id, const char* full_name);
    int get_number_of_persons();

    struct Employee* search_employee(int id,struct Employee* p_employee);

    bool change_address(PersonID person_id, const char* address_line,const Date& start_date);

    int get_number_of_addresses(PersonID person_id);

    const char* get_current_address(PersonID person_id);

    bool checkFullName(const char *full_name);
    bool checkId(int id);
};

