from kafka import KafkaProducer
import json
import time
import random
from datetime import datetime

producer = KafkaProducer(
    bootstrap_servers='localhost:9092',
    value_serializer=lambda v: json.dumps(v).encode('utf-8')
)

event_types = ["view", "cart", "purchase"]

def generate_event():
    return {
        "user_id": random.randint(1, 100),
        "product_id": random.randint(1000, 2000),
        "event_type": random.choice(event_types),
        "amount": round(random.uniform(10, 2000), 2),
        "event_time": datetime.utcnow().isoformat()
    }

while True:
    event = generate_event()

    print("Sending:", event)

    producer.send("ecommerce-events", value=event)

    producer.flush()

    time.sleep(1)