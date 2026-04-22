# Quiz Console App

A simple console-based quiz application written in Java. The program asks multiple-choice questions in the terminal, stores the user's answers, and prints the final score at the end.

## Features

- Runs entirely in the console
- Contains 5 pre-defined quiz questions
- Accepts user input for each question
- Calculates and displays the final score

## Project Structure

- `main.java` - application entry point
- `question.java` - model class for quiz questions
- `questionService.java` - quiz logic, user input handling, and score calculation

## How It Works

1. The program creates a `questionService` object.
2. A fixed set of questions is loaded in memory.
3. Each question and its four options are shown in the console.
4. The user enters an answer for every question.
5. The app compares the entered values with the correct answers and prints the score.

## Requirements

- Java JDK 8 or later

## Compile and Run

Open a terminal in the project folder and run:

```bash
javac main.java question.java questionService.java
java main
```

## Example

```text
Question No. : 1
Question : Which data structure uses FIFO (First In First Out)?
Options :
1. Stack
2. Queue
3. Tree
4. Graph
Queue
...
Your Score is: 5 out of 5
```

## Notes

- Answers are currently checked against the exact text of the correct option, so the user should type the option value exactly as expected.
- Questions are hardcoded inside `questionService.java`.
- The project uses lowercase class names, which works for learning purposes, though Java convention usually uses PascalCase for class names.

## Future Improvements

- Accept numeric option input such as `1`, `2`, `3`, or `4`
- Validate invalid or empty answers
- Load questions from a file or database
- Randomize question order
- Improve question text and formatting
