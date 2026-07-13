
#include "include/linkedlist.h"
#include <iostream>

#include "src/linkedlist.cpp"

int main(int argc, char* argv[])
{
    // char test[] = "Mohammad";
    // std::cout << "Welcome : "<<get_mo(test)<<std::endl;
    // // big_o(10);
    LinkedList* my_linked_list = new LinkedList(4);
    my_linked_list->append(2);
    my_linked_list->append(10);
    my_linked_list->get_head();
    my_linked_list->get_tail();
    my_linked_list->get_length();
    my_linked_list->print_list();


    return 0;
}