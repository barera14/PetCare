@echo off
chcp 65001 > nul
javac -encoding UTF-8 -d out -sourcepath src src\petcare\App.java
java -cp out petcare.App 8080
