# CSE 2102 Final Repository

This repository contains Labs 1-8 for CSE 2102. Each lab is maintained independently and may use a different language, framework, or build system.

## Labs

| Lab | Topic / project | README |
| --- | --- | --- |
| Lab 1 | Java hybrid vehicle example with JUnit | [Lab 1](Lab-1/README.md) |
| Lab 2 | Java pizza factory example | [Lab 2](Lab-2/README) |
| Lab 3 | Maven-based pizza factory example | [Lab 3](Lab-3/README) |
| Lab 4 | Flask prime-factor web server | [Lab 4](Lab-4/README.md) |
| Lab 5 | Flask in-memory publisher/subscriber server | [Lab 5](Lab-5/README.md) |
| Lab 6 | Spring Boot REST controller | [Lab 6](Lab-6/README.md) |
| Lab 7 | Spring Boot quiz server | [Lab 7](Lab-7/basic-quiz-server-spring-boot/README.md) |
| Lab 8 | React quiz application | [Lab 8](Lab-8/README.md) |

## General setup

Clone the repository and change to the repository root:

```bash
git clone https://github.com/Brand0n8886/CSE2102-Final.git
cd CSE2102-Final
```

Then open the directory for the lab you want to run and follow that lab's README. Labs use different runtimes and dependencies; there is no single command that starts every project.

Examples:

- Java/Maven labs: use `javac`, Maven, or the provided Maven wrapper as described by the lab README.
- Python labs: install the lab's dependencies, such as Flask or pytest, and run the Python files shown in the lab README.
- Spring Boot labs: run the project from its lab or application directory using Maven or `./mvnw`.
- Lab 8: install the React dependencies from [Lab-8](Lab-8) with `npm ci`, then run `npm start`.

## Lab 8 quick start

From the repository root:

```bash
cd Lab-8
npm ci
npm start
```

The app is normally available at `http://localhost:3000`. `npm ci` installs dependencies and recreates `node_modules` from `package-lock.json`; `node_modules` is generated locally and should not be committed.

## Repository notes

- Consult the README inside a lab before running it because setup and ports differ.
- Generated directories such as `node_modules`, build output, and compiled Java/Maven/Python output should not be committed.
- Dependency or lockfiles should be committed when they define how a project is installed or built.
