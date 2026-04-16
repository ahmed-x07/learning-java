# ☕ Java Learning Framework

> **Learn Java from scratch — hands-on, structured, no fluff.**

A complete Java curriculum in one project. Clone it, open it in your IDE, and start learning.

---

## 🎯 Who Is This For?

- **Complete beginners** who want to learn Java step-by-step
- **Developers from other languages** who want to learn Java quickly  
- **Students** looking for structured practice with real exercises
- **Anyone** who prefers learning by doing, not just watching

---

## 📥 Step 1: Get the Project

```bash
git clone https://github.com/yourname/java-learning-framework.git
cd java-learning-framework
```

Then open the folder in your IDE (IntelliJ IDEA, VS Code, or Eclipse).

---

## ☕ Step 2: Check Java Version

This project requires **Java 17+**. Check your version:

```bash
java -version
```

**Don't have Java 17?** Jump to [Installing Java 17](#-installing-java-17) below.

---

## 🚀 Step 3: Start Learning

You have **two ways** to learn. Pick what suits your style:

### 📖 Option A: Read & Code (Recommended)

**Best for:** Self-paced learning, understanding concepts deeply

1. Open `guides/README.md` — this is your roadmap
2. Start with `guides/01_Variables.md`
3. Read the guide, then open `workspace/basics/Ex01_Variables.java`
4. Fill in the `// TODO` sections
5. Run the file and check your output
6. Move to the next guide

**The guides include:** Theory → Code examples → Do's & Don'ts → Exercises → Solutions

### 🖥️ Option B: Interactive Terminal

**Best for:** Gamified learning with XP and progress tracking

1. Open `src/main/java/com/learnjava/MainRunner.java`
2. Click **Run** (or right-click → Run)
3. Follow the interactive menu in your terminal
4. Pick topics, read concepts, complete exercises
5. Earn XP and level up!

---

## 📚 What You'll Learn

| Level | Topics | What You'll Build |
|-------|--------|-------------------|
| **Basics** | Variables, Loops, Conditionals, Methods | Calculator, FizzBuzz, Pattern printer |
| **OOP** | Classes, Inheritance, Interfaces, Polymorphism | Bank account, Shape hierarchy, Payment system |
| **Intermediate** | Collections, Exceptions, Generics | Word counter, Custom exceptions, Generic stack |
| **Advanced** | Streams, Threading, Design Patterns | Data pipeline, Producer-consumer, Factory pattern |

**14 topics** • **42 exercises** • **Beginner to Advanced**

---

## 📁 Project Structure (What Goes Where)

```
java-learning-framework/
│
├── guides/                    ← 📖 READ THESE (14 markdown guides)
│   ├── README.md              ← Start here for guide-based learning
│   ├── 01_Variables.md
│   ├── 02_Loops.md
│   └── ... (14 total)
│
├── workspace/                 ← ✏️ CODE HERE (your exercise files)
│   ├── basics/
│   │   ├── Ex01_Variables.java
│   │   └── ...
│   ├── oop/
│   ├── intermediate/
│   └── advanced/
│
├── src/main/java/.../         ← 🎮 INTERACTIVE MODE (optional)
│   └── MainRunner.java        ← Run this for terminal-based learning
│
└── progress/                  ← 💾 Your progress (auto-saved)
```

---

## ✅ Your First Exercise (Try It Now!)

1. Open `guides/01_Variables.md`
2. Read the section on **primitive data types**
3. Open `workspace/basics/Ex01_Variables.java`
4. Find this TODO:

```java
// TODO 1: Declare a String variable named fullName with your name
```

5. Add this line:

```java
String fullName = "Your Name";
System.out.println("Name: " + fullName);
```

6. Run the file → See your output!

**That's it.** Read guide → Write code → Run → Repeat.

---

## 🏆 XP & Levels (Interactive Mode)

When using the terminal mode, you earn XP for completing exercises:

