HostelMate: Smart Hostel Room Allocation System
Plain Java Version - No Maven

How to open in IntelliJ:
1. Open IntelliJ IDEA.
2. Click File > Open.
3. Select the HostelMate-Simple folder.
4. Set Project SDK to JDK 25.
5. Mark the src folder as Sources Root if IntelliJ does not do it automatically.
6. Mark the resources folder as Resources Root.
7. Run com.hostelmate.Main.
8. Add VM option if required: --enable-preview

How to run from Windows Command Prompt:
1. Install JDK 25 and add it to PATH.
2. Open this folder in Command Prompt.
3. Run:
   compile-run.bat

How to run from Git Bash / Mac / Linux:
1. Install JDK 25 and add it to PATH.
2. Open this folder in terminal.
3. Run:
   ./compile-run.sh

Manual compile command:
javac --enable-preview --release 25 -d out src/com/hostelmate/model/*.java src/com/hostelmate/service/*.java src/com/hostelmate/util/*.java src/com/hostelmate/demo/*.java src/com/hostelmate/Main.java

Copy resource files:
copy resources\*.properties out\     [Windows]
cp resources/*.properties out/       [Mac/Linux/Git Bash]

Manual run command:
java --enable-preview -cp out com.hostelmate.Main

Important:
This project uses Java 25 features, so JDK 25 is recommended. The project is intentionally kept as a simple console Java project without Maven because the assignment focuses on Java features.
