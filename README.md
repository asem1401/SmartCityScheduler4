# SmartCityScheduler 🏙️

### 📘 Course: Design and Analysis of Algorithms
**Assignment 4** — Smart City / Smart Campus Scheduling

---

## 🎯 Goal
Integrate and apply graph algorithms to optimize scheduling and dependencies of city service tasks (cleaning, maintenance, sensors, etc.):

1. **Strongly Connected Components (SCC)** — Tarjan’s algorithm
2. **Topological Sort** — Kahn’s algorithm
3. **Shortest & Longest Paths in DAG** — Dynamic Programming on topological order

---

## 🧩 Project Structure

SmartCityScheduler/
├── data/
│ └── tasks.json # input graph data
├── src/
│ ├── main/java/
│ │ ├── graph/
│ │ │ ├── scc/ # Tarjan SCC algorithm
│ │ │ ├── topo/ # Topological Sort (Kahn)
│ │ │ ├── dagsp/ # Shortest/Longest Paths in DAG
│ │ │ └── utils/ # Graph model
│ │ └── main/ # Entry point
│ │ └── Main.java
│ └── test/java/
│ └── GraphTest.java # JUnit 5 test cases
├── pom.xml # Maven configuration
└── README.md

---

## ⚙️ Technologies
- **Language:** Java 21
- **Build Tool:** Apache Maven
- **Libraries:** Gson (JSON parsing), JUnit 5 (testing)

---

## 🚀 How to Run

```bash
# Compile and run
mvn compile exec:java -Dexec.mainClass="main.Main"
🧠 Algorithms Overview
Module	Algorithm	Description
graph.scc	Tarjan	Detects strongly connected components
graph.topo	Kahn	Finds valid topological ordering of DAG
graph.dagsp	DP on DAG	Finds shortest and longest (critical) paths
graph.utils	Graph model	Represents vertices, edges, and weights
🧪 Example Output
SCC components:
Component 0: [1, 2, 3]
Component 1: [0]
Component 2: [4, 5, 6, 7]

Topological order: [0, 4, 5, 6, 7]

Shortest distances from 4:
4→5=2, 5→6=7, 6→7=8
Critical (Longest) path length = 8
🧾 Notes
Dataset: data/tasks.json uses edge weights.
Each module includes metrics (DFS calls, relaxations, timing).
All code is modular and testable via JUnit.
👩‍💻 Author
Asem Kadylbekova Medetkyzy Inabat Gulzada Issa
Astana IT University
Course: Design and Analysis of Algorithms