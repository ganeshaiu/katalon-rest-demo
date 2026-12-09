import json
import uuid
from http.server import BaseHTTPRequestHandler, HTTPServer
from urllib.parse import parse_qs, urlparse

ITEMS = {}


class GroceryApiHandler(BaseHTTPRequestHandler):
    def _send_json(self, status_code, payload):
        body = json.dumps(payload).encode("utf-8")
        self.send_response(status_code)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def do_POST(self):
        parsed = urlparse(self.path)
        if parsed.path != "/objects":
            self._send_json(404, {"error": "Not found"})
            return

        length = int(self.headers.get("Content-Length", 0))
        raw = self.rfile.read(length).decode("utf-8") if length > 0 else "{}"
        payload = json.loads(raw)

        item_id = uuid.uuid4().hex[:12]
        item = {
            "id": item_id,
            "name": payload.get("name"),
            "data": payload.get("data", {}),
        }
        ITEMS[item_id] = item
        self._send_json(200, item)

    def do_GET(self):
        parsed = urlparse(self.path)
        parts = [p for p in parsed.path.split("/") if p]
        query = parse_qs(parsed.query)

        if len(parts) == 2 and parts[0] == "objects":
            item_id = parts[1]
            item = ITEMS.get(item_id)
            if not item:
                self._send_json(404, {"error": f"Object {item_id} not found"})
                return
            self._send_json(200, item)
            return

        if len(parts) == 1 and parts[0] == "objects":
            results = list(ITEMS.values())
            if "sku" in query:
                results = [i for i in results if i.get("data", {}).get("sku") == query["sku"][0]]
            if "status" in query:
                results = [i for i in results if i.get("data", {}).get("status") == query["status"][0]]
            if "category" in query:
                results = [i for i in results if i.get("data", {}).get("category") == query["category"][0]]
            if "minPrice" in query:
                min_p = int(query["minPrice"][0])
                results = [i for i in results if int(i.get("data", {}).get("unit_price", 0)) >= min_p]
            if "maxPrice" in query:
                max_p = int(query["maxPrice"][0])
                results = [i for i in results if int(i.get("data", {}).get("unit_price", 0)) <= max_p]
            self._send_json(200, results)
            return

        self._send_json(404, {"error": "Not found"})

    def do_DELETE(self):
        parsed = urlparse(self.path)
        parts = [p for p in parsed.path.split("/") if p]
        if len(parts) == 2 and parts[0] == "objects":
            item_id = parts[1]
            if item_id in ITEMS:
                del ITEMS[item_id]
                self._send_json(200, {"message": f"Object with id = {item_id} has been deleted."})
                return
            self._send_json(404, {"error": f"Object {item_id} not found"})
            return
        self._send_json(404, {"error": "Not found"})

    def log_message(self, format, *args):
        print(f"[mock-api] {self.address_string()} - {format % args}", flush=True)


if __name__ == "__main__":
    server = HTTPServer(("0.0.0.0", 8080), GroceryApiHandler)
    print("Grocery mock REST API listening on http://localhost:8080", flush=True)
    server.serve_forever()
