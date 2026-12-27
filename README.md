# ☕ Java Fundamentals

A well-structured repository for learning, revising, and practicing **Core Java** concepts with clean code examples and concise notes.

This repository is designed for:

* 📘 **Java revision**
* 💼 **Interview preparation**
* 🧠 **Concept reinforcement through code**
* 🚀 **Building a strong GitHub portfolio**

---

## 🎯 Goals of This Repository

* Strengthen **Core Java fundamentals**
* Maintain **daily coding consistency**
* Create a **public revision resource**
* Prepare for **Software Development Engineer (SDE)** roles

---

## 📚 Learning Roadmap & Repository Structure

The repository is organized topic-by-topic in logical learning order. Each module contains dedicated sub-folders isolating concepts and preventing class name collisions.

### [01. Java Basics](./01-java-basics/) ✅ *(Completed)*
* [`01-basic-syntax`](./01-java-basics/01-basic-syntax/) — Structure of a Java program, main method, print statements (`BasicSyntax.java`)
* [`02-variables-and-data-types`](./01-java-basics/02-variables-and-data-types/) — Primitives, default values, memory sizes (`VariablesAndDataTypes.java`)
* [`03-type-casting`](./01-java-basics/03-type-casting/) — Widening and narrowing type casting, overflow (`TypeCasting.java`)
* [`04-operators`](./01-java-basics/04-operators/) — Arithmetic, pre/post unary, relational, logical short-circuiting, bitwise, ternary (`Operators.java`)
* [`05-control-flow`](./01-java-basics/05-control-flow/) — Conditionals (`DecisionMaking.java`) and loops & jump statements (`LoopsAndJumpStatements.java`)
* [`06-strings`](./01-java-basics/06-strings/) — String methods, immutability & String Pool, StringBuilder/StringBuffer (`StringBasic.java`, `StringImmutabilityAndPool.java`, `StringBuilderAndBuffer.java`)
* [`07-arrays`](./01-java-basics/07-arrays/) — 1D arrays and operations (`ArrayBasics.java`), 2D matrices and jagged arrays (`TwoDimensionalArray.java`)
* [`08-methods-and-constructors`](./01-java-basics/08-methods-and-constructors/) — Methods and pass-by-value (`MethodBasics.java`), constructors, overloading, and chaining (`Constructor.java`, `ConstructorChaining.java`, `ConstructorOverloading.java`)

### [02. Object-Oriented Programming (OOP)](./02-oops/)
* [`01-classes-and-objects`](./02-oops/01-classes-and-objects/) — Class declaration, object creation, instance vs static members
* [`02-encapsulation`](./02-oops/02-encapsulation/) — Data hiding, getters & setters (`Encapsulation.java`)
* [`03-inheritance`](./02-oops/03-inheritance/) — IS-A relationship, superclasses, constructor call sequence (`Inheritance.java`, `InheritanceExample.java`)
* [`04-polymorphism`](./02-oops/04-polymorphism/) — Compile-time overloading and runtime overriding (`CompileTimePolymorphism.java`, `RunTimePolymorphism.java`, `TrueRunTimePolymorphism.java`)
* [`05-abstraction`](./02-oops/05-abstraction/) — Abstract classes and abstract methods (`Abstraction.java`)
* [`06-interfaces`](./02-oops/06-interfaces/) — Interface contracts, multiple inheritance, default/static methods
* [`07-keywords`](./02-oops/07-keywords/) — `this` and `super` keywords, method & constructor delegation (`ThisAndSuper.java`)
* [`08-inner-classes`](./02-oops/08-inner-classes/) — Member inner classes and outer class references (`InnerClass.java`)

### [03. Exception Handling](./03-exception-handling/)
* [`01-try-catch-finally`](./03-exception-handling/01-try-catch-finally/) — Exception handling fundamentals and resource cleanup
* [`02-multiple-catch-and-nested-try`](./03-exception-handling/02-multiple-catch-and-nested-try/) — Multi-catch blocks, exception hierarchies
* [`03-throw-and-throws`](./03-exception-handling/03-throw-and-throws/) — Explicit throw, method throws signatures
* [`04-custom-exceptions`](./03-exception-handling/04-custom-exceptions/) — User-defined checked and unchecked exceptions

### [04. Collections Framework](./04-collections-framework/)
* [`01-list`](./04-collections-framework/01-list/) — `ArrayList`, `LinkedList`, `Vector`, `Stack`
* [`02-set`](./04-collections-framework/02-set/) — `HashSet`, `LinkedHashSet`, `TreeSet`
* [`03-queue-and-deque`](./04-collections-framework/03-queue-and-deque/) — `PriorityQueue`, `ArrayDeque`
* [`04-map`](./04-collections-framework/04-map/) — `HashMap`, `LinkedHashMap`, `TreeMap`
* [`05-comparable-and-comparator`](./04-collections-framework/05-comparable-and-comparator/) — Object sorting mechanisms
* [`06-iterators`](./04-collections-framework/06-iterators/) — Collection traversal (`Iterator`, `ListIterator`)

