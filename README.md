# Course Learning App (Android)

An Android app prototype for browsing online courses, written in Java with XML layouts. It was my final project for a Mobile Development course (June 2024).

| Landing page | Topics | Popular courses |
|---|---|---|
| <img src="screenshots/1-landing.png" width="230" alt="Landing page with a Today button"> | <img src="screenshots/2-topics.png" width="230" alt="Topic selection page with four categories"> | <img src="screenshots/3-courses.png" width="230" alt="Scrollable list of courses with prices"> |

## What it does

1. **Landing page:** a welcome screen. The "Today" button opens the topics page.
2. **Topics page:** four learning categories and a popular course banner. The first category opens the course list.
3. **Course list:** a scrollable list of courses with titles, prices and icons.

## Built with

- Java, XML layouts and ConstraintLayout
- RecyclerView with a custom adapter for the course list
- Glide for loading images
- Material Components
- Minimum Android 7.0 (API 24), target API 34

## Code structure

```
app/src/main/java/com/example/finalproject/
    Activity/MainActivity.java           Landing page
    Activity/MainActivity2.java          Topics page
    Activity/CoursesListActivity.java    Course list
    Adapter/CoursesAdapter.java          Binds courses to the list
    Domain/CoursesDomain.java            Course data model
```

## Running it

Open the folder in Android Studio, let Gradle sync, then run it on an emulator or device.

> The original project-level Gradle files were lost, so they were recreated for this repository. The main library versions come from the original build. The recreated setup has not been built yet.

## Current limitations

- This is a UI prototype: courses are hard-coded, with no backend, accounts or payments.
- Only the first category button and the "Today" button are connected.
- A course details page has a layout (`activity_aicourse_main3.xml`), but its activity code is missing, so it can't be opened.
