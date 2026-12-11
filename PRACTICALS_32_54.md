# Java Practicals 32-54

Each `java<number>` folder contains a standalone `Main.java` for that practical. Compile and run an example from its folder:

```text
javac Main.java
java Main
```

## Folder topics

- `java32` guarded `wait`/`notify` communication; `java33` bounded producer-consumer buffer
- `java34` JDBC connection and metadata; `java35` JDBC URL, driver, and `DriverManager`; `java36` table creation
- `java37` `Statement`; `java38` parameterized `PreparedStatement`; `java39` safe query and resource handling
- `java40` CRUD and transactions; `java41` `ResultSet` cursor and typed getters; `java42` mapping rows to objects
- `java43` lambda syntax and functional interfaces; `java44` method references
- `java45` stream sources, pipelines, and laziness; `java46` common intermediate stream operations
- `java47` generic classes and methods; `java48` bounded type parameters and wildcards
- `java49` byte streams; `java50` character streams and `StreamTokenizer`; `java51` copying files with byte streams
- `java52` CSV read/write; `java53` CSV validation and collection import; `java54` validated collection export with safe resource handling

The JDBC examples in `java34` through `java42` need MySQL, the MySQL JDBC driver, and a database named `practical_db`. In each example, replace `your_password` with your own database password. The table examples use a `students` table with `id` and `name` columns.

The file examples create their sample files in the current folder. `java53` reads `java53-students.csv`; `java54` reads `java54-input.csv`. Both CSV files need a heading row followed by rows like `1,Asha,88`.
