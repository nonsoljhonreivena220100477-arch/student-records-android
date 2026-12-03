Team motto: What you believe is what you become :>

Student Records

A small Android app for managing student records. It supports Create, Read, Update and Delete (CRUD), and the data is saved on the phone, so it survives closing the app.

Built as a team for the Team Code Collaboration with Git & GitHub laboratory activity.

Screenshot

Student Records app screenshot

Features Create: add a student (name, course, year level) with validation Read: list of students sorted by name, with search by name or course Update: edit an existing student Delete: delete with a confirmation dialog Light and dark theme 5 sample students are loaded the first time the app is installed Tech Stack Kotlin Jetpack Compose (screens) Room / SQLite (local database) Git and GitHub (version control, pull requests, code review) Android Studio Team Members and Roles Member Name Role Feature Branch 1 Nonsol, Jhon Reiven A. Team Leader / Repo Maintainer Project setup, database, docs feature/setup-docs 2 Olalia, Robe Cholo G. Developer Create: add student screen feature/create 3 Olango, Yeshabelle M. Developer Read: student list + search feature/read 4 Odvina, Angie T. Developer Update: edit student screen feature/update 5 Odvina, Angie T. Developer / UI Delete + app theme feature/delete How to Clone and Run

Requirements: Git, the latest stable Android Studio (with the Android SDK), and an emulator or an Android phone with USB debugging turned on.

Open Android Studio. On the Welcome screen click Clone Repository (or File > New > Project from Version Control). Open the GitHub tab, select student-records-android, and click Clone. Click Trust Project when asked. Or use the terminal: git clone Wait for Gradle sync to finish. The first sync can take several minutes. Pick an emulator (Device Manager) or connect your phone. Click Run (green triangle).

If you changed the database before, uninstall the old app from the emulator first so the sample data loads again.

Team Workflow Nobody pushes directly to the main branch. All changes go through a pull request. Every pull request needs at least one approval from the assigned reviewer. Each member works on their own feature branch and their own files. Commit messages use prefixes: feat:, fix:, docs:, style:, chore:. Only the Team Leader edits the Gradle files. Project Structure app/src/main/java/com/example/studentrecords/ ├── MainActivity.kt ├── StudentViewModel.kt ├── data/ Student.kt, StudentDao.kt, AppDatabase.kt ├── util/ Validation.kt └── ui/ AddStudentScreen.kt, StudentListScreen.kt, EditStudentScreen.kt, DeleteConfirmDialog.kt, 
Team Workflow Nobody pushes directly to the main branch. All changes go through a pull request. Every pull request needs at least one approval from the assigned reviewer. Each member works on their own feature branch and their own files. Commit messages use prefixes: feat:, fix:, docs:, style:, chore:. Only the Team Leader edits the Gradle files. Project Structure app/src/main/java/com/example/studentrecords/ ├── MainActivity.kt ├── StudentViewModel.kt ├── data/ Student.kt, StudentDao.kt, AppDatabase.kt ├── util/ Validation.kt └── ui/ AddStudentScreen.kt, StudentListScreen.kt, EditStudentScreen.kt, DeleteConfirmDialog.kt, Features Create: add a student (name, course, year level) with validation Read: list of students sorted by name, with search by name or course Update: edit an existing student Delete: delete with a confirmation dialog Light and dark theme 5 sample students are loaded the first time the app is installed Tech Stack Kotlin Jetpack Compose (screens) Room / SQLite (local database) Git and GitHub (version control, pull requests, code review) Android Studio Team Members and Roles Member Name Role Feature Branch 1 Nonsol, Jhon Reiven A. Team Leader / Repo Maintainer Project setup, database, docs feature/setup-docs 2 Olalia, Robe Cholo G. Developer Create: add student screen feature/create 3 Olango, Yeshabelle M. Developer Read: student list + search feature/read 4 Odvina, Angie T. Developer Update: edit student screen feature/update 5 Odvina, Angie T. Developer / UI Delete + app theme feature/delete How to Clone and Run

Requirements: Git, the latest stable Android Studio (with the Android SDK), and an emulator or an Android phone with USB debugging turned on.

Open Android Studio. On the Welcome screen click Clone Repository (or File > New > Project from Version Control). Open the GitHub tab, select student-records-android, and click Clone. Click Trust Project when asked. Or use the terminal: git clone Wait for Gradle sync to finish. The first sync can take several minutes. Pick an emulator (Device Manager) or connect your phone. Click Run (green triangle).

If you changed the database before, uninstall the old app from the emulator first so the sample data loads again.

Team Workflow Nobody pushes directly to the main branch. All changes go through a pull request. Every pull request needs at least one approval from the assigned reviewer. Each member works on their own feature branch and their own files. Commit messages use prefixes: feat:, fix:, docs:, style:, chore:. Only the Team Leader edits the Gradle files. Project Structure app/src/main/java/com/example/studentrecords/ ├── MainActivity.kt ├── StudentViewModel.kt ├── data/ Student.kt, StudentDao.kt, AppDatabase.kt ├── util/ Validation.kt └── ui/ AddStudentScreen.kt, StudentListScreen.kt, EditStudentScreen.kt, DeleteConfirmDialog.kt, them
Features
Create: add a student (name, course, year level) with validation
Read: list of students sorted by name, with search by name or course
Update: edit an existing student
Delete: delete with a confirmation dialog
Light and dark theme
5 sample students are loaded the first time the app is installed
Tech Stack
Kotlin
Jetpack Compose (screens)
Room / SQLite (local database)
Git and GitHub (version control, pull requests, code review)
Android Studio
Team Members and Roles
Member	Name	Role	Feature	Branch
1	Nonsol, Jhon Reiven A.	Team Leader / Repo Maintainer	Project setup, database, docs	feature/setup-docs
2	Olalia, Robe Cholo G.	Developer	Create: add student screen	feature/create
3	Olango, Yeshabelle M.	Developer	Read: student list + search	feature/read
4	Odvina, Angie T.	Developer	Update: edit student screen	feature/update
5	Odvina, Angie T.	Developer / UI	Delete + app theme	feature/delete
How to Clone and Run

Requirements: Git, the latest stable Android Studio (with the Android SDK), and an emulator or an Android phone with USB debugging turned on.

Open Android Studio. On the Welcome screen click Clone Repository (or File > New > Project from Version Control).
Open the GitHub tab, select student-records-android, and click Clone. Click Trust Project when asked.
Or use the terminal: git clone <repository-url>
Wait for Gradle sync to finish. The first sync can take several minutes.
Pick an emulator (Device Manager) or connect your phone.
Click Run (green triangle).

If you changed the database before, uninstall the old app from the emulator first so the sample data loads again.

Team Workflow
Nobody pushes directly to the main branch. All changes go through a pull request.
Every pull request needs at least one approval from the assigned reviewer.
Each member works on their own feature branch and their own files.
Commit messages use prefixes: feat:, fix:, docs:, style:, chore:.
Only the Team Leader edits the Gradle files.
Project Structure
app/src/main/java/com/example/studentrecords/
├── MainActivity.kt
├── StudentViewModel.kt
├── data/        Student.kt, StudentDao.kt, AppDatabase.kt
├── util/        Validation.kt
└── ui/          AddStudentScreen.kt, StudentListScreen.kt,
                 EditStudentScreen.kt, DeleteConfirmDialog.kt, them
