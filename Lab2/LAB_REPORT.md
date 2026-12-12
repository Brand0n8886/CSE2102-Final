The LAB_REPORT.md file has the following sections (in at most 2 pages)
1. Describe the lab objective (see the top of this file)
The lab objective was to construct a pizza factory run for a pizza store using the Java factory pattern concepts demonstrating Liskov principle.

2. The design and architecture of your solution
The Pizza Factory uses a) Pizza interface with the required steps of every pizza, b) PizzaType gives specific flavor of the pizza, c) PizzaFactory logic determine what is needed. PizzaStore maintain flow of the 4 steps prepare, bake, cut, box of the Pizza requirement.

3. Any notable implementation details for your solution such as patterns
The implementation was update to ask the diner what one of the four types of pizza they wanted. When the store passes type Cheese the PizzaFactory is the single reusable instance that has he logic to build it. 

4. Your test strategy and mention edge cases
The test strategy was to confirm that logic and creation did not miss any steps, creating a sample Greek Pizza works and if the user had empty input or enter random information instead of one of the 4 types.

5. Your conclusion including a brief analysis of your solution
The solution meets the requirements of centralized logic with a future consideration that switch is less flexible than the map as the menu expands.

 
 