| Level | Title | XP Needed |
|-------|-------|-----------|
| 1 | 🌱 Syntax Apprentice | 0 |
| 2 | 📖 Code Cadet | 100 |
| 3 | 🔨 Logic Builder | 250 |
| 4 | ⚙️ OOP Practitioner | 500 |
| 5 | 🛡️ Exception Handler | 800 |
| ... | ... | ... |
| 10 | 👑 Java Grandmaster | 5000 |

---

## 💻 Installing Java 17

### IntelliJ IDEA (Easiest)
1. File → Project Structure → SDKs → **+** → Download JDK
2. Select version **17**, vendor **Amazon Corretto**
3. Click Download — done!

### VS Code
1. Install [Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack)
2. Command Palette → `Java: Install New JDK` → Select 17

### Windows (Manual)
1. Download from https://corretto.aws/downloads/latest/amazon-corretto-17-x64-windows-jdk.msi
2. Run installer — it sets everything up automatically

### macOS / Linux (SDKMAN)
```bash
sdk install java 17.0.11-amzn
```

---

## ❓ FAQ

**Q: Do I need to install anything besides Java?**  
A: No. Just Java 17+ and an IDE. Maven is included in most IDEs.

**Q: Which learning mode should I use?**  
A: Start with the guides (`guides/README.md`). Use interactive mode later for XP tracking.

**Q: Can I skip topics?**  
A: Yes! But beginners should follow the order — concepts build on each other.

**Q: How long will this take?**  
A: Beginners: ~2 weeks (1 topic/day). Experienced: 2-3 days.

---

## 🤝 Contributing

Found a bug? Want to add a topic? PRs welcome!

1. Fork the repo
2. Create your branch (`git checkout -b feature/new-topic`)
3. Commit changes (`git commit -m 'Add new topic'`)
4. Push (`git push origin feature/new-topic`)
5. Open a Pull Request

---

## 📄 License

MIT License — use it, modify it, share it.

---

**Ready?** Start with [guides/README.md](guides/README.md) or run `MainRunner.java`. Happy coding! 🎉

### macOS / Linux (SDKMAN)
```bash
sdk install java 17.0.11-amzn
```

---

## ❓ FAQ

**Q: Do I need to install anything besides Java?**  
A: No. Just Java 17+ and an IDE. Maven is included in most IDEs.

**Q: Which learning mode should I use?**  
A: Start with the guides (`guides/README.md`). Use interactive mode later for XP tracking.

**Q: Can I skip topics?**  
A: Yes! But beginners should follow the order — concepts build on each other.

**Q: How long will this take?**  
A: Beginners: ~2 weeks (1 topic/day). Experienced: 2-3 days.

---

## 🤝 Contributing

Found a bug? Want to add a topic? PRs welcome!

1. Fork the repo
2. Create your branch (`git checkout -b feature/new-topic`)
3. Commit changes (`git commit -m 'Add new topic'`)
4. Push (`git push origin feature/new-topic`)
5. Open a Pull Request

---

## 📄 License

MIT License — use it, modify it, share it.

---

**Ready?** Start with [guides/README.md](guides/README.md) or run `MainRunner.java`. Happy coding! 🎉
| 8 | Polymorphism | Dynamic dispatch quiz, Employee payroll |

### Intermediate (★★☆☆)
| # | Topic | Exercises |
|---|-------|-----------|
| 9 | Collections Framework | Selection quiz, word frequency + top students |
| 10 | Exception Handling | Type quiz, custom exceptions + safe parser |
| 11 | Generics | Concepts quiz, generic Stack + findMax |

### Advanced (★★★☆ / ★★★★)
| # | Topic | Exercises |
|---|-------|-----------|
| 12 | Streams API | Pipeline quiz, employee analytics |
| 13 | Multithreading | Concurrency quiz, thread-safe counter + CompletableFuture |
| 14 | Design Patterns | Pattern identification quiz, Singleton + EventBus + Strategy |

---

## 🤝 Contributing

1. Fork the repository
2. Add a topic following the **Adding a New Topic** guide above
3. Ensure all existing exercises still pass
4. Submit a pull request with a clear description

---

## 📄 License

MIT License — use freely for personal and educational purposes.
