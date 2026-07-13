#pragma once

#include <cstddef>

size_t load_file(const char* filename, char* buffer);

int count_spaces(const char* buffer, size_t buffer_size);

int count_lowercase_letters(const char* buffer, size_t buffer_size);

int count_uppercase_letters(const char* buffer, size_t buffer_size);

int count_digits(const char* buffer, size_t buffer_size);