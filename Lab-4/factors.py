from flask import Flask, request, jsonify


# Define the Flask app
app = Flask(__name__)

##############################
def trial_division(n):
    factors = []
    # Handle 2 separately
    while n % 2 == 0:
        factors.append(2)
        n //= 2
        
# Check odd numbers up to sqrt(n)
    p = 3
    while p * p <= n:
      while n % p == 0:
        factors.append(p)
        n //= p
      p += 2

    if n > 1:
      factors.append(n)
    return factors

#print(trial_division(360)) # [2, 2, 2, 3, 3, 5]


def home():
  return "Hello from Flask!"

# @app.route('/', methods=['GET'])
# def root():
#   print(f"Hello at the root")
#   return jsonify({'main endpoint':'Ack'})

# @app.route('/greeting', methods=['GET'])
# def greeting():
#   data = request.json
#   name = data.get('name')
#   return jsonify({'message': f'Hello {name}'})

# # Windows> curl.exe -X POST -H "Content-Type: application/json" -d "{\"name\":\"Alice\",\"address\":\"Wonderland\"}" http://localhost:5000/submit
# @app.route('/submit', methods=['POST'])
# def submit():
#   data = request.json
#   name = data.get('name')
#   address = data.get('address')
#   print(f"You entered: Name={name}, Address={address}")
#   return jsonify({'message': f'You sent name: {name} and address: {address}'})

@app.route('/factors', methods=['POST'])
def factors():        
  data = request.get_json(silent=True)
  if not isinstance(data, dict):
    return jsonify({'error': 'Request body must be a JSON object'}), 400

  n = data.get('inINT')
  if not isinstance(n, int) or isinstance(n, bool) or n < 1:
    return jsonify({'error': 'inINT must be a positive integer'}), 400

  result = trial_division(n)
  if n == 1:
    result = [1]
  elif len(result) > 1:
    result.insert(0, 1)

  return jsonify(result)

if __name__ == '__main__':
  app.run(host='0.0.0.0', port=5000, debug=True)

#one terminal runs the program
#python3 factors.py

#second terminal runs the command 
#curl -X POST http://localhost:5000/factors -H "Content-Type: application/json" -d '{"inINT":12}'