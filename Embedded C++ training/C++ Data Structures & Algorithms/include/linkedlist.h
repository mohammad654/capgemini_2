#include <stdio.h>
#include <cstdint>

 #include <iostream>

#define MOHAMMAD 5



char* get_mo(char* message){
    return message;
}

void big_o(uint16_t n){
    for (uint16_t i = 0; i < n; i++)
    {
       for (uint16_t j = 0; j < n; j++)
       {
        std::cout<<"this is big O :" <<i<<j<<std::endl;
       }
       
    }
    
}

