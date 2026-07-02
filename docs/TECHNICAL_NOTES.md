# Technical Notes

## Architecture

The original design combines four layers:

1. Classroom sensing layer: occupancy counters, sensors, and camera snapshots.
2. Cloud/backend layer: classroom occupancy, course schedules, user data, comments, exams, and study plans.
3. Recommendation layer: scoring classrooms by schedule availability, occupancy ratio, floor level, and time context.
4. Android client: classroom browsing, recommendation, search, comments, exam reminders, and study plans.

## Android Source

The Android project is under `src/`.

Important source locations:

- `src/app/src/main/java/com/example/cuistar/test1/Manager/DataManager.java`: classroom data loading and recommendation scoring.
- `src/app/src/main/java/com/example/cuistar/test1/fragments/BuildingFragment.java`: main classroom recommendation entry.
- `src/app/src/main/java/com/example/cuistar/test1/activity/ClassroomActivity.java`: classroom detail page, camera snapshot request, and OpenCV detection prototype.
- `src/app/src/main/res/raw/haarcascade_upperbody.xml`: OpenCV cascade model used by the prototype.

## Legacy Dependencies

This is a 2017-era Android project. It uses:

- Android Gradle plugin 2.x style configuration
- Gradle 3.3 wrapper
- Android support libraries 25.x
- Bmob backend cloud SDK
- LitePal
- OpenCV Android SDK

Running the project on a modern Android Studio setup may require Gradle and dependency migration.

## Public Repository Notes

The repository is intended as a historical project archive. Some service tokens in the source may be expired legacy credentials. For active reuse, replace them with your own backend and camera service configuration.

