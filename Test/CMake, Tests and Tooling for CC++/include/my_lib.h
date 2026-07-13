 #pragma once
 #include <cstdint>
 #include <iostream>

void  print_hello_world();
std::uint32_t factorial(std::uint32_t number);  
void pointer();

void to_upper(char* input_string);

class Account
{
 public:
   Account();
   void deposit(double sum);
   void withdraw(double sum);
   double getBalance() const;
   void transfer(Account &to, double sum);
 private:
   double mBalance;
};
