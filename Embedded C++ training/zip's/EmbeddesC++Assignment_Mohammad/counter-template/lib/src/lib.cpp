#include <stdio.h>
#include <stdlib.h>
#include <string.h>

size_t load_file(const char* filename, char* buffer)
{
	// 2. Open file
	FILE* f = fopen(filename, "rt");
	if (f == NULL) {
		printf("error: cannot load '%s'\n", filename);
		exit(1);
	}
	// 3. Read file into memory
	size_t bytes_read = fread(buffer, 1, 5000, f);
	if (ferror(f)) {
		fclose(f);
		printf("error: cannot load '%s'\n", filename);
		exit(1);
	}
	fclose(f);
	return bytes_read;
}

int count_spaces(const char* buffer, size_t buffer_size)
{
	int count = 0;
	for (size_t n = 0; n < buffer_size; ++n) {
		if (buffer[n] == ' ')
			++count;
	}
	return count;
}


int count_lowercase_letters(const char* buffer, size_t buffer_size)
{
	int count = 0;
	for (size_t n = 0; n < buffer_size; ++n) {
		if (buffer[n] >='a' && buffer[n] <= 'z')
			++count;
	}
	return count;
}

int count_uppercase_letters(const char* buffer, size_t buffer_size)
{
	int count = 0;
	for (size_t n = 0; n < buffer_size; ++n) {
		if (buffer[n] >='A' && buffer[n] <= 'B')
			++count;
	}
	return count;
}

int count_digits(const char* buffer, size_t buffer_size)
{
	int count = 0;
	for (size_t n = 0; n < buffer_size; ++n) {
		if (buffer[n] >='0' && buffer[n] <= '9')
			++count;
	}
	return count;
}