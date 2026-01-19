#Java Streams API Question with Answer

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


---

## ❓ Questions

- [Task 1: Print all FAILED tasks](#task-1-basic)
- [Task 2: Calculate average execution time per department](#task-2-intermediate)
- [Task 3: Find slowest SUCCESS task](#task-3-intermediate)
- [Task 4: Count tasks executed per hour](#task-4-senior)
- [Task 5: Identify performance outliers](#task-5-lead-level)

---

