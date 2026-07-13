#include "address_db.h"

#include <stdio.h>
#include <string.h>
#include <iostream>
#include <map>
#include <vector>
#include <string>

using namespace std;

 bool AddressDB::add_person(PersonID id, const char* full_name)
{
    if(employees.count(id)==0){
    Employee* add_employee =new Employee();
    add_employee->id=id;
    strcpy(add_employee->full_name,full_name); 
    employees.insert({id,*add_employee});
    return true;
    }

return false;
}

int AddressDB::get_number_of_persons()
{
	return employees.size();
}





bool AddressDB::change_address(PersonID person_id, const char* address_line, const Date& start_date)
{    
    
    if(employees.count(person_id)==1){

        Address* address =new Address();
        strcpy(address->line,address_line);
        address->start=start_date;
        employees.at(person_id).addresses.push_back(*address);       
        return true;
    }
  
    return false;
}

int AddressDB::get_number_of_addresses(PersonID person_id)
{
   
	return employees.at(person_id).addresses.size();
}

const char* AddressDB::get_current_address(PersonID person_id)
{
    return employees.at(person_id).addresses.back().line;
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

