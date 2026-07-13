#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "counter.h"

int main(int argc, char* argv[])
{
	// 1. Obtain filename commandline parameter
	if (argc != 2) {
		printf("Test => usage: counter filename\n");
		exit(1);
	}
	const char* filename = argv[1];

	// 2/3. Open file / read file contents in memory
	char buffer[5000];
	size_t bytes_read = load_file(filename, buffer);

	// 4. Count spaces
	int count = count_spaces(buffer, bytes_read);

	// 5. Print the result
	printf("Spaces : %d\n", count);
	
	int count_lowercase = count_lowercase_letters(buffer, bytes_read);
	//Print count_lowercase_letters
	printf("Lowercase letters : %d\n", count_lowercase);

	int count_uppercase = count_uppercase_letters(buffer, bytes_read);
	//Print the count_uppercase_letters
	printf("Uppercase letters : %d\n", count_uppercase);


	int count_digit = count_digits(buffer, bytes_read);
	//Print count_digits
	printf("Digits : %d\n", count_digit);



	return 0;
}

//g++ main.cpp -o main.exe
//./main.exe