# SmartClassroom 2017

An Android-based smart classroom recommendation system for university self-study scenarios, built with IoT data and human detection.

## Overview

SmartClassroom 2017 is a mobile prototype designed to help students find suitable self-study classrooms. It recommends classrooms based on occupancy, course schedules, building location, floor level, and usage context. By guiding students toward selected classrooms, the system also helps reduce energy waste from low-occupancy rooms.

The project was also presented under names such as "Where to Study", "Ruwo Classroom", and "Zero-Carbon Room" in student innovation and entrepreneurship competitions.

## Features

- Classroom occupancy and course status overview
- Classroom recommendation based on occupancy, schedule, and floor level
- Future available classroom search
- Classroom details, comments, and study activities
- Exam reminders and study plan tracking
- Camera snapshot and OpenCV-based human detection prototype

## Tech Stack

- Android / Java
- Gradle
- Bmob backend cloud
- LitePal local storage
- OpenCV Android SDK
- EZVIZ camera snapshot API

## Structure

```text
SmartClassroom_2017/
├── docs/   Project documentation
├── src/    Android Studio source project
└── demo/   Demo video
```

See [docs](docs/) for more project background and technical notes.

## Notes

This repository contains a competition prototype from around 2017, so the dependency versions are old. Running it again may require an older Android Studio, Gradle, and Android SDK setup.

Before publishing the repository, remove third-party service keys, build outputs, cache files, and APK artifacts.