### [05. Generics](./05-generics/)
* [`01-generic-classes-and-methods`](./05-generics/01-generic-classes-and-methods/) — Type parameters (`T`, `E`, `K`, `V`), type safety
* [`02-wildcards-and-bounded-types`](./05-generics/02-wildcards-and-bounded-types/) — Upper bounded, lower bounded, unbounded wildcards (PECS)

### [06. Multithreading & Concurrency](./06-multithreading-and-concurrency/)
* [`01-thread-creation`](./06-multithreading-and-concurrency/01-thread-creation/) — `Thread` class vs `Runnable` / `Callable`
* [`02-thread-lifecycle-and-methods`](./06-multithreading-and-concurrency/02-thread-lifecycle-and-methods/) — Thread states, `sleep()`, `join()`, `yield()`
* [`03-synchronization-and-locks`](./06-multithreading-and-concurrency/03-synchronization-and-locks/) — Synchronized blocks/methods, ReentrantLock
* [`04-inter-thread-communication`](./06-multithreading-and-concurrency/04-inter-thread-communication/) — `wait()`, `notify()`, `notifyAll()`
* [`05-executors-and-threadpools`](./06-multithreading-and-concurrency/05-executors-and-threadpools/) — `ExecutorService`, thread pool patterns
* [`06-concurrent-collections`](./06-multithreading-and-concurrency/06-concurrent-collections/) — `ConcurrentHashMap`, `BlockingQueue`

### [07. File I/O & Serialization](./07-file-io-and-serialization/)
* [`01-file-handling`](./07-file-io-and-serialization/01-file-handling/) — File operations and path manipulation
* [`02-byte-streams`](./07-file-io-and-serialization/02-byte-streams/) — `FileInputStream`, `FileOutputStream`, buffer streams
* [`03-character-streams`](./07-file-io-and-serialization/03-character-streams/) — `FileReader`, `FileWriter`, `BufferedReader`
* [`04-serialization`](./07-file-io-and-serialization/04-serialization/) — Object serialization, `transient` keyword
* [`05-java-nio`](./07-file-io-and-serialization/05-java-nio/) — Non-blocking I/O with `Paths`, `Files`, and Channels

### [08. Java 8 & Modern Features](./08-java-8-and-modern-features/)
* [`01-lambda-expressions`](./08-java-8-and-modern-features/01-lambda-expressions/) — Lambda syntax, method references
* [`02-functional-interfaces`](./08-java-8-and-modern-features/02-functional-interfaces/) — `Predicate`, `Function`, `Consumer`, `Supplier`
* [`03-stream-api`](./08-java-8-and-modern-features/03-stream-api/) — Filter, map, flatMap, reduce, collectors
* [`04-optional-class`](./08-java-8-and-modern-features/04-optional-class/) — Null-safe functional handling
* [`05-date-and-time-api`](./08-java-8-and-modern-features/05-date-and-time-api/) — Modern `java.time` package
* [`06-records-and-sealed-classes`](./08-java-8-and-modern-features/06-records-and-sealed-classes/) — Java 14-17 modern features

### [09. Memory Management & JVM Architecture](./09-memory-management-and-jvm/)
* [`01-jvm-architecture`](./09-memory-management-and-jvm/01-jvm-architecture/) — Classloader, Execution Engine, JIT
* [`02-stack-vs-heap`](./09-memory-management-and-jvm/02-stack-vs-heap/) — Memory allocation, method frames, object storage
* [`03-garbage-collection`](./09-memory-management-and-jvm/03-garbage-collection/) — GC roots, generational collection

### [10. JDBC (Java Database Connectivity)](./10-jdbc/)
* [`01-database-connection`](./10-jdbc/01-database-connection/) — Driver registration and connection management
* [`02-statement-and-preparedstatement`](./10-jdbc/02-statement-and-preparedstatement/) — Parameterized queries, SQL injection protection
* [`03-crud-operations`](./10-jdbc/03-crud-operations/) — Query execution, `ResultSet` handling
* [`04-transactions-and-batch-processing`](./10-jdbc/04-transactions-and-batch-processing/) — Commit, rollback, batch updates

---

## 🛠️ Tech Stack

* **Java 17+**
* **JDBC**
* **Git & GitHub**
* **VS Code / IntelliJ IDEA**

---

## 🤝 Contributions

This is primarily a personal learning repository, but suggestions and improvements are always welcome.

---

## 📄 License

This project is licensed under the **MIT License**.

---

## 👨‍💻 Author

**Ankit Pareek**

* 🎓 BE CSE Student
* ☕ Java & Spring Boot Enthusiast
* 💻 Focused on **SDE + AI Full Stack Development**

If you find this repository useful, consider giving it a ⭐.
