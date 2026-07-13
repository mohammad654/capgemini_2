#include <iostream>
#include <cstdint>
#include <cctype> // for toupper
#include <cstring> // for strlen

#include "../include/my_lib.h"


/**
*@brief brief description hellow world and test json library.
*/

void  print_hello_world(){
    std::cout << "Hello World\n";
}
 void pointer(){
     std::cout << "Pointer \n";
 }
std::uint32_t factorial(std::uint32_t number){
    return number <= 1 ? 1 : factorial(number - 1) * number;
}

void to_upper(char* input_string) {
    for (std::size_t i = 0; i < std::strlen(input_string); i++)
        input_string[i] = static_cast<char>(std::toupper(input_string[i]));
}


Account::Account() : mBalance{0}
{
}

void Account::deposit(double sum)
{
    mBalance += sum;
}

void Account::withdraw(double sum)
{
    if(mBalance < sum)
    {
        throw std::runtime_error("Insufficient funds");
    }
    mBalance -= sum;
}

double Account::getBalance() const { return mBalance; }

void Account::transfer(Account &to, double sum)
{
    withdraw(sum); //will throw an error if not enough
    to.deposit(sum);
}