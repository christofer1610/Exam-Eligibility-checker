# Interview Practice Pack

Use this as a first-pass answer sheet: lead with the definition, then give a small example from a project or program.

## Java: concise answers

1. **OOP** — A way of organizing software around objects. Its four pillars are encapsulation, inheritance, abstraction, and polymorphism.
2. **Class vs object** — A class is a blueprint; an object is an instance created from it.
3. **Encapsulation** — Keep data private and expose controlled methods, such as getters, setters, and validation methods.
4. **Inheritance** — A child class reuses a parent class's members with `extends`. Java supports single class inheritance and multiple inheritance through interfaces.
5. **Abstraction** — Show necessary behavior and hide implementation. Use abstract classes or interfaces.
6. **Polymorphism** — One interface, many implementations. Overloading is compile-time polymorphism; overriding is run-time polymorphism.
7. **Overloading vs overriding** — Overloading uses the same method name with different parameters in one class. Overriding redefines an inherited method with the same signature.
8. **Static/private/final methods** — Static methods are hidden, not overridden; private methods are not inherited; final methods cannot be overridden.
9. **Constructor** — Initializes an object. A no-argument constructor has no parameters; a parameterized constructor receives values.
10. **`this` vs `super`** — `this` refers to the current object; `super` refers to the immediate parent class.
11. **`final`, `finally`, `finalize()`** — `final` prevents change/extension; `finally` runs after try/catch; `finalize()` is deprecated and should not be relied upon.
12. **Singleton** — A class designed to have one instance, normally using a private constructor and a static accessor.
13. **`==` vs `equals()`** — `==` compares primitive values or object references; `equals()` compares logical content when implemented.
14. **Why String is immutable** — It improves safety, thread sharing, string-pool reuse, and reliability for values such as file paths and credentials.
15. **String / StringBuilder / StringBuffer** — String is immutable; StringBuilder is mutable and fast for one thread; StringBuffer is synchronized.
16. **Exception handling** — Managing abnormal conditions with `try`, `catch`, `finally`, `throw`, and `throws`.
17. **Checked vs unchecked exceptions** — Checked exceptions must be handled or declared; unchecked exceptions extend `RuntimeException`.
18. **`throw` vs `throws`** — `throw` actually raises an exception; `throws` declares possible exceptions in a method signature.
19. **Try-with-resources** — Automatically closes resources implementing `AutoCloseable`, such as streams and database connections.
20. **Collection Framework** — Interfaces and classes for storing groups of objects: List, Set, Queue, and Map.
21. **List / Set / Map** — List keeps order and duplicates; Set prevents duplicates; Map stores key–value pairs.
22. **ArrayList vs LinkedList** — ArrayList gives fast indexed access; LinkedList is suited to frequent insertions/removals when a node is already known.
23. **HashSet / LinkedHashSet / TreeSet** — HashSet has no order; LinkedHashSet retains insertion order; TreeSet sorts elements.
24. **HashMap / LinkedHashMap / TreeMap** — HashMap is unordered; LinkedHashMap keeps insertion/access order; TreeMap sorts by key.
25. **How HashMap works** — It hashes a key to a bucket, then locates the matching key using `equals()`. Collisions are managed within a bucket.
26. **Comparable vs Comparator** — Comparable defines a class's natural order; Comparator supplies external or alternative ordering.
27. **Generics** — Type parameters such as `List<String>` provide compile-time type safety and reduce casts.
28. **Multithreading** — Running independent execution paths in one process to improve responsiveness or throughput.
29. **Process vs thread** — A process has its own memory; threads share a process's memory and resources.
30. **Thread lifecycle** — New, runnable, blocked/waiting/timed waiting, and terminated.
31. **Runnable vs Thread** — Implement `Runnable` to separate the task from execution; extending Thread is less flexible.
32. **Synchronization** — A lock-based mechanism that protects shared mutable state from race conditions.
33. **Deadlock** — Threads wait forever for locks held by each other. Avoid it through consistent lock order and short lock scope.
34. **Java 8 features** — Lambdas, streams, functional interfaces, default methods, Optional, and the modern date/time API.
35. **Lambda** — Compact implementation of a functional interface, e.g. `x -> x * 2`.
36. **Functional interface** — An interface with one abstract method, e.g. `Runnable`, `Predicate`, or `Function`.
37. **Stream API** — A declarative way to process collections using operations such as filter, map, sorted, and collect.
38. **`map()` vs `filter()`** — map transforms every element; filter retains elements matching a condition.
39. **Optional** — A container that represents a present or absent value and makes null handling explicit.
40. **JDBC** — Java Database Connectivity: load/configure driver, obtain connection, prepare statement, execute, process results, close resources.
41. **PreparedStatement** — A precompiled parameterized SQL statement. It prevents SQL injection and handles value types correctly.
42. **Statement / PreparedStatement / CallableStatement** — Statement runs plain SQL; PreparedStatement runs parameterized SQL; CallableStatement invokes stored procedures.
43. **Connection pool** — Reusable database connections managed by a pool to avoid expensive reconnects.
44. **Serialization** — Convert an object to bytes for storage/transfer; deserialization reconstructs it.
45. **`transient` vs `volatile`** — transient excludes a field from serialization; volatile makes a variable's latest write visible across threads.
46. **Access modifiers** — private: class only; default: package; protected: package plus subclasses; public: everywhere.
47. **Package** — A namespace for organizing related classes and avoiding name conflicts.
48. **Garbage collection** — JVM automatically reclaims memory for objects that are no longer reachable.
49. **Stack vs heap** — Stack holds method frames/local variables; heap holds objects and is garbage collected.
50. **Immutable class** — Its state cannot change after construction: make class final, fields private/final, use defensive copies, and omit mutators.

