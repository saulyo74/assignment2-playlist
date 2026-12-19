# Playlist

## 1. Overview & Class Diagram

This project implements the core domain model
of a music application in Java 17+ using strict encapsulation, fixed-size arrays (no `ArrayList` or exceptions), and defensive validation for invalid or missing inputs. It models immutable `Artist` records, `Song` entities that track playback and like counts under a one-like-per-play rule, and `Playlist` containers that preserve song order while allowing shared references across playlists. A demo driver (`Main`) and unit-style verification suite (`LabTests`) demonstrate object relationships, copy semantics, and edge cases.

UML Class Diagram
![UML Class Diagram](docs/classes.jpg)

## 2. How to Compile and Run

Compile all sources into `out/` (no `package` declarations):

```bash
javac -d out src/*.java
```
Run the demo application and the test suite:
```bash
java -cp out Main
java -cp out LabTests
```

## 3. Screenshots

Main output: ![Main output](docs/screenshots/Main.jpg)

LabTests output: ![LabTests output](docs/screenshots/LabTests.jpg)

## 4. Design Notes & Bug Fix

Why `getArtist()` can return the reference while `getSongs()` must return a copy: `Artist` is immutable (all fields are `final`, no setters, and invalid inputs normalize to safe defaults), so sharing the reference cannot corrupt its state. By contrast, `getSongs()` exposes the playlist's internal array representation; returning the underlying array directly would let callers mutate elements, insert `null` s, or break `count` /ordering invariants, so a defensive copy of length `count` is required.

Why `Playlist` -> `Song` is aggregation: A `Song` can exist independently of any `Playlist` and can belong to multiple playlists simultaneously (sharing playback and like counts). Removing or discarding a playlist does not destroy the song objects.

Bug encountered and fix: During initial runs, console output displayed `?` instead of `-` between fields in `Song.toString()` and `Playlist.toString()` due to a non-ASCII dash combined with a stale build in `out/` and console encoding mismatch on Windows. Replacing the separator with a standard ASCII hyphen (`-`) and rebuilding the project (`out/`) resolved the issue across all environments. 

## 5. AI Use

Used Google Gemini for permitted non-code assistance: clarifying theoretical OOP concepts, drafting the `README.md` structure, and troubleshooting a Windows console encoding / stale `out/` build issue. All source code was written by me. IDE AI code completion was turned off. 