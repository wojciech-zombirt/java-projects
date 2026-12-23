# Java projects
Three console programs written in plain Java, from my Java course at university.

## shopping-list
Build a shopping list from a product catalogue stored in a CSV file, then save it to a file.
Reading files, printing and picking products are kept in separate classes.

    cd shopping-list
    javac -d bin $(find src -name "*.java")
    java -cp bin console.ShoppingMenu

## telephone-directory
A phone book for people and companies, sorted by number. It rejects duplicate numbers.
Uses an abstract class, `Comparable` and a `TreeMap`. The entries are made up.

    cd telephone-directory
    javac -d bin $(find src -name "*.java")
    java -cp bin console.DirectoryApp

## vector-sum
Adds any number of vectors typed in the console. If their lengths differ, it says so and asks again.

    cd vector-sum
    javac -d bin src/*.java
    java -cp bin VectorSumProgram 2
