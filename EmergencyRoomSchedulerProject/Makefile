# You must have a JDK installed to have access to javac and java commands
JAVAC=javac
JAVA=java
JUNIT_LIB=lib/junit-4.13.2.jar
HAMCREST_LIB=lib/hamcrest-core-1.3.jar
SRC=.
CLASSPATH=$(SRC):$(JUNIT_LIB):$(HAMCREST_LIB)

# Classes to compile
CLASSES=$(SRC)/Main.java $(SRC)/Patient.java $(SRC)/EmergencyRoomScheduler.java
TESTS=$(SRC)/EmergencyRoomSchedulerTest.java

# Target to compile all classes
compile:
	$(JAVAC) -cp $(CLASSPATH) $(CLASSES)

# Target to compile all tests
compile-tests:
	$(JAVAC) -cp $(CLASSPATH) $(TESTS)

# Target to run the main class with given input
test-run: compile
	$(JAVA) -cp $(CLASSPATH) Main < input.txt

# Target to run tests
test: compile compile-tests
	$(JAVA) -cp $(CLASSPATH) org.junit.runner.JUnitCore \
		EmergencyRoomSchedulerTest

# Clean the project
clean:
	rm -f $(SRC)/*.class
