# Notes

## Difference betwen request/response model and a websocket model

When it comes to request/response model, a client sends a request to the server, then server sends a response back to the client and the connection between them stops. It opens with a request and closes after the response is sent.

But with websockets, the connection is always present and the and everyone who is connected together can see the changes of each other live, without delay (assumming they have a stable internet)

## Frontend and Backend as one repository or separate for each

There is no problem when it comes to putting both in one repository, because together they represent a full project, one application. They wouldn't function as intended without each other.

But if, for example, a project has multiple implementation of frontend (desktop app, website, mobile app, etc), then it would be wise to separate frontend and backend, so you don't have to create a backend for each app separately, but can reuses what already exists

### TODO: Replace setAllowedOrigins("*") with the actual frontend origin before deployment

## WebSocket HelloWorld

I got a WebSocket connection working between frontend and backend. When I send a message from the front, the backend echos it back at me

Key files:
- `WebSocketConfig.java`
  Enables WebSocket support and registers the handler at /ws

- `EchoWebSocketHandler.java`
  Receives a messages and echos it back

- `test-websocket.html` 
  Basic UI to test if the connection works

What I learned:
- @Configuration tells the SpringBoot to scan/instantiate this class at startup
- @EnableWebSocket turns on the WebSocket
- @Override is a compiler safety check
- A WebSocket session represents a connection
- A TextMessage is a one pice of data being sent on that connection
- setAllowedOrigins("*") is convenient for development, but on production it has to be changed.

What I still don't fully understand:
- I don't have deep knowledge or decent understanding in any of them, I just know on surface level