
# import pytest

# from source.index import add

# from pytest import approx

# def test_addition():
#     result = add(3, 4)
#     assert result == 7  # Assuming the correct result is 7

# def test_subtraction():
#     assert add(8, -4) == 4

# @pytest.fixture(scope="module",autouse=True)
# def my_fixture():
#     return "Hello, world!"
#
# @pytest.fixture(scope="module",autouse=True)
# def module_fixture():
#     print("fixture module scope !")
#
# @pytest.fixture(scope="function",autouse=True)
# def function_fixture():
#     print("fixture function scope!")
#
# def test_my_test(my_fixture):
#     assert my_fixture == "Hello, world!"
#
# # Fixture with teardown using yield
# @pytest.fixture
# def my_fixture_with_teardown():
#     print("Setup")
#     yield "value_from_fixture"
#     print("Teardown")
#
# @pytest.fixture
# def my_fixture_with_finalizer(request):
#     print("Setup")
#     def finalizer():
#         print("Finalizer")
#         print("Teardown")
#     request.addfinalizer(finalizer)
#     return "value_from_fixture"
#
# def test_fixture_with_teardown(my_fixture_with_teardown):
#     assert my_fixture_with_teardown == "value_from_fixture"
#
# def test_fixture_with_finalizer(my_fixture_with_finalizer):
#     assert my_fixture_with_finalizer == "value_from_fixture"
#
# @pytest.fixture(params=[1,2,3])
# def params_fixture(request):
#     print("Inside test function with param value: {}".format(request.param))
#     return request.param
#
# def test_params_fixture(params_fixture):
#     assert params_fixture in [1, 2, 3]
#
# @pytest.mark.t_float
# def test_float():
#     assert (0.1+0.2)==approx(0.3)
