#pragma once

#include <cstdint>
#include <cstdio>

#define MAX_NAME_LENGTH 100
#define MAX_LINE_LENGTH 200
#define MAX_Address 5
#define MAX_EMPLOYEES 10

using PersonID = uint16_t;

struct Date
{
    int month=0; // 0 = january
    int year=0; // 2000 or higher
};

struct Address{
    char line[MAX_LINE_LENGTH+1];
    Date start={};
    Date end={};
    
};

struct Employee{
    PersonID id;
    char full_name[MAX_NAME_LENGTH+1];
     Address address[MAX_Address+1];
     size_t num_address = 0;
};

class AddressDB
{
public:

    struct Employee employee[MAX_EMPLOYEES + 1];
    size_t num_employees = 0;
    
    // struct Employee* search_employee(PersonID id);

    // Adds a person to the address database
    // Returns true if the person was added, false otherwise
    bool add_person(PersonID person_id, const char* full_name);
    bool checkFullName(const char *full_name);
    bool checkId(int id);

    // Returns the number of persons in the database
    int get_number_of_persons();

    // Adds an address for a given person to the database
    // The previous address must be invalidated
    bool change_address(PersonID person_id, const char* address_line,
                        const Date& start_date);

    Employee* get_al_address(int mployee_id);
  

    // Retrieve the number of addresses a given person has
    int get_number_of_addresses(PersonID person_id);

    // Queries the current adress of a given person, or NULL if this
    // information is unavailable
    const char* get_current_address(PersonID person_id);

    // BONUS: Queries the address of a given person on a given date, or NULL if
    // this information is unavailable
    const char* get_address_at_date(PersonID person_id, const Date& query_date);
};