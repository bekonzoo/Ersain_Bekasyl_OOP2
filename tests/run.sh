#!/bin/sh
set -eu

javac -d out src/*.java tests/VehicleTest.java
java -cp out Main > out/actual.txt
java -cp out VehicleTest >> out/actual.txt
diff -u tests/expected.txt out/actual.txt
echo "All vehicle tests passed."
