# All-in-One Media — CloudStream

Initial CloudStream plugin project with an automated .cs3 build workflow.

## Implemented in the first build
- Dailymotion public video search and playback integration.
- CloudStream .cs3 packaging through GitHub Actions.

## Planned catalogue
Movies, series, anime, Korean and other Asian content, dubbed content, and a separate 18+ category are planned; they are not all implemented in this first build.

## Limitations
Subscription services such as Netflix, Prime Video, Disney+ and similar platforms may be listed as official-site links only unless they provide supported playback access. This project does not bypass DRM, subscriptions, paywalls, logins, or geographic restrictions, and does not distribute unauthorized copyrighted streams. Any 18+ integration must use lawful sources and comply with applicable law and platform rules.

## Install
After a successful GitHub Actions run, open Releases and download the .cs3 asset. A failed build will not produce a valid installable release.

## Local build
Requires JDK 17, Android SDK, and Gradle 8.12. Run: gradle make
