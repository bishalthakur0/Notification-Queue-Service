import requests
import concurrent.futures
import time
import random

BASE_URL = "http://localhost:8080"
NUM_REQUESTS = 100
CONCURRENCY = 10

def send_notification(i):
    payload = {
        "userId": f"user-{i}",
        "type": "EMAIL",
        "message": f"Load Test Message {i}"
    }
    start_time = time.time()
    try:
        response = requests.post(f"{BASE_URL}/notify", json=payload)
        latency = (time.time() - start_time) * 1000 # ms
        return response.status_code, response.json().get("notificationId"), latency
    except Exception as e:
        return 500, None, 0

def check_status(notification_id):
    try:
        response = requests.get(f"{BASE_URL}/notify/{notification_id}")
        return response.json().get("status")
    except:
        return "UNKNOWN"

def main():
    print(f"Starting load test with {NUM_REQUESTS} requests, concurrency {CONCURRENCY}...")
    
    start_total = time.time()
    notification_ids = []
    latencies = []

    with concurrent.futures.ThreadPoolExecutor(max_workers=CONCURRENCY) as executor:
        futures = [executor.submit(send_notification, i) for i in range(NUM_REQUESTS)]
        
        for future in concurrent.futures.as_completed(futures):
            status, notif_id, latency = future.result()
            if status == 200 and notif_id:
                notification_ids.append(notif_id)
                latencies.append(latency)
            else:
                print(f"Request failed: {status}")

    duration_ingestion = time.time() - start_total
    avg_latency = sum(latencies) / len(latencies) if latencies else 0
    
    print(f"\n--- Ingestion Metrics ---")
    print(f"Total Requests: {NUM_REQUESTS}")
    print(f"Successful Ingestions: {len(notification_ids)}")
    print(f"Total Time for Ingestion: {duration_ingestion:.2f}s")
    print(f"Avg API Latency: {avg_latency:.2f}ms")
    
    print(f"\n--- Processing Metrics (Polling) ---")
    # Poll until all are processed (SENT or FAILED)
    pending_ids = list(notification_ids)
    start_processing = time.time()
    
    while pending_ids:
        # Check a batch or random sample to avoid hammering too hard, 
        # but for accurate measurement we should check all.
        # Let's check all but with a small sleep
        still_pending = []
        for nid in pending_ids:
            status = check_status(nid)
            if status not in ["SENT", "FAILED"]:
                still_pending.append(nid)
        
        pending_ids = still_pending
        if pending_ids:
            print(f"Remaining pending: {len(pending_ids)}...")
            time.sleep(1)
        
        # Timeout safety
        if time.time() - start_processing > 60:
            print("Timeout waiting for processing!")
            break

    total_duration = time.time() - start_total
    print(f"All processed!")
    print(f"Total Test Duration: {total_duration:.2f}s")

if __name__ == "__main__":
    main()
