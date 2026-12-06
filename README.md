# Real-time Polling App

A terminal-based polling and chat application built with Java sockets. Multiple clients can connect to a single server, chat with each other in real time, and vote on a shared poll.

This is a learning project written from scratch to practice sockets, threads, and shared state management.

## Features

- **Multiple clients:** The server starts a separate thread for each connected client, so it can serve many users at the same time.
- **Usernames:** Each user is asked for a name when they connect, and messages are shown with that name.
- **Real-time chat (broadcast):** A message sent by one user is delivered to everyone connected.
- **Poll:** Each user can vote once. Votes are stored on the server.
- **Event-driven client:** The client listens for server messages on a separate background thread, so incoming messages appear instantly while the user is typing.
- **Thread safety:** The list of connected clients uses `CopyOnWriteArrayList`, and vote counting is protected by `synchronized` methods.

## Requirements

- Java JDK 11 or later

## Running

Compile:

```bash
javac *.java
```

Start the server:

```bash
java Server
```

Open as many clients as you like, each in a separate terminal:

```bash
java Client
```

When a client starts, enter a username first. Then you can send messages or use commands.

The server runs on `127.0.0.1`, port `5050`. Press `Control + C` to stop it.

## Commands

| Command | Description |
|---|---|
| `/oy <number>` | Votes for the given option. Example: `/oy 1` |
| `/sonuc` | Shows the current poll results |
| `/yardim` | Shows the list of commands |
| `çıkış` | Exits the client |

Any line that does not start with `/` is sent to everyone as a chat message.

Poll question: **En sevdiğim dil hangisi?** (*Which is my favorite language?*) Options: `1) java`, `2) python`, `3) C`

> The commands and in-app messages are in Turkish: `oy` = vote, `sonuc` = results, `yardim` = help, `çıkış` = exit.

## Project structure

| File | Responsibility |
|---|---|
| `Server.java` | Accepts connections, starts a thread for each client, handles commands, and broadcasts messages to everyone. |
| `Client.java` | Connects to the server. The main thread reads from the keyboard and sends; a listener thread prints incoming messages. |
| `Poll.java` | Holds the poll question, options, and votes. Enforces the voting rules (valid option number, one vote per user). |

## What I learned

- Setting up TCP connections with `ServerSocket` and `Socket`
- The `InputStream` / `OutputStream` layers: `BufferedReader`, `InputStreamReader`, `PrintWriter`
- The difference between checked and unchecked exceptions
- Blocking calls (`accept`, `readLine`, `nextLine`) and why they require threads
- Concurrency with threads and lambdas
- Race conditions, `synchronized`, and thread-safe collections
- Designing a simple text protocol (commands vs. chat messages)
