# Java Learning Project - Agent Guide

## Project Overview

This is a **structured Java curriculum project** designed for learning core Java concepts progressively from basics to advanced topics. The project is organized as a collection of individual learning programs with supporting study materials.

**Language**: Study materials are in Chinese; code demonstrates fundamental Java concepts.

## Folder Structure & Organization

```
src/
├── *.java                      # Topic-specific learning programs
├── exam/                       # Practical exercises & mini-projects
└── (organized by concept, not strict packages)

study materials:
├── daily.md                    # Curriculum roadmap (Days 1-4+)
├── study.md                    # Reference notes (data types, memory concepts)
└── README.md                   # VSCode Java setup guide
```

### File Organization Pattern

Files are named by **learning topic** (not packages):
- `ArithmeticoperatorDemo1.java` - Arithmetic operators
- `ArrayDemo1.java`, `ArrayDemo2.java` - Array concepts (numbered variants)
- `ForDemo1.java`, `WhileDemo1.java` - Loop structures
- `MethodDemo1.java` - Method definitions and usage
- `ConstructorDemo.java`, `ObjectFashion.java` - OOP concepts
- `exam/` - Real-world programming problems (e.g., `FindPrimeNumbers.java`, `RedEnvelopeGrab.java`)

**Naming Convention**: PascalCase for classes; numbered suffixes (Demo1, Demo2) indicate progression/variants.

## Build & Run Setup

**Build System**: VSCode Java Extension Pack (no Maven/Gradle)

**Configuration** (`.vscode/settings.json`):
- Source: `src/`
- Output: `bin/` (auto-compiled)
- Libraries: `lib/**/*.jar`

**How to Run**:
1. Open any `.java` file in the `src/` folder
2. Click "Run" button (▶) in VSCode or press `Ctrl+F5`
3. VSCode auto-compiles and runs the `main()` method
4. Output appears in Debug Console

## Code Organization & Patterns

### Program Structure
Most learning programs follow this pattern:
```java
public class TopicDemo1 {
    public static void main(String[] args) {
        // Demonstration code here
        System.out.println(...);
    }
}
```

### Key Learning Areas (from `daily.md`)

**Day 1**: Variables, operators, type casting
- Arithmetic operators (ArithmeticoperatorDemo*.java)
- Data types (byte, short, int, long, float, double, char, boolean)
- Variable assignment and casting

**Day 2**: Control flow statements
- if/if-else/switch statements
- for/while/do-while loops
- Logical and ternary operators

**Day 3**: Collections and methods
- Arrays (ArrayDemo*.java)
- Method definition/calling (MethodDemo*.java)
- Method overloading

**Day 4**: Object-oriented programming
- Classes and objects (see `exam/ObjectFashion.java`)
- Constructors (ConstructorDemo.java)
- Getters/setters (RegisterJavaBean.java)

### OOP Examples
- **Bean-style classes**: `RegisterJavaBean.java` - Has private fields, no-arg constructor, parameterized constructor, getters/setters
- **Regular objects**: `phone.java`, `GirlFriend.java` - Field assignments and basic object modeling

## Common Agent Tasks

### 1. Understanding a Specific Concept
- Check `study.md` for reference material (data types, memory model)
- Look at numbered Demo files to see progression (e.g., `MethodDemo1.java` → `MethodDemo2.java`)
- If help is needed, explain the concept then show a corrected/improved version

### 2. Fixing or Improving Code
- Most files are **standalone learning programs** (no dependencies between files)
- Check if code has a main() method before running
- Common fixes: variable type mismatches, missing `String[]` args in main, unchecked Scanner resources

### 3. Helping with Exam Problems
- Exam problems are in `src/exam/` (e.g., `FindPrimeNumbers.java`, `RedEnvelopeGrab.java`)
- These are **practical exercises**, often combining multiple concepts
- Provide explanations and guided solutions to help learning, not just solutions

### 4. Creating New Learning Code
- Follow the naming pattern: `TopicNameDemoN.java` or topic-specific name
- Include a `main()` method for standalone execution
- Add comments explaining the learning goal
- Test by running it with VSCode's Run button

## Tips for Agent Productivity

1. **Single-file focus**: Most code is independent; you can work on files individually
2. **Use study.md for reference**: It has data type ranges, memory model details
3. **Run code often**: VSCode makes it trivial; use `Ctrl+F5` to verify behavior
4. **Naming clues**: File names often describe what they demonstrate (e.g., `SkipLoopDemo1.java` = skip statements in loops)
5. **Progression matters**: Exam problems are harder than basic Demos; refer back to simpler examples when explaining
6. **Chinese context**: Study materials and comments are in Chinese; translate/summarize as needed for English speakers

## VSCode Extensions & Environment

- **Extension Pack for Java** (Microsoft) - Provides debugger, code runner, syntax highlighting
- **No special build steps required** - just open and run
- **Debug Console** shows `System.out.println()` output

## Learning Path Reference

Follow progression from `daily.md`:
1. Variables & operators → Arithmetic operators
2. Control flow → if/switch/loops  
3. Arrays & methods
4. Classes, objects, and OOP
5. Real-world problems in `exam/`

---

**For AI agents**: Start by understanding which **day/topic** a file relates to, then refer to `daily.md` and `study.md` for context before making changes. When helping users, guide them through understanding the concept first.