## SQL: concise answers

1. **Database** — Organized persistent data managed for efficient storage, retrieval, and integrity.
2. **DBMS vs RDBMS** — An RDBMS stores related data in tables and enforces relationships/constraints; DBMS is the broader term.
3. **Table, row, column** — A table stores one entity type; each row is a record; columns are attributes.
4. **Primary key** — A unique, non-null identifier for each row.
5. **Foreign key** — A column that references a key in another table to enforce relationships.
6. **Primary vs unique key** — A table has one primary key; it cannot be null. A table can have several unique constraints; null behavior varies by DB.
7. **Composite key** — A key made from two or more columns.
8. **Constraints** — Rules enforced by the database to keep data valid.
9. **NOT NULL / UNIQUE / CHECK / DEFAULT / FK** — Require a value, prevent duplicates, validate a condition, supply fallback value, and enforce a relationship.
10. **JOIN** — Combines related rows from tables using a matching condition.
11. **INNER JOIN** — Returns only matched rows from both tables.
12. **LEFT/RIGHT JOIN** — Keeps every row from the left/right table and fills unmatched side values with NULL.
13. **FULL OUTER JOIN** — Keeps all rows from both tables, matching where possible.
14. **SELF JOIN** — Joins a table to itself, for example employee-to-manager.
15. **CROSS JOIN** — Produces every possible row combination.
16. **WHERE vs HAVING** — WHERE filters individual rows before grouping; HAVING filters groups after aggregation.
17. **DELETE / TRUNCATE / DROP** — DELETE removes selected rows; TRUNCATE removes all rows quickly; DROP removes the table definition as well.
18. **UNION vs UNION ALL** — UNION removes duplicate result rows; UNION ALL retains them and is usually faster.
19. **Subquery** — A query nested within another query.
20. **Correlated subquery** — A subquery that uses a value from the outer query and runs conceptually for each outer row.
21. **Aggregate functions** — `COUNT`, `SUM`, `AVG`, `MIN`, and `MAX` calculate one value from many rows.
22. **GROUP BY** — Groups rows before aggregates are calculated.
23. **ORDER BY** — Sorts a result set ascending or descending.
24. **Index** — A lookup structure that speeds reads, at the cost of storage and slower writes.
25. **Clustered vs non-clustered index** — A clustered index controls physical row order; a non-clustered index is a separate lookup structure. Exact implementation varies by DB.
26. **Normalization** — Structuring tables to reduce duplication and update anomalies.
27. **1NF, 2NF, 3NF, BCNF** — Atomic values; no partial dependency; no transitive dependency; and every determinant is a candidate key, respectively.
28. **Denormalization** — Deliberately adding redundancy to improve read performance, managed carefully.
29. **View** — A stored query presented like a virtual table.
30. **View vs table** — A table stores data; a normal view stores the query definition.
31. **Stored procedure** — Named database-side program that can perform actions and return results.
32. **SQL function** — Reusable database routine that returns a value or table, depending on the DB.
33. **Procedure vs function** — Procedures commonly perform operations and may return output parameters; functions primarily return a value and may be usable in expressions.
34. **Trigger** — Code automatically run when an insert, update, or delete event occurs.
35. **Transaction** — A group of operations treated as one unit of work.
36. **ACID** — Atomicity, Consistency, Isolation, Durability.
37. **COMMIT / ROLLBACK / SAVEPOINT** — Permanently save, undo uncommitted work, or mark a partial rollback point.
38. **SQL deadlock** — Transactions wait on one another's locks. The DB usually aborts one transaction; applications should retry safely.
39. **Second-highest salary** — Use `DENSE_RANK()` over descending salary and select rank 2.
40. **Find duplicates** — Group by the business columns and filter with `HAVING COUNT(*) > 1`.
41. **Delete duplicates** — Rank duplicates with `ROW_NUMBER()` and delete rows ranked above 1, after confirming the retained row rule.
42. **Employees without department** — Left join employees to departments and filter where the department key is NULL.
43. **Employee count per department** — `SELECT department_id, COUNT(*) ... GROUP BY department_id`.
44. **Highest salary per department** — Group by department with `MAX(salary)`, or use a window rank to return tied employees.
45. **CHAR vs VARCHAR** — CHAR is fixed-length; VARCHAR is variable-length.
46. **NULL** — Unknown or missing value; it is not zero and not an empty string. Use `IS NULL`, not `= NULL`.
47. **Schema** — Logical structure/namespace containing tables, views, routines, and other database objects.
48. **Candidate key** — A minimal set of columns that uniquely identifies a row.
49. **Referential integrity** — Foreign keys prevent invalid references to missing parent rows.
50. **SQL vs NoSQL** — SQL databases use structured relations and SQL; NoSQL systems use flexible non-relational models such as document, key-value, graph, or column-family.

