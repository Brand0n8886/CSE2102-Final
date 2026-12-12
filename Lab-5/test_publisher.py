import requests
import responses

BASE = "http://localhost:5000"

def add_subscriber(name, uri):
    resp = requests.post(f"{BASE}/add-subscriber", json={"name": name, "URI": uri})
    return resp.json()

def list_subscribers():
    resp = requests.get(f"{BASE}/list-subscribers")
    return resp.json()

def delete_subscriber(name):
    resp = requests.delete(f"{BASE}/delete-subscriber", json={"name": name})
    return resp.status_code, resp.json()

@responses.activate
def test_add_and_list():
    responses.add(
        method=responses.POST,
        url=f"{BASE}/add-subscriber",
        json={"message": "You sent name: Alice and address: http://localhost:5000/"},
        status=200
    )
    expected = {"Alice": "http://localhost:5000/"}
    responses.add(
        method=responses.GET,
        url=f"{BASE}/list-subscribers",
        json=expected,
        status=200
    )
    add_subscriber("Alice", "http://localhost:5000/")
    result = list_subscribers()
    assert result == expected

@responses.activate
def test_delete_not_found():
    responses.add(
        method=responses.DELETE,
        url=f"{BASE}/delete-subscriber",
        json={"message": "Subscriber Nobody not found"},
        status=404
    )
    status, body = delete_subscriber("Nobody")
    assert status == 404
    assert body == {"message": "Subscriber Nobody not found"}

if __name__ == "__main__":
    test_add_and_list()
    test_delete_not_found()
    print("All tests passed!")   