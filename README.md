# Real-Time E-Commerce Analytics Platform

## Overview

Real-time streaming analytics pipeline built using:

- Apache Kafka
- Apache Spark Structured Streaming
- Scala
- PostgreSQL
- Docker
- Power BI

## Architecture

Kafka Producer
↓
Kafka Topic (ecommerce-events)
↓
Spark Structured Streaming
↓
PostgreSQL
↓
Power BI DirectQuery Dashboard

## Execution Instructions

1. Keep the Docker App open
2. Open powershell and navigate to project path, then execute - *docker-compose up -d*
3. Verify whether your postgres, kafka and pgAdmin running or not - *docker ps*
4. Once they are running, execute the producer - *python producer/app.py*
5. Then verify whether kafka able to receive the messages or not.
6. Open the Localhost to view the pgAdmin UI. and create the DB and tables.(Make sure to edit the table names in the code if you changed them)
7. Once all validations are done, execute the *Main.scala*. 
8. You will be able to see tables getting loaded in pgAdmin UI.



## Features

- Real-time event ingestion
- Revenue analytics
- Product analytics
- 1-hour window aggregations
- Checkpointing and fault tolerance
- DirectQuery Power BI dashboard

## Tech Stack

- Scala
- Apache Spark
- Apache Kafka
- PostgreSQL
- Docker
- Power BI