from flask import Flask, request, jsonify


# Define the Flask app
app = Flask(__name__)

subscribers = {}
subject = ""

@app.route('/')
def home():
  return "Hello from Flask!"


# Windows> curl.exe -X POST -H "Content-Type: application/json" -d "{\"name\":\"Alice\",\"URI\":\"http://good.site.com\"}" http://localhost:5000/add-subscriber

@app.route('/add-subscriber', methods=['POST'])
def addSubscriber():
  data = request.json
  name = data.get('name')
  URI = data.get('URI')
  subscribers[name] = URI
  print(f"You entered: Name={name}, Address={URI}")
  return jsonify({'message': f'You sent name: {name} and address: {URI}'})


@app.route('/update-and-notify', methods=['POST'])
def updateAndNotifyAllSubscribers():
  data = request.json
  subject = data.get('subject-update')
  print(f"You updated the subject to: {subject}")
  for key in subscribers.keys():
    print(f"Notifying {key} at {subscribers[key]} of the new subject: {subject}")
  return jsonify({'message': f'You updated subject to: {subject} '})

# Route to list all subscribers
@app.route('/list-subscribers', methods=['GET']) #retrieve all subscribers
def listSubscribers(): #return a list of all subscribers and their URLs
  return jsonify(subscribers) #return the list of subscribers as JSON response
# Example subscribers for reference
#  "Ada": "http://ada.example.com",
#  "Alan": "http://example.com",
#  "Grace": "http://grace.example.com"

# Route to delete a subscriber
@app.route('/delete-subscriber', methods=['DELETE'])
def deleteSubscriber():
  data = request.json # get the JSON data from request body
  name = data.get('name') # get the name of subscriber fro deletion
  if name in subscribers: # check if the subscriber exists in the dictionary
    del subscribers[name] # delete the subscriber from dictionary
    print(f"Deleted subscriber: {name}") # confirmation of deletion
    return jsonify({'message': f'Subscriber {name} deleted'}) # return JSON response for successful deletion
  else: # subscriber does not exist
    return jsonify({'message': f'Subscriber {name} not found'}), 404 # return a JSON response with 404 status
  
if __name__ == '__main__':
  app.run(host='0.0.0.0', port=5000, debug=True)

# 0. Python virtual environment setup
# python3 -m venv venv
# source venv/bin/activate or source .venv/bin/activate
#
# ss -ltnp 'sport = :5000'
# kill <pid> to kill the process running on port 5000
  
# 1. All subscribers are stored in the Publisher server. 
# python3 publisher.py

# 2. There is one endpoint for adding a subscriber – each subscriber is a name and a URL 
# curl -X POST   -H "Content-Type: application/json"   -d '{"name":"Grace","URI":"http://grace.example.com"}'   http://localhost:5000/add-subscriber 
# curl -X POST   -H "Content-Type: application/json"   -d '{"name":"Ada","URI":"http://ada.example.com"}'   http://localhost:5000/add-subscriber 
# curl -X POST   -H "Content-Type: application/json"   -d '{"name":"Alan","URI":"http://example.com"}'   http://localhost:5000/add-subscriber 

# 3. There is one endpoint for deleting subscribers – supplying only the subscriber's name
# 3 updated https to http to complete the curl command for deleting subscribers
# curl -X DELETE   -H "Content-Type: application/json"   -d '{"name":"Grace"}'   http://localhost:5000/delete-subscriber  

# !Question - do we need to create a separate endpoint for updating a subscriber's URL?
# curl -X DELETE  -H "Content-Type: application/json" -d '{ "name":"Grace" }'  https://localhost:5000/delete-subscriber  
# was https a typo in the curl command above or do we need to generate self-signed certificates for the server?

# 4. There is one endpoint for returning a list of all subscribers and their URLs 
# curl -X GET   http://localhost:5000/list-subscribers

# 5. There is one endpoint for updating the published subject and notifying all subscribers 
# 	a. The notifications can be print statements on the backend 
# curl -X POST   -H "Content-Type: application/json"   -d '{"subject-update":"New Subject"}'   http://localhost:5000/update-and-notify

# 	b. The backend should be run in one terminal and another terminal should be used for testing with curl

# curl -X POST -H "Content-Type: application/json" -d '{"subject-update":"buy IBM"}' http://localhost:5000/update-and-notify
# output found in the terminal where the publisher.py server is running
# output from the terminal
# You updated the subject to: buy IBM
# Notifying Grace at http://grace.example.com of the new subject: buy IBM
# Notifying Ada at http://ada.example.com of the new subject: buy IBM
# Notifying Alan at http://example.com of the new subject: buy IBM

# Remember that publisher does not save subscribers to file or database; they are only stored in memory
# upon restarting the server, all subscribers will be lost