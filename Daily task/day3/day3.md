# Day 3 — Control Flow + Maven Profiles

## Topic
Control Flow (`do-while`, `switch`, `break`, `continue`, enhanced `for`) + Maven Project Setup with `dev`/`prod` Profiles

## TOC Sub-topics Covered
- `do-while` menu-driven loops and `switch` expressions
- Loop control with `break` (PIN authentication) and `continue` (input validation)
- Enhanced `for` loop (`for-each`) over transaction collections
- Maven build lifecycle (`mvn clean package`), resource filtering, and `dev`/`prod` profiles

## Key Concepts (Session)
- **`do-while` + `switch`:** Executes the ATM menu at least once and dispatches user actions (`Check Balance`, `Deposit`, `Withdraw`, `Mini-Statement`, `Exit`) cleanly.
- **`break`:** Exits the 3-attempt PIN verification loop immediately once the valid PIN is entered.
- **`continue`:** Skips the rest of the current menu iteration when the user enters non-numeric input, an out-of-range option, a negative/zero amount, or an amount exceeding balance/daily limit.
- **Enhanced `for` Loop:** Iterates cleanly over `List<String>` transaction entries to print the mini-statement.
- **Maven Profiles (`dev` / `prod`) & Resource Filtering:** `pom.xml` defines `dev` (active by default: `atm.daily.limit=20000`, `atm.banner=DEV ATM Sandbox`) and `prod` (`atm.daily.limit=50000`, `atm.banner=PROD ATM Live`), filtering `src/main/resources/app.properties` during `mvn clean package`.

## Daily Hands-on Task
- Built the `atm-simulator` Maven project inside [`required files/`](required%20files/):
  - [`pom.xml`](required%20files/pom.xml) — configured Java 21 compiler release, executable JAR manifest, resource filtering, and `dev`/`prod` profiles.
  - [`src/main/resources/app.properties`](required%20files/src/main/resources/app.properties) — parameterized `app.environment`, `atm.daily.limit`, and `atm.banner`.
  - [`src/main/java/com/atm/AtmSimulator.java`](required%20files/src/main/java/com/atm/AtmSimulator.java) — full ATM Simulator implementing 3 PIN attempts (`break`), `do-while` + `switch`, validation (`continue`), and enhanced-`for` mini-statement.
- Executed `mvn clean package` (`dev` profile) and `mvn clean package -Pprod` (`prod` profile), then ran the packaged JARs to verify profile property switching and all control-flow branches in [`output.txt`](output.txt).

## Deliverable
- [`required files/pom.xml`](required%20files/pom.xml)
- [`required files/src/main/resources/app.properties`](required%20files/src/main/resources/app.properties)
- [`required files/src/main/java/com/atm/AtmSimulator.java`](required%20files/src/main/java/com/atm/AtmSimulator.java)
- [`output.txt`](output.txt)

## Git Commit
`day-3: control-flow`

## Done When
- `mvn clean package` succeeds for both `dev` and `prod` profiles and filtered `app.properties` reflects the active profile
- `AtmSimulator` handles 3 PIN attempts (`break`), invalid menu/amount inputs (`continue`), `do-while` + `switch` operations, and enhanced-`for` mini-statement
- Actual outputs saved to `output.txt` and Day 3 committed and pushed
