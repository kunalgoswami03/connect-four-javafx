
Team Information
----------------
- Name: Kunal Goswami
- Student ID: 219878420

- Name: Ridwaan Hassan
- Student ID: 218989962

# Design Explanation

## MVC

### Model
`ConnectFourBoard` and `ConnectFour` are the main model classes.  
They handle the game logic, including:
- making moves
- tracking player turns
- detecting winners and draws
- storing the current game state

These classes do not depend on JavaFX, which keeps the model separate from the user interface.

### View
The main view classes are:
- `BoardView`
- `CellView`
- `ControlPanel`
- `StatusView`

These classes are responsible for displaying the game to the user.  
They observe the model and update the interface when the model changes.

### Controller
The main controller/event-handling classes are:
- `DropTokenEventHandler`
- `ConnectFourApplication`

These classes handle user actions such as:
- making moves
- undo/redo
- save/load
- opponent selection

The controller updates the model, and the model updates the views through the Observer pattern.

## Observer Pattern
The model communicates with the view using the Observer pattern.  
The view classes observe the model, and when the model changes, the views update automatically.

## Strategy Pattern
`Player` is the strategy interface.  
The concrete strategy classes are:
- `PlayerHuman`
- `PlayerRandom`
- `PlayerGreedy`

These strategies define how a move is chosen through the `getMove()` method.

The opponent choice in the GUI allows different strategies to be selected at runtime.  
This makes the design flexible and follows the Open/Closed Principle, because new strategies can be added later without changing the existing strategy structure.

## Command Pattern
`GameCommand` is the command interface.  
`DropTokenCommand` is the concrete command class.

Each move is represented as a command object with:
- `execute()`
- `undo()`

`CommandManager` maintains the undo and redo stacks.

This provides clean undo/redo support without placing all undo logic directly inside the model.