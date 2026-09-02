# Formative Assessment

## Learning Outcomes

| Learning Outcome | Section |
|---|---|
| Build Pipelines / Scripting | Section 1 |
| OOP | Section 2 |
| Relational Database Design | Section 3 |

---

## Duration

**Total time: 1 hour 45 minutes**

| Section | Recommended Time |
|---|---|
| Section 1 — Build and Release Management | 35 minutes |
| Section 2 — Practical Implementation | 40 minutes |
| Section 3 — Database Schema Design | 30 minutes |

---

## Scoring

| Section | Marks |
|---|---|
| Section 1 — Build and Release Management | 21 |
| Section 2 — Practical Implementation | 20 |
| Section 3 — Database Schema Design | 20 |
| **Total** | **61** |

---

# Section 1 — Build and Release Management

## Scenario

You have joined a small team that has, until now, released its Java application by
having one developer build it manually from their IDE whenever a release is needed.
As the team grows, this is starting to cause problems, and you have been asked to
explain the reasoning behind moving to a proper build and release process using Maven.

Write your answers in `answers.txt`, under the matching question heading. Do not
change the format of the file or create a new one.

| Task | Marks | What earns marks |
|---|---|---|
| Q1.1 — Manual builds | 5 | Identifies three distinct problems caused by manual, single-machine builds (3), explains what a repeatable automated build gives the team instead (2) |
| Q1.2 — Packaging and deployment | 5 | Correctly distinguishes packaging from deployment (2), places each correctly in the release process (1), explains why compiled code alone is not enough to hand to a user (2) |
| Q1.3 — Dependencies and the pom | 5 | Accurate description of what `pom.xml` is for (2), correct definition of a dependency (1), explains why dependencies are declared in the pom rather than each developer sourcing them manually (2) |
| Q1.4 — Versioning a release | 6 | Correct version number and sound reason for **(a)** (2), for **(b)** (2), and for **(c)** (2) |

---

### Q1.1 — Manual Builds *(5 marks)*

The team's current release process depends on one developer, one machine, and a set of
steps that only that developer remembers.

Explain what problems this creates, and what a repeatable automated build gives the
team instead.

> Identify at least three distinct problems.

---

### Q1.2 — Packaging and Deployment *(5 marks)*

Once the code compiles, it is still not something the team can hand to a user.

Explain what it means to **package** an application and what it means to **deploy** it,
where each one sits in the release process, and why compiled code on its own is not
enough to give to a user.

---

### Q1.3 — Dependencies and the pom *(5 marks)*

The application depends on libraries the team did not write. Those libraries are not
copied into the repository, yet every developer's build somehow ends up with them.

Explain what `pom.xml` is for and what a dependency is in this context. Then explain
why dependencies are declared in the pom rather than each developer downloading the
jars themselves.

---

### Q1.4 — Versioning a Release *(6 marks)*

The application is currently released at version `1.2.0`.

Each of the following changes is made **independently**, starting from `1.2.0` in every
case. For each one, state the new version number and explain why:

- **(a)** You fix a defect that users have reported.
- **(b)** You add a new feature. No existing behaviour changes.
- **(c)** You rename a public method that other teams already call.

---

# Section 2 — Practical Implementation

## Scenario

You have taken over the starter project in this repository, a small payment processing
service. Different payment methods carry different transaction fees and settle over
different timeframes. `CardPayment` and `EftPayment` are both fully implemented.

The build is currently broken, and neither payment class currently compiles.

| Task | Marks | What earns marks |
|---|---|---|
| Q2.1 — Fix the build | 10 | Correctly identifies and adds the missing dependency using its Maven Central coordinates (5), dependency declared with the correct scope (2), `mvn package` succeeds and produces a jar that runs with `java -jar` (3) |
| Q2.2 — Fix the OOP structure | 4 | Correctly identifies each issue (2), correctly resolves each issue in both classes without changing any other logic (2) |
| Q2.3 — Build a pipeline | 6 | Correct `stages` defined in the correct order (2), `compile` job correctly defined in its own stage and runs the matching Makefile target (2), `test` job correctly defined in its own stage and runs the matching Makefile target (2) |

