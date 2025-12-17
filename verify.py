import requests
import time
import sys

base_url = "http://localhost:8080/notify"

def verify():
    print("Sending Notification...")
    try:
        resp = requests.post(base_url, json={"userId": "testUser", "type": "EMAIL", "message": "Verify Me"})
        resp.raise_for_status()
        data = resp.json()
        print(f"Response: {data}")
        notification_id = data['notificationId']
        
        print(f"Waiting 2 seconds for processing...")
        time.sleep(2)
        
        print(f"Checking status for {notification_id}...")
        resp_get = requests.get(f"{base_url}/{notification_id}")
        resp_get.raise_for_status()
        data_get = resp_get.json()
        print(f"Final Status: {data_get}")
        
        if data_get['status'] == 'SENT':
            print("SUCCESS: Notification sent successfully.")
        else:
            print(f"FAILURE: Status is {data_get['status']}")
            sys.exit(1)
            
    except Exception as e:
        print(f"Error: {e}")
        sys.exit(1)

if __name__ == "__main__":
    verify()
