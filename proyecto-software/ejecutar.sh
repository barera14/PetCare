#!/bin/sh
javac -encoding UTF-8 -d out -sourcepath src src/petcare/App.java && java -cp out petcare.App 8080
