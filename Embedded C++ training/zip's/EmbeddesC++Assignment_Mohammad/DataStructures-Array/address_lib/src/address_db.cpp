#include "address_db.h"

#include <stdio.h>
#include <string.h>
#include <iostream>
using namespace std;

// id 1-1000
bool AddressDB::checkId(int id){
  return (id >= 1 && id <= 1000);
}

// full_name
    bool AddressDB::checkFullName(const char* full_name) {
        size_t length = strlen(full_name);
        return (length >= 1 && length <= 10);
    }


bool AddressDB::add_person(PersonID person_id, const char* full_name)
{
	    if (checkId(person_id))
    {
     if (!checkFullName(full_name)) {
                cout << "Invalid full name. Length should be between 1 and 10 characters." <<endl;
                return false;
          }else{
              cout << "person with person_id: " << person_id << ", full name: " << full_name << endl;
              employee[num_employees].id = person_id;
              strcpy(employee[num_employees].full_name, full_name);
			  num_employees++;
              return true;
          }
   
        } else {
            std::cout << "Invalid person_id. It should be between 1 and 1000." << std::endl;
            return false;
        }
}

int AddressDB::get_number_of_persons()
{
	return num_employees;
}
Employee* AddressDB::get_al_address(int employee_id) {
    cout << "get al address" << endl;
    for (size_t i = 0; i < num_employees; i++) {
        if (employee_id == employee[i].id) {
            cout << "Employee exists: " << employee[i].full_name << endl;
            return &employee[i];
        } else {
            cout << "\t Employee: " << employee[i].full_name << " \t ID: " << employee[i].id << endl;
        }
    }
    return nullptr; 
}


bool AddressDB::change_address(PersonID person_id, const char* address_line, const Date& start_date)
{
    Employee* employee = get_al_address(person_id);

    if (employee == nullptr){
        printf("Employee does not exist");
        return false;
    }
    // cout << employee->id << '\n';
    cout << "change_address" << endl;
    for (size_t j = 0; j <5; j++)
    {
        if (employee->address[j].line[0] == '\0')
        {
            strcpy(employee->address[j].line, address_line);
            employee->address[j].start = start_date;

            if (j>0) {
                employee->address[j-1].end = start_date;
            }

            cout<<"Addres : "<<j<<employee->address[j].line<<endl;
            employee->num_address++;
            return true;
        }
    }   
    return false; 
}

int AddressDB::get_number_of_addresses(PersonID person_id)
{
    Employee* employee = get_al_address(person_id);
	return employee->num_address;
}

const char* AddressDB::get_current_address(PersonID person_id)
{
    Employee* employee = get_al_address(person_id);
    if (employee != nullptr) {
        return employee->address[employee->num_address-1].line;
    }
    return nullptr;
}

const char* AddressDB::get_address_at_date(PersonID person_id, const Date& query_date)
{
	return nullptr;
}
