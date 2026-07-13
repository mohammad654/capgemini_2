import pytest
import tests

@pytest.fixture
def test_initialize():
    checkout = tests.CheckOut()
    return checkout

def test_add_item(test_initialize):
    test_initialize.add_items("pro", 11)

def test_discount(test_initialize):
    test_initialize.discount("pro", 11,4)

# pytest -v -s -k "test_discount"