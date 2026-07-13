#include "address_db.h"

#include <stdio.h>
#include <string.h>
#include <iostream>
using namespace std;

struct Employee* search_parent(int id,struct Employee* p_employee){
    if (p_employee->id==id)
    {
        return nullptr;
    }else if(p_employee->id>id){
        if(p_employee->left==nullptr){
            return p_employee;
        }
        return search_parent(id,p_employee->left);
    }else{
        if(p_employee->right==nullptr){
            return p_employee;
        }
        return search_parent(id,p_employee->right);
    }
    return nullptr;
}

struct Employee* AddressDB::search_employee(int id,struct Employee* p_employee){
    if(p_employee==nullptr){
         return nullptr;
    }
    if (p_employee->id==id){
        return p_employee;
    }else if(p_employee->id>id){
        if(p_employee->left==nullptr){
            return nullptr;
        }
        return search_employee(id,p_employee->left);
    }else{
        if(p_employee->right==nullptr){
            return nullptr;
        }
        return search_employee(id,p_employee->right);
    }
    return nullptr;
}

 bool AddressDB::add_person(PersonID id, const char* full_name)
{
    if (checkId(id))
    {
        if(employee==nullptr){
            struct Employee* root_employee = new Employee;
            root_employee->id=id;
            strcpy(root_employee->full_name,full_name);
            num_employees++;
            employee=root_employee;
            return true;
        }
    struct Employee* get_postion_of_employee= search_parent(id,employee);
    if(get_postion_of_employee==nullptr){
        return false;
    }else{
        if(id>get_postion_of_employee->id){
            struct Employee* new_employee = new Employee;
            //Zorg dat new_employee de goede waarde krijgt gebasseerd op je input
            new_employee->id=id;
            strcpy(new_employee->full_name,full_name);
            get_postion_of_employee->right=new_employee;
        }else{
        //stap2: Zet de pointer van get_position_employee (left or right) naar new_employ
            struct Employee* new_employee = new Employee;
            new_employee->id=id;
            strcpy(new_employee->full_name,full_name);
            get_postion_of_employee->left=new_employee;
            }
        num_employees++;
        return true;
        
       }
    
    }
    return false;
}

int AddressDB::get_number_of_persons()
{
	return num_employees;
}


Employee* AddressDB::get_al_employees(int employee_id) {
    cout << "get al employee" << endl;
        if (search_employee(employee_id,employee)==nullptr) {
            return nullptr;
        } else {
            cout << "\t Employee: " << employee->full_name << " \t ID: " << employee->id << endl;
            return employee;  
        }
    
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

