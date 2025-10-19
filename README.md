Question 1c-Accommodation Area Manager


## Compile and Run

### Method 1: Direct compilation and execution

Compile:

    javac *.java

Run:

    java Main

### Method 2: Create JAR file

Compile first:

    javac *.java

Create JAR file:

    jar cvfe AccommodationManager.jar Main *.class

Run JAR file:

    java -jar AccommodationManager.jar

Commands:
 S - Select active area (G=Gym, P=Swimming)
 W - Prompt for integer n and add n occupants to active area
 X - Prompt for integer n and remove n occupants (not below zero)
 Y - Prompt for light number 1-3 and switch ON
 Z - Prompt for light number 1-3 and switch OFF
 R - Report status
 Q - Quit

Input validation: integers only; lights must be 1-3.
