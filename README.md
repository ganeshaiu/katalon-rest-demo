# Katalon Grocery API & Kafka Tests

Katalon Studio project covering:
- `TC01_REST_Check_By_SKU`: creates a grocery item via `POST /objects`, fetches it by SKU query param, and verifies `data.sku`.
- `TC02_REST_Check_By_Status`: creates a grocery item and verifies the `GET` response by `data.status`.
- `TC03_REST_Check_By_Price_Range`: creates a grocery item and verifies `data.unit_price` falls within the expected range.
- `TC04_REST_Check_By_Category`: creates a grocery item and verifies the `GET` response by `data.category`.
- `TC05_Kafka_Consumer`: consumes grocery order events from the `grocery.orders.events` Kafka topic and validates them against `Data Files/kafka_expected_events.csv`.

## Setup

1. Download Kafka client dependencies into `Drivers/`:
   ```bash
   gradle katalonCopyDependencies
   ```

2. Start the local mock REST API (listens on `http://localhost:8080`):
   ```bash
   python3 mock-api/server.py
   ```
   Leave this terminal open while running tests (press `Ctrl+C` to stop it, or run with `&` in the background and stop with `pkill -f mock-api/server.py`).

3. Start Kafka and seed sample grocery events:
   ```bash
   docker compose up -d
   ```

4. Run the suite in Katalon Studio (`Test Suites/TS_API_And_Kafka_Suite`) or via CLI:
   ```bash
   katalonc -noSplash -runMode=console -projectPath="$(pwd)" -retry=0 -testSuitePath="Test Suites/TS_API_And_Kafka_Suite" -executionProfile="default"
   ```

## Configuration

Environment settings live in `Profiles/default.glbl`:
- `BASE_API_URL` (`http://localhost:8080`)
- `KAFKA_BOOTSTRAP_SERVERS` (`localhost:9092`)
- `KAFKA_TOPIC` (`grocery.orders.events`)
- `KAFKA_GROUP_ID` (`katalon-qa-consumer-group`)
- `KAFKA_POLL_TIMEOUT_SEC` (`15`)
