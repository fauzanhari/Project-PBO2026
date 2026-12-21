#!/bin/sh
cd "$(dirname "$0")"
mkdir -p bin
javac -d bin -cp "lib/*" src/*.java && java -cp "bin:lib/*" Main