## Software testing: concise answers

1. **Software testing** — Evaluating software to find defects and verify it meets requirements.
2. **Why it matters** — It lowers release risk, improves confidence, and protects users and business data.
3. **QA vs QC** — QA improves the process that prevents defects; QC evaluates the product and detects defects.
4. **Verification vs validation** — Verification asks “are we building it right?”; validation asks “are we building the right product?”
5. **Black-box testing** — Test behavior from requirements without knowing internal code.
6. **White-box testing** — Test internal code, paths, branches, and conditions.
7. **Gray-box testing** — Test externally with partial knowledge of internal design.
8. **Manual testing** — A tester executes and evaluates cases directly.
9. **Automation testing** — Tools/scripts execute repeatable checks and compare results.
10. **Unit testing** — Test a small code unit, usually a method or class, in isolation.
11. **Integration testing** — Test interactions between modules, services, databases, or APIs.
12. **System testing** — Test the fully integrated application against requirements.
13. **Acceptance testing** — Confirm the product is acceptable to users/business stakeholders.
14. **Regression testing** — Re-run relevant existing tests after a change to catch side effects.
15. **Retesting** — Re-run the specific failed test after a defect is fixed.
16. **Regression vs retesting** — Retesting validates a particular fix; regression looks for unintended breakage elsewhere.
17. **Smoke testing** — A quick build-verification check of critical paths.
18. **Sanity testing** — Focused confirmation that a small change or fix works plausibly.
19. **Smoke vs sanity** — Smoke is broad and shallow for build stability; sanity is narrow and deeper for a changed area.
20. **Functional testing** — Checks what the product does against functional requirements.
21. **Non-functional testing** — Checks quality attributes such as speed, security, reliability, and usability.
22. **Performance/load/stress/scalability** — Measure responsiveness; test expected demand; exceed limits; and assess growth capacity.
23. **Usability testing** — Checks whether real users can understand and complete tasks effectively.
24. **Compatibility testing** — Checks operation across browsers, devices, OSs, databases, and versions.
25. **Security testing** — Identifies vulnerabilities, broken access control, insecure data handling, and attack exposure.
26. **Exploratory testing** — Simultaneous learning, test design, and execution guided by observation.
27. **Ad-hoc testing** — Informal, unscripted testing; useful as a supplement but not a replacement for planned coverage.
28. **Test case** — Preconditions, steps, data, and expected result for verifying a behavior.
29. **Test-case fields** — ID, title, requirement, preconditions, data, steps, expected/actual result, status, priority, and remarks.
30. **Test scenario** — A high-level feature or user journey to test.
31. **Scenario vs case** — A scenario is broad; a test case provides exact actions and expected results.
32. **Test plan** — Scope, approach, roles, environment, schedule, risks, entry/exit criteria, and deliverables.
33. **Test data** — Values and records needed to exercise normal, boundary, invalid, and security cases.
34. **Defect** — A difference between expected and actual behavior.
35. **Defect life cycle** — New, assigned, in progress, fixed, retest, verified/closed; it may be reopened, rejected, deferred, or duplicated.
36. **Severity vs priority** — Severity is impact; priority is urgency for fixing.
37. **Defect levels** — Blocker stops testing/use; critical breaks key function/data; major affects an important feature; minor has limited impact.
38. **Test summary report** — A release-level report of coverage, results, defects, risks, and recommendation.
39. **RTM** — Requirement Traceability Matrix maps each requirement to its tests and helps prove coverage.
40. **Entry/exit criteria** — Conditions for beginning a test phase and conditions for considering it complete.
41. **Boundary-value analysis** — Test values at, just below, and just above permitted limits.
42. **Equivalence partitioning** — Divide inputs into groups expected to behave the same, then test one representative from each.
43. **Decision-table testing** — Use condition/action combinations to test business rules.
44. **State-transition testing** — Test changes between states, such as active, locked, and disabled accounts.
45. **Test oracle** — A trusted way to decide whether actual behavior is correct: requirement, calculation, baseline, or expert rule.
46. **SDLC** — Requirements, design, development, testing, deployment, and maintenance lifecycle.
47. **STLC** — Requirement analysis, planning, case design, environment setup, execution, defect reporting, closure.
48. **Agile** — Iterative delivery with feedback, collaboration, and frequent working software increments.
49. **Scrum terms** — A sprint is a fixed iteration; backlog is prioritized work; daily stand-up synchronizes the team.
50. **Tester in Agile** — Clarifies acceptance criteria early, designs tests, automates suitable checks, explores risks, reports defects, and supports release quality.

