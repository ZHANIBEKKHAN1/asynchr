Comparison of Inheritance, Composition, and Aggregation


Feature              | Inheritance                  | Composition                  | Aggregation

Relationship Type    | IS-A                         | PART-OF (Strong HAS-A)       | HAS-A (Weak HAS-A)
Coupling             | Tight coupling               | Moderate / Strong coupling   | Loose coupling
Lifecycle/Ownership  | Child inherits parent;       | Dependent; destroyed with    | Independent; lives outside
                     | bound at compile time        | container                    | container
Flexibility          | Low (static)                 | High (swap parts at runtime) | High (share/reassign refs)
Code Reuse           | Inherits fields/methods      | Delegates to internal parts  | Holds external references
Example              | Dog IS-A Animal              | Car HAS-A Engine             | Department HAS-A Professor