# Membership Records CLI

A Java command-line application for importing membership records, adding a
member, and writing the result to a text file. It uses a hash table keyed by
phone number to detect duplicate records.

Built in 2024.

## Features

- Reads member records from a pipe-separated text file.
- Accepts a new member's details through command-line options.
- Checks whether the new member's phone number is already registered.
- Writes the new record, optionally alongside existing members.

## Build and run

Requires JDK 14 or newer. Run from the project root:

```sh
javac -d build src/Membership.java src/Person.java
java -cp build Membership -firstname=Taylor -lastname=Example -phone=2025550103 -NewYork=false -inputFile=examples/members -outputFile=build/members -addAllInfo=true
```

The output is written to `build/members.txt`. The program expects all seven
options, and automatically appends `.txt` to the input and output file paths.
It also creates an empty file at the output path without the extension.

## Record format

Each line has a first name, last name, phone number, and New York residency flag:

```text
Alex | Example | 2025550101 | true
```

The parser expects the spaces around `|` shown above. Example records use
fictional names and reserved example phone numbers.

With `-addAllInfo=true`, the example run produces:

```text
Alex | Example | 2025550101 | true
Taylor | Example | 2025550103 | false
```

Existing-record order can vary because the program enumerates a hash table.
Use a phone number already present in the input to see duplicate detection.