## API and web basics: concise answers

1. **API** — A defined interface allowing software systems to exchange requests and responses.
2. **REST API** — Resource-oriented HTTP API using standard methods and stateless requests.
3. **SOAP API** — Protocol-based web service using XML contracts and strict message standards.
4. **REST vs SOAP** — REST is usually lighter and commonly uses JSON; SOAP is contract-heavy, XML-based, and supports extensive standards.
5. **HTTP methods** — GET reads, POST creates/actions, PUT replaces, PATCH partially updates, DELETE removes.
6. **PUT vs PATCH** — PUT replaces a full resource representation; PATCH changes specified fields.
7. **HTTP status codes** — Standard outcome codes grouped as 2xx success, 4xx client issue, and 5xx server issue.
8. **Common codes** — 200 OK; 201 Created; 400 Bad Request; 401 unauthenticated; 403 unauthorized; 404 absent; 405 method disallowed; 500 server failure; 503 unavailable.
9. **JSON** — Lightweight text format built from objects, arrays, strings, numbers, booleans, and null.
10. **JSON vs XML** — JSON is generally more compact; XML uses tags, attributes, and schemas.
11. **Endpoint** — URL plus method representing an API operation, e.g. `GET /users/42`.
12. **Headers** — Metadata such as `Content-Type`, authorization, language, caching, and correlation IDs.
13. **Request body** — Payload sent with methods such as POST, PUT, and PATCH.
14. **Query vs path parameters** — Path identifies a resource (`/users/42`); query modifies/filter results (`/users?role=admin`).
15. **Authentication** — Proving who the caller is.
16. **Authorization** — Checking what an authenticated caller is permitted to do.
17. **Basic authentication** — Base64-encoded username/password sent in an Authorization header; use only over HTTPS.
18. **Bearer token** — Credential sent as `Authorization: Bearer <token>`.
19. **JWT** — Signed token containing claims; its signature is verified, but its payload should not be assumed secret.
20. **OAuth** — Authorization framework that lets an application access resources without receiving the user's password.
21. **API testing** — Validating status, headers, schema, data, error behavior, authorization, performance, and side effects.
22. **Test a GET API** — Validate status, response schema, values, filters, pagination, missing IDs, auth, and errors.
23. **Test a POST API** — Validate successful creation, required fields, invalid data, duplicate handling, auth, response body, and database side effects.
24. **API validations** — Status, body schema, types, required fields, headers, response time, security, error messages, and persisted data.
25. **Postman** — A client for sending API requests, saving collections, environments, tests, and documentation.
26. **Swagger/OpenAPI** — Standard description and UI for API endpoints, schemas, examples, and authentication.
27. **Idempotency** — Repeating a request produces the same intended final state; GET, PUT, and DELETE should normally be idempotent.
28. **Rate limiting** — Restricting request volume to protect availability and fairness, often returning 429 when exceeded.
29. **CORS** — Browser policy controlling whether one web origin may access resources from another origin.
30. **API versioning** — Managing breaking changes through strategies such as `/v1/users` or media-type headers.

