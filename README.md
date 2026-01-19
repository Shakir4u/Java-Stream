# Task Analysis with Jackson & Java Streams

This project demonstrates how to read task data from a JSON file and perform various analytics using **Jackson** for JSON parsing and **Java Streams** for data processing.

---

## 📂 Project Structure
├── src/
│   ├── Main.java
│   ├── TaskWrapper.java
│   └── sample.json
└── README.md


- **Main.java** → Entry point containing stream-based tasks.
- **TaskWrapper.java** → POJO representing a task (id, department, status, execution time, executedAt).
- **sample.json** → Sample dataset with task details.

---

## ⚙️ Dependencies
This project requires **Jackson** libraries:

- `jackson-core`
- `jackson-databind`
- `jackson-annotations`

