# Virtual File System & Directory Tree

A Java mini project that models files and folders in memory using the **Composite pattern**.
`FileItem` and `Folder` both implement `FileSystemNode`, so the size of any folder is calculated
**recursively** without checking whether a child is a file or a folder.

## Features
- Build a directory tree of unlimited depth
- Recursive size calculation (`getSize()`)
- Add, remove and recursively search nodes
- Indented tree display

## Project structure
```
virtual-file-system/
├── src/
│   ├── FileSystemNode.java   # interface (common operations)
│   ├── FileItem.java         # leaf: a single file
│   ├── Folder.java           # composite: holds files and folders
│   └── Main.java             # demo driver
├── docs/
│   └── Virtual_File_System_Report.pdf   # project report
├── .gitignore
└── README.md
```

## OOP concepts used
Interface, polymorphism, encapsulation, composition, recursion, collections (`ArrayList`),
`Optional`, exception handling.

## Requirements
JDK 17 or later.

## Compile and run
```bash
mkdir out
javac -d out src/*.java
java -cp out Main
```

## Sample output
```
=== Directory Tree ===
+-- [root] (331956 B)
    +-- [Documents] (6656 B)
        |-- resume.pdf (2048 B)
        |-- notes.txt (512 B)
        +-- [Work] (4096 B)
            |-- report.docx (4096 B)
    +-- [Pictures] (325000 B)
        |-- photo1.jpg (150000 B)
        |-- photo2.jpg (175000 B)
    |-- readme.md (300 B)

Total size of root: 331956 B
Size of Documents: 6656 B

Searching for 'report.docx': report.docx
After deleting readme.md, root size: 331656 B
```

## Author
D. Yuvathi Saraswathy (Reg. No. 2117250010108) - CCE, Section B, Object Oriented Programming (CS23312)
