## NFR Explanation – Maintainability and Extensibility

The implementation addresses maintainability and extensibility by using a clear and simple data
model in which each meal encapsulates its own ingredients and descriptive metadata.
The ingredient-view functionality operates generically on the Meal object and does not depend
on concrete meal categories or dietary rules, which allows new categories or rules to be added
without changing existing logic.
Meal categories are represented in a structured way (e.g., via enum),
so extending the set of supported categories only requires adding new values rather than
modifying application code.
This design reduces coupling between data representation and feature logic, making future
changes easier to implement.
As a limitation, dietary rules are currently descriptive only and not enforced by a dedicated
rule-processing component.
