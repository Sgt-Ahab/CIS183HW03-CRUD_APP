CIS 183 CRUD APP README
==========================
==== by David Sargent=====
==========================
The CRUD app uses two persistent databases named "Students" and "Majors" using ListView adapters for showcasing data,
duplication checks in the Add Student's Username and Major's name. The app has a multi-criteria search filter to find Students with ease.

----HOW TO USE THE PROGRAM------
- Main Screen: View all students (first name, last name, username), tap a Student to update/view details, or long-click to permanently delete them.
- Add / Update Student: Add new Students with unique usernames (fields clear automatically after success) or access a student from Main Screen, and edit the details.
- Add Major: Make a major with its prefix (maximum 10 characters) duplicate major names are blocked, and new majors are seen in the spinner for usage.
- Search: Filter students by First name, last name, username, GPA range (minimum / maximum), major or "All Majors", displaying all Student attributes in the result list.

====ENCOUNTERED ISSUES========
- Spinner Index alignment
- Cell view(s) constraints
- Over-saturated Databasev1
=====EXPECTED LIMITATIONS=====
- Large name UI overflow
- All rubric features are completed   
-------------------------