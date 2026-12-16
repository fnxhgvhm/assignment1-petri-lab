# Petri Lab

Omarova Zhanel, IT-2605

## 1. What the program does

Petri Lab is a small simulation of microbes living in a Petri dish. Each microbe has a name, species, energy and size. It can eat, spend energy every day, divide in two when its energy is 80 or more, and die when its energy reaches 0. The dish keeps the microbes in an array, moves time forward one day at a time and can remove the dead ones. `Main` runs a 10-day simulation and prints a report after each day.

## 2. How to compile and run

Java 17 or newer:

    javac -d out src/*.java
    java -cp out Main
    java -cp out PetriTests

## 3. Screenshots

Main output:

![Main output](docs/screenshots/main-output.png)

All tests passing:

![Tests passing](docs/screenshots/tests-output.png)

Class diagram:

![Class diagram](docs/classes.png)

## 4. Questions

**Why is there no setter for species, energy and generation?**

We don't use setters for this data because it should only change when something actually happens to the microbe. For example, its energy changes when it eats or divides. Species is set at birth and never changes, and generation depends on its parents.

**Why does `tick()` save `before`, even though a daughter could not divide in its first tick anyway?**

Basically, `before` remembers how many microbes we had before the day started. This way, babies born during the day don't get processed until the next day. Right now a baby couldn't divide anyway, but the rules might change tomorrow so that it could, and `before` still won't let it divide on its first day.

**One bug I met and how I fixed it**

In `strongest()` I saved the microbe's energy instead of the microbe itself. So instead of the microbe object I stored just a number, like 90. I had to remove `.getEnergy()` so that the program would remember the microbe itself.

## 5. AI use

Tool: Claude (Anthropic), in a chat.

I started this assignment without knowing Java, so I used AI quite a lot during the work.

- **Explanations:** Java basics, classes, constructors, arrays, loops, and how different methods work.
- **Coding help:** Claude sometimes gave me hints and suggestions when I was writing the code or trying to fix mistakes. I also asked it to explain parts of the code I didn't understand.
- **PetriTests.java:** Claude helped me understand how to write tests and what results to expect.
- **Class diagram:** Claude wrote the PlantUML text, and I rendered it on planttext.com.
- **README:** I wrote the README with some help from Claude. It helped me with the English wording and structure. For section 4, Claude explained the questions, I wrote my answers in Russian, and then it helped me translate them into English and improve a few phrases.