---

### Q2.1 — Fix the Build *(10 marks)*

A certain missing dependency is preventing this project from building correctly. Find
the correct dependency and add it to `pom.xml` so that `mvn package` succeeds and
produces a runnable jar.

> You can search for artefacts on [Maven Central](https://mvnrepository.com/repos/central).

---

### Q2.2 — Fix the OOP Structure *(4 marks)*

`CardPayment` and `EftPayment` no longer compile. There are a few minor issues with
how both classes adhere to good OOP structure. Analyse the code and apply the
necessary fixes so that both classes compile correctly. Do not change any other
logic in either class.

> You may not modify the tests.
>
> This should take no more than 5 minutes.

---

### Q2.3 — Build a Pipeline *(6 marks)*

This project builds using GitLab CI. The pipeline is defined in `.gitlab-ci.yml` and
runs against the same `Makefile` targets you would use locally: `make compile`,
`make test`, and `make package`.

The image and the `package` job are provided as a worked example. Define the
`stages` for this pipeline, and add a job for each remaining stage, so that once
pushed, the pipeline compiles the code, runs the test suite, and then packages the
application, keeping the built jar as a pipeline artifact.
> You allowed to use the following [CI/CD docs](https://docs.gitlab.com/ci/yaml/).

---

# Section 3 — Database Schema Design

## Scenario

The payments service currently only prints to the console. The next step is to persist
`customers` and `payments` in a real database. `resources/erd.png` is the entity
relationship diagram for the two tables you need to create:

![ERD](resources/erd.png)

A `Database` class is already provided and knows how to open a JDBC connection to a
SQLite database. `DatabaseSchema.createSchema(Connection connection)` is where the
schema itself is created, but the method body is currently empty.

> `resources/SQL-Cheat-Sheet.pdf` is provided as a reference if you need a refresher
> on SQL syntax (data types, constraints, `CREATE TABLE`, etc.).

| Task | Marks | What earns marks |
|---|---|---|
| Q3.1 — Create the `customers` table | 8 | Correct columns and types (4), `id` declared as the primary key and `name`/`email` declared `NOT NULL` (4) |
| Q3.2 — Create the `payments` table | 8 | Correct columns and types (4), `id` declared as the primary key and `amount_cents`/`method`/`customer_id` declared `NOT NULL` (4) |
| Q3.3 — Foreign key | 4 | `payments.customer_id` correctly declared as a foreign key referencing `customers.id` (4) |

---

### Q3.1 – Q3.3 — Create the Schema *(20 marks)*

Implement `DatabaseSchema.createSchema(Connection connection)` so that it creates the
`customers` and `payments` tables exactly as shown in the ERD, using standard SQL
`CREATE TABLE` statements executed through the JDBC `Connection` you are given.

> This task is schema creation only — you are not inserting or querying any data.
>
> Run `mvn test` to check your schema against `DatabaseSchemaTest`.

---

### End of Assessment

---

## Project structure

```
payments-assessment/
  README.md
  answers.txt
  pom.xml
  Makefile
  .gitlab-ci.yml
  resources/
    erd.png
    SQL-Cheat-Sheet.pdf
  src/
    main/java/za/co/wethinkcode/payments/
      PaymentMethod.java
      CardPayment.java
      EftPayment.java
      Main.java
      Database.java
      DatabaseSchema.java
    test/java/za/co/wethinkcode/payments/
      CardPaymentTest.java
      EftPaymentTest.java
      DatabaseSchemaTest.java
```

## Useful commands

```bash
# Compile the source code
mvn compile

# Check that all dependencies are satisfied and up to date
mvn verify

# Run the test suite
mvn test

# Package the application into a jar
mvn package

# Run the packaged jar
java -jar target/payments-assessment-jar-with-dependencies.jar
```

The `Makefile` wraps the same commands, and is what the GitLab CI pipeline runs:

```bash
make compile
make test
make package
```