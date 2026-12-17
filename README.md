# FSM Designer 🔁

An interactive command-line tool for designing, running, saving and loading **finite state machines (FSMs)**, written in plain Java.
Built as our **SE 116** team project at Izmir University of Economics.

## ✨ Features

- Define **symbols, states, initial / final states and transitions** with simple commands
- **Run an input string** through the machine and see the full state sequence plus the result (`YES` = accepted, `NO` = rejected)
- **Validation** with clear `ERROR` / `WARNING` messages (unknown symbols, invalid states, overridden transitions)
- **Multi-line commands** ending with `;` and comment lines starting with `;`
- **Save & load**: export the machine as a command file (`PRINT`) or as a binary file using Java serialization (`COMPILE` / `LOAD`)
- **Session logging** to a file (`LOG`)
- **Script mode**: pass a command file as an argument and it runs every command in it

## ⌨️ Commands

| Command | What it does |
|---|---|
| `SYMBOLS 0 1;` | Adds input symbols (single letters or digits) |
| `STATES Q0 Q1;` | Adds states (the first state ever added becomes the initial state) |
| `INITIAL-STATE Q0;` | Sets the initial state |
| `FINAL-STATES Q1;` | Marks accepting states |
| `TRANSITIONS 1 Q0 Q1, 0 Q0 Q0;` | Adds transitions as `symbol current next`, separated by commas |
| `EXECUTE 1101;` | Runs the input and prints the state sequence + `YES`/`NO` |
| `PRINT;` / `PRINT file.txt;` | Prints the FSM, or writes it to a file as commands |
| `COMPILE fsm.bin;` / `LOAD fsm.bin;` | Saves / loads the FSM as a binary file |
| `LOG log.txt;` / `LOG;` | Starts / stops logging the session |
| `CLEAR;` | Resets the machine |
| `EXIT;` | Quits |

## 🧪 Example

A machine that accepts binary strings with an **odd number of 1s**:

```
? SYMBOLS 0 1;
? STATES Q0 Q1;
? FINAL-STATES Q1;
? TRANSITIONS 0 Q0 Q0, 1 Q0 Q1, 0 Q1 Q1, 1 Q1 Q0;
? EXECUTE 1101;
Q0 Q1 Q0 Q0 Q1 YES
```

## 🗂 Project structure

| File | Responsibility |
|---|---|
| `FSMDesigner.java` | Entry point |
| `CommandParser.java` | Reads, parses and executes commands; logging and error messages |
| `FSM.java` | Holds symbols, states, transitions, initial and final states |
| `Transition.java` | A single `symbol, current state → next state` rule with validation |
| `StateSequenceRunner.java` | Runs an input string and decides accept / reject |
| `FSMSerializer.java` | Saves and loads FSMs with Java serialization |

## ▶️ Running it

Requires **Java 17+**.

```bash
javac -d out src/*.java
java -cp out FSMDesigner              # interactive mode
java -cp out FSMDesigner commands.txt # run commands from a file
```
