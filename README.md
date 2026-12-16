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

This data can't just be changed, because it has to match the microbe's real life. Energy changes when it eats or divides, species is given at birth, and generation depends on the parents.

**Why does `tick()` save `before`, even though a daughter could not divide in its first tick anyway?**

It is needed to remember how many microbes there were at the start of the day. Then new babies don't take part in dividing on the same day, they start only from the next day. Right now a baby couldn't divide anyway, but `before` is still needed because tomorrow the rules might change so that a baby could divide on its first day, and `before` won't let it do that.

**One bug I met and how I fixed it**

In `strongest()` I saved the microbe's energy instead of the microbe itself. So instead of the microbe object I stored just a number, like 90. I had to remove `.getEnergy()` so that the program would remember the microbe itself.

## 5. AI use

Tool: Claude (Anthropic), in a chat.

I started this assignment without knowing Java, and I used AI a lot, beyond explanations and bug finding:

- **Explanations:** Java basics, classes, constructors, arrays, loops, and how each method should work.
- **Microbe.java and PetriDish.java:** Claude gave me skeletons for most methods with blanks, hints and often the exact pieces to put into the blanks. I filled them in and typed the code. Claude found my mistakes and often showed me the corrected line.
- **Main.java:** Claude wrote the structure of the loop and the printing lines. I filled in the method calls and created the microbes. Claude helped adjust sizes and energies so the output shows divisions, deaths and survivors.
- **PetriTests.java:** Claude wrote the tests and gave me the expected values. I entered them and ran the tests.
- **Class diagram:** Claude wrote the PlantUML text, I rendered it on planttext.com.
- **README:** Claude wrote sections 1, 2, 3 and 5. For section 4 Claude explained the questions to me, I answered in Russian and Claude translated my answers into English.
- **Other:** help with IntelliJ and GitHub setup, commit messages, cropping the screenshots.

I keep the chat with all the prompts and can show it.
