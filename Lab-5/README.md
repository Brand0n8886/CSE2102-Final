The publisher.py is a in memory pub/sub web server running on the 5000 port that manages a list of subscribers and publish subject updates. It has four endpoints POST to register the subscriber, DELETE to remove a name, GET to view the registered subscribers, and a POST to change the published subject and print a notification.

# 1. All subscribers are stored in the Publisher server. 
python3 -m pip install Flask

python3 publisher.py

# 2. There is one endpoint for adding a subscriber – each subscriber is a name and a URL 
curl -X POST   -H "Content-Type: application/json"   -d '{"name":"Grace","URI":"http://grace.example.com"}'   http://localhost:5000/add-subscriber 

curl -X POST   -H "Content-Type: application/json"   -d '{"name":"Ada","URI":"http://ada.example.com"}'   http://localhost:5000/add-subscriber 

curl -X POST   -H "Content-Type: application/json"   -d '{"name":"Alan","URI":"http://example.com"}'   http://localhost:5000/add-subscriber 

# 3. There is one endpoint for deleting subscribers – supplying only the subscriber's name
curl -X DELETE   -H "Content-Type: application/json"   -d '{"name":"Grace"}'   http://localhost:5000/delete-subscriber  

# 4. There is one endpoint for returning a list of all subscribers and their URLs 
curl -X GET   http://localhost:5000/list-subscribers

# 5. There is one endpoint for updating the published subject and notifying all subscribers 
## a. The notifications can be print statements on the backend 
curl -X POST   -H "Content-Type: application/json"   -d '{"subject-update":"New Subject"}'   http://localhost:5000/update-and-notify

## b. The backend should be run in one terminal and another terminal should be used for testing with curl

curl -X POST -H "Content-Type: application/json" -d '{"subject-update":"buy IBM"}' http://localhost:5000/update-and-notify
output found in the terminal where the publisher.py server is running
output from the terminal

You updated the subject to: buy IBM
Notifying Grace at http://grace.example.com of the new subject: buy IBM
Notifying Ada at http://ada.example.com of the new subject: buy IBM
Notifying Alan at http://example.com of the new subject: buy IBM

Remember that publisher does not save subscribers to file or database; they are only stored in memory
upon restarting the server, all subscribers will be lost

## Tech stack

- Python: 3.12 (project virtual environment metadata)
- Flask: version not pinned by the project
- pytest: used by the test files; version not pinned by the project

## Architecture

![Lab 5 architecture](architecture.svg)