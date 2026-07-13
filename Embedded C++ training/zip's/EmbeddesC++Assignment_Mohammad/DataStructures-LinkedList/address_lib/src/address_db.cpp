#include "address_db.h"

#include <stdio.h>
#include <string.h>
#include <iostream>
using namespace std;


 bool AddressDB::add_person(PersonID id, const char* full_name)
{
    if (id)
    {
        employee->id = id;
        strncpy(employee->full_name, full_name, MAX_NAME_LENGTH);
        employee->num_address = 0;
        employee->first=NULL;
        employee->last=NULL;
        num_employees++;
        return true;
    }
    return false;        
}

int AddressDB::get_number_of_persons()
{
	return num_employees;
}


Employee* AddressDB::get_al_employees(int employee_id) {
    cout << "get al employee" << endl;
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
    Employee* employee=get_al_employees(person_id);
    if(employee!=nullptr){
        Address* address=new Address;
        strcpy(address->line, address_line);
        address->start=start_date;
         address->next=NULL;
        if(employee->num_address==0){
            employee->first=address;
             address->prev=NULL;
        }else{
            address->prev=employee->last;
            employee->last->next=address;
        }
        employee->last=address;
        employee->num_address++;
        return true;
    }
    return false;
}
/*
0. Create new Address
1. Check if either first or current are nullptr
    a. if so, then list is empty and add item to empty list
        i. set first and current to address of new Address
        ii. return (end function call)
    b. if not, continue
2. add Address to end of list
    a. previous of new Address set to current
    b. next of current set to new Address
    c set current to new Address
*/
int AddressDB::get_number_of_addresses(PersonID person_id)
{
    // Employee* employee = get_al_address(person_id);
	return  employee->num_address;
}

const char* AddressDB::get_current_address(PersonID person_id)
{
     Employee* employee=get_al_employees(person_id);
     if(employee!=nullptr){
      return  employee->last->line;
     }

    return nullptr;
}

const char* AddressDB::get_address_at_date(PersonID person_id, const Date& query_date)
{
	return nullptr;
}

// id 1-1000
bool AddressDB::checkId(int id){
  return (id >= 1 && id <= 1000);
}

// full_name
    bool AddressDB::checkFullName(const char* full_name) {
        size_t length = strlen(full_name);
        return (length >= 1 && length <= 10);
    }

