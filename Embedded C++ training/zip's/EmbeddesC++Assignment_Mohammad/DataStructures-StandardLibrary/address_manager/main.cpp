#include <iostream>
#include "address_db.h"
using namespace std;

std::string get_string_from_user()
{
	std::string s;
	std::cin >> s;
	return s;
}

int get_int_from_user()
{
	int i;
	std::cin >> i;
	return i;
}

int main(int argc, char* argv[])
{
	std::cout << "Welcome to the address database application!\n";

	AddressDB addressDb;
	
	addressDb.add_person(1,"Rink");
	addressDb.add_person(2, "Mohammad");
	addressDb.add_person(3, "Preetam");

	// struct Date date;
	// date.month=10;
	// date.year=2022;

	// addressDb.change_address(1,"adress a",date);
	// date.month=11;
	// date.year=2021;
	// addressDb.change_address(1,"adress b",date);


	bool terminate = false;
	while(!terminate) {
		std::cout << "There are currently " << addressDb.get_number_of_persons() << " person(s) in the database\n\n";		std::cout << "Options:\n";
		std::cout << "1. Add Employee to database\n";
		std::cout << "2. View Employee from database\n";
		std::cout << "3. Quit\n";
		std::cout << "\n";

		int option;
		std::cout << "Choice> ";
		std::cin >> option;
		switch(option) {
			case 1: {
				std::cout << "Enter person id: ";
				PersonID person_id = get_int_from_user();
				std::cout << "Enter person name: ";
				std::string person_name = get_string_from_user();
				if (person_id >= 1 && person_id <= 1000) {
					std::cout << "Adding person...";
					if (addressDb.add_person(person_id, person_name.c_str())) {
						std::cout << " ok\n";
					} else {
						std::cout << " failure\n";
					}
				} else {
					std::cout << "Invalid person id, not adding\n";
				}
				break;
			}
			case 2:{
				   cout<<"choice 2"<<endl;
				  	std::cout << "Enter id to check if it exists? ";
						PersonID id = get_int_from_user();
					// addressDb.get_al_address(id);
					break;
				 	}
			case 3:
				terminate = true;
				break;
		}
	}

	return 0;
}
