#!/usr/bin/env bash
set -e
# HostelMate plain Java runner - no Maven required
# Requires JDK 25 installed and added to PATH

mkdir -p out

javac --enable-preview --release 25 -d out \
  src/com/hostelmate/model/*.java \
  src/com/hostelmate/service/*.java \
  src/com/hostelmate/util/*.java \
  src/com/hostelmate/demo/*.java \
  src/com/hostelmate/Main.java

cp resources/*.properties out/

java --enable-preview -cp out com.hostelmate.Main
