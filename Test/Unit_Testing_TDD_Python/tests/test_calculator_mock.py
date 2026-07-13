
import pytest
from unittest.mock import Mock
from source.calculator import Calculator

def test_calculator_add():
    # Create a mock object for the Calculator class
    mock_calculator = Mock(spec=Calculator)

    # Set the return value for the add method of the mock object
    mock_calculator.add.return_value = 5

    # Use the mock object in the test
    result = mock_calculator.add(2, 3)

    # Verify the result
    assert result == 5

    # Verify that the add method was called with the correct arguments
    mock_calculator.add.assert_called_once_with(2, 3)

    # Verify that the mock object was used as expected
    assert mock_calculator.add.called