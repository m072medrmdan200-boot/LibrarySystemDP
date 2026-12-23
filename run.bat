@echo off
rem Fallback: compile and run from command line (needs JDK in PATH). Opens the GUI.
rem For the console demo: java -cp ..\out Main console
cd /d "%~dp0src"
if not exist ..\out mkdir ..\out
javac -d ..\out Main.java gui\*.java singleton\*.java factory\*.java observer\*.java decorator\*.java proxy\*.java model\*.java
java -cp ..\out Main
pause
