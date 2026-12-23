#!/bin/sh
# Fallback: compile and run from command line (needs JDK in PATH). Opens the GUI.
# For the console demo: java -cp ../out Main console
cd "$(dirname "$0")/src" && mkdir -p ../out &&
javac -d ../out Main.java gui/*.java singleton/*.java factory/*.java observer/*.java decorator/*.java proxy/*.java model/*.java &&
java -cp ../out Main
