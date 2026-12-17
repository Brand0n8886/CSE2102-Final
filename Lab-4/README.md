This is a small Flask web server factors.py that uses /factors endpoint. You use the POST request with JSON {“inINT: 12”} and it returns the prime factors. It does it with the trial_division function that pulls factors of 2 and then tests odd numbers up to the square root of the leftovers.

# CSE2102-Lab4
#one terminal first runs the program
#python3 factors.py

#second terminal runs the command and takes the inINT
#curl -X POST http://localhost:5000/factors -H "Content-Type: application/json" -d '{"inINT":12}'

#first install the pytest then run the test file
#python -m pip install pytest
#python -m pytest factortests.py

## Tech stack

- Python: 3.12.1
- Flask: version not pinned by the project
- pytest: version not pinned by the project

## Architecture

![Lab 4 architecture](architecture.svg)