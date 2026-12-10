from http.server import BaseHTTPRequestHandler, HTTPServer
import json


class BackendHandler(BaseHTTPRequestHandler):

    def do_GET(self):

        if self.path == "/products":
            data = {
                "service": "Product Backend",
                "products": [
                    {"id": 1, "name": "Laptop", "price": 55000},
                    {"id": 2, "name": "Keyboard", "price": 1500},
                    {"id": 3, "name": "Mouse", "price": 800}
                ]
            }
            self.send_response(200)
        else:
            data = {"message": "Endpoint not found"}
            self.send_response(404)

        self.send_header("Content-Type", "application/json")
        self.end_headers()
        self.wfile.write(json.dumps(data).encode("utf-8"))


server = HTTPServer(("127.0.0.1", 8082), BackendHandler)

print("Backend server running on port 8082")

server.serve_forever()
