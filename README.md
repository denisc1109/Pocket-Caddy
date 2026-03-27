# My Personal Project

Project Name: **PocketCaddy**

## Project Proposal

PocketCaddie is a Java desktop application that _helps golfers make better club and swing decisions based on their own practice data_. Users record carry distances for each club during practice, and the application maintains a current yardage estimate using recent averages. When playing on the course, the user can enter a target distance along with basic conditions (such as location, lie, elevation, and ground wetness), and PocketCaddie recommends an appropriate club and approximate swing power.

**Intended users:** golfers who practice regularly and want a simple, personalized reference for their club yardages and on-course decision making.  
**Why I’m interested:** I play golf and often track my distances informally, but I wanted a more structured way to keep my yardages up to date and translate practice data into practical on-course recommendations.

Key features I plan to include:

- Recording and updating average carry distances for each club
- Viewing a summary of all clubs and their current yardages
- Receiving a club and swing power recommendation based on distance and conditions

## User Stories

- As a user, I want to be able to _record a practise shot_ for a _specific club_ (carry distance) so that my yardage estimates stay up to date
- As a user, I want to be able to _view a list of all clubs_ and their _average carry distances_
- As a user, I want to be able to _view the distance history_ for a _selected club_ so that I can see how consistent my yardages are over time
- As a user, I want to be able to _get a club and swing power recommendation_ by entering a _target distance and conditions_
- As a user, I want to be able to _save the entire state of my PocketCaddy application to file_, so hat I can resume later without losing my recorded practice data
- As a user, I want to be able to _load the previously saved state of my PocketCaddy application from file_, so that I can continue exactly where I left off

# Instructions for End User

- You can view the panel that displays the Clubs(X) that have already been added to the Bag (Y) by viewing the list of clubs on the left side of the GUI
- You can generate the first required action related to the user story "adding multiple Xs to a Y" by selecting a club and entering a shot distance, then clicking the "Add Shot" button
- You can generate the second required action by entering a target distance and clicking the "Recommend" button to receive a club recommendation
- You can save the state by clicking the "Save" button
- You can reload the state by clicking the "Load" button
- You can locate my visual component by observing the splash screen image that appears when the application starts.

# Phase 4: Task 2

Fri Mar 27 16:23:17 PDT 2026
Added 123-yard shot to HYBRID_4

Fri Mar 27 16:23:24 PDT 2026
Added 321-yard shot to WOOD_3

Fri Mar 27 16:23:28 PDT 2026
Generated recommendation: WOOD_3 at 100% power for 321 yards

Fri Mar 27 16:23:35 PDT 2026
Saved bag to file.

Fri Mar 27 16:23:37 PDT 2026
Added 321-yard shot to WOOD_3

Fri Mar 27 16:23:37 PDT 2026
Added 123-yard shot to HYBRID_4

Fri Mar 27 16:23:37 PDT 2026
Added 123-yard shot to IRON_7

Fri Mar 27 16:23:37 PDT 2026
Loaded bag from file.

# Phase 4: Task 3

One refactoring i would make is to reduce the responsibilities of the PocketCaddyGUI class. Currently, it handles both the user interface logic and directly interacts with the model and persistence layers. This makes the class large and harder to maintain. A better design would be to introduce a controller class that acts as an intermediary between the GUI and the model. The GUI would only be responsible for displaying information and capturing user input, while the controller would handle the logic of adding shots, generating recommendations, and saving/loading data.

Another improvement would be to further encapsulate persistence related behavior. Currently, jsonreader and jsonwriter are used directly in multiple places. Introducing a higherlevel class could centralize file operations and simplify how saving and loading are handled across the application. tThis would reduce duplication and make it easier to change the persistence mechanism in the future without affecting other parts of the system.