## How to answer situational questions

For any answer, use this simple order: definition → reason → example. Example: “A prepared statement is parameterized SQL. It prevents injection and improves reuse. In a login query, I bind the email rather than concatenate it into the SQL string.”

## Mock interview: questions and model answers

1. **Introduce yourself.** — “I am a Java-focused fresher with hands-on practice in OOP, collections, JDBC, SQL, REST API testing, and manual testing. I enjoy breaking requirements into small testable parts and writing clean, readable programs.”
2. **Describe your project.** — Explain problem, users, stack, your work, one technical challenge, and measurable outcome. Keep it to two minutes.
3. **How would you test a login screen?** — Cover valid/invalid credentials, empty values, password masking, account lock rules, remember-me behavior, sessions, logout, SQL injection strings, rate limits, accessibility, and browser/device behavior.
4. **A production bug is reported. What do you do?** — Confirm impact and reproduction steps, collect evidence, report severity clearly, help isolate the cause, validate the fix, run focused regression, and document the result.
5. **How do you handle a disagreement about a defect?** — Refer to acceptance criteria, reproduce with exact data, state expected versus actual behavior, and involve the product owner when the requirement is unclear.
6. **Why should we hire you?** — Link your fundamentals, learning habit, collaboration, careful testing mindset, and willingness to own tasks to the role.
7. **What is your strength?** — Give one relevant strength plus proof: “I am systematic: I convert requirements into positive, negative, and boundary tests before execution.”
8. **What is your weakness?** — Choose a manageable real area and explain improvement: “Earlier I spent too long perfecting one solution; I now time-box investigation and ask for feedback sooner.”
9. **How do you learn a new technology?** — Start with official basics, build a small example, read errors carefully, practise focused tasks, and document what worked.
10. **Ask the interviewer.** — “What would success look like in the first three months?” and “Which skills will this role use most often?”

## Final interview checklist

- Practise each answer aloud in 30–60 seconds.
- Be ready to write and explain the Java programs in `JavaInterviewPrograms.java`.
- Run the SQL examples in `SQLPractice.sql` and explain the result.
- For testing questions, give one realistic example rather than only definitions.
- Never claim tools or project experience you cannot explain in detail.
