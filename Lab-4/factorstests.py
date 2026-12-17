import pytest 
from factors import app, trial_division

@pytest.mark.parametrize ("n, expected", [
    
    (2, [2]),
    (3, [3]),
    (4, [2, 2]),
    (5, [5]),
    (6, [2, 3]),
    (7, [7]),
    (8, [2, 2, 2]),
    (9, [3, 3]),
    (10, [2, 5])
])
def test_trial_division(n, expected):
    assert trial_division(n) == expected

#python -m pip install pytest
#python -m pytest factortests.py