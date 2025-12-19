# Functional Requirement
I selected the functional requirement **FR2**  
*“view the list of ingredients required for each meal”*.

# Non-Functional Requirements
I selected the non-functional requirement **NFR3**
*“the platform should be easy to maintain and extend 
with new meal types or dietary rules”*.

## Why I selected this FR and this NFR
The chosen FR is a core user need because users must understand 
which ingredients are required before they can place an order. 
The chosen NFR is important because the meal catalogue 
and dietary rules (e.g., vegan, gluten-free) are likely to evolve 
over time, so the system should support changes with minimal effort.

## How these two requirements relate to each other
To implement the ingredient view in a clean way, meals and their 
ingredients should be represented with clear data structures 
(e.g., a `Meal` object containing an ingredient list and metadata 
like categories). This structure also supports the selected NFR, 
because new meals or new dietary categories can be added without 
changing the existing logic.

## Why implementing the chosen FR is a reasonable scope for the prototype
Displaying ingredients for a selected meal is small enough to implement 
with in-memory data structures, but still demonstrates meaningful 
functionality and a realistic workflow (select a meal → show its ingredients). 
It can be demonstrated easily in a command-line program with sample 
meals and sample runs, which fits the prototype scope and the assignment 
constraints.