# import pytest_env.bin.activate_this
#
#
# def fizz_buzz(value):
#     if is_multiply(value,3):
#         if(is_multiply(value,5)):
#             return "FizzBuzz"
#         return "Fizz"
#     if (value % 5)==0:
#         return "Buzz"
#     return str(value)
#

# # def is_multiply(value,mod):
# #     return (value % mod)==0
#
# # def test_initial_state(value, expected):
# #     value_passed_in = fizz_buzz(value)
# #     assert value_passed_in == expected
# #
# #
# # def test_with_1_passed_in():
# #     test_initial_state(1,"1")
# #
# # def test_with_2_passed_in():
# #     test_initial_state(2,"2")
# #
# # def test_with_mod_3_fizz():
# #     test_initial_state(6,"Fizz")
# #
# # def test_with_mod_5_buzz():
# #     test_initial_state(5,"Buzz")
# #
# # def test_with_mod_3_and_5_buzz():
# #     test_initial_state(15,"FizzBuzz")
#
#  pip install virtualenv
# virtualenv pytest_env
# pip install pytest
# pytest -v -s
# pytest -v -s -k "test_float"
# @pytest.mark.t_float
# pytest -v -s -m "t_float"


# import pytest

# def fizz_buzz(value):
#     if is_multiply(value, 3):
#         if is_multiply(value, 5):
#             return "FizzBuzz"
#         return "Fizz"
#     if (value % 5) == 0:
#         return "Buzz"
#     return str(value)
#
# def is_multiply(value, mod):
#     return (value % mod) == 0
#
# @pytest.fixture
# def test_initial_state():
#     def inner_test(value, expected):
#         value_passed_in = fizz_buzz(value)
#         assert value_passed_in == expected
#     return inner_test
#
# def test_with_1_passed_in(test_initial_state):
#     test_initial_state(1, "1")
#
# def test_with_2_passed_in(test_initial_state):
#     test_initial_state(2, "2")
#
# def test_with_mod_3_fizz(test_initial_state):
#     test_initial_state(6, "Fizz")
#
# def test_with_mod_5_buzz(test_initial_state):
#     test_initial_state(5, "Buzz")
#
# def test_with_mod_3_and_5_buzz(test_initial_state):
#     test_initial_state(15, "FizzBuzz")