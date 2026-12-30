# LLD Mock Interview: Design a Music Player App (Mini Spotify)

* **Difficulty:** Medium
* **Target Time:** 60 minutes
* **Focus Areas:** OOP modeling, third-party API integration, playback algorithms, design patterns, extensibility
* **Reference:** *Build Spotify, Music Player App | System Design* (Coder Army – Lecture 18)

> **How to use this file:** If you are practising, read only **Part A** and attempt the problem first. **Part B** is for the interviewer and gives away parts of the solution.

---

# Part A: For the Candidate

## 1. Problem Statement

Design and implement the core classes of a **music player app** similar to Spotify.

A user adds songs to a library, groups them into playlists, and connects an audio output device such as a Bluetooth speaker. They can then play a single song or a whole playlist, choose the order in which the playlist plays, and pause, resume or move between tracks.

The team expects to add **new output devices** and **new playback modes** regularly, so your design should make both easy.

## 2. Functional Requirements

1. **Library.** The app stores songs. Each song has a title, an artist and a file path.
2. **Playlists.** A user can create a playlist by name and add songs from the library to it.
3. **Output devices.** A user can connect a Bluetooth speaker, a wired speaker or headphones, and switch between them while the app is running. One device is active at a time.
4. **Playback.** A user can play a single song, pause it and resume it. The app knows which song is current and whether it is paused.
5. **Playlist playback.** A user can load a playlist, play all of its songs, and move to the next or previous track.
6. **Playback modes.** A user can switch between the modes below while the app is running.

### Playback modes

| Mode | Order of songs |
|---|---|
| Sequential | The order in which they were added to the playlist |
| Shuffle | A random order, with no song repeated until all have played |
| Custom queue | Songs the user has queued come first, in the order they were queued. When the queue is empty, the playlist continues in sequential order |

### Device APIs

Each device comes with its own third-party class. Treat these classes as given: **you cannot change them**. A stub that prints a message is enough for each.

| Device | Class | Method |
|---|---|---|
| Bluetooth speaker | `BluetoothSpeakerAPI` | `playSoundViaBluetooth(String data)` |
| Wired speaker | `WiredSpeakerAPI` | `playSoundViaCable(String data)` |
| Headphones | `HeadphonesAPI` | `playSoundViaJack(String data)` |

## 3. Design Constraints

* Adding a new output device, such as Chromecast or AirPlay, must not require changes to the playback code. Only the code that creates devices may change.
* Adding a new playback mode, such as repeat-one or smart shuffle, must not require changes to the playback code.
* The code that plays songs must not know about any third-party device API.
* Do not use `if-else` or `switch` chains to check device types or playback modes during playback.
* The client should be able to complete the whole flow without knowing how the internal classes work together.

## 4. Out of Scope

Audio streaming and codecs, user accounts, collaborative playlists, recommendations, volume and seeking, databases, concurrency, and any user interface.

## 5. Example

The library has four songs. The first three are added, in this order, to a playlist named `Road Trip`:

| Song | Artist | In `Road Trip` |
|---|---|---|
| Kesariya | Arijit Singh | Yes |
| Ilahi | Mohit Chauhan | Yes |
| Kun Faya Kun | A. R. Rahman | Yes |
| Zinda | Siddharth Mahadevan | No |

A user then does the following:

1. Connects a Bluetooth speaker
2. Plays `Zinda` on its own, pauses it and resumes it
3. Loads `Road Trip` in sequential mode and plays all of it
4. Connects headphones
5. Switches to custom queue mode, which starts the playlist again, and queues `Zinda`
6. Presses next twice, then previous once

The program prints something like this. The exact wording is up to you:

```text
Connected: Bluetooth speaker
[Bluetooth] Playing: Zinda by Siddharth Mahadevan
Paused: Zinda
[Bluetooth] Resuming: Zinda by Siddharth Mahadevan

Playing all of Road Trip (Sequential)
[Bluetooth] Playing: Kesariya by Arijit Singh
[Bluetooth] Playing: Ilahi by Mohit Chauhan
[Bluetooth] Playing: Kun Faya Kun by A. R. Rahman

Connected: Headphones
Mode: Custom queue
Queued: Zinda
[Headphones] Playing: Zinda by Siddharth Mahadevan
[Headphones] Playing: Kesariya by Arijit Singh
[Headphones] Playing: Zinda by Siddharth Mahadevan
```

## 6. Expected Behaviour

Your solution should handle these cases:

| Case | Expected result |
|---|---|
| Play a song or playlist with no device connected | The request is rejected with a clear message, and the current song does not change |
| Pause when nothing is playing | The request is rejected with a clear message, and the app keeps working |
| Pause, then resume | The same song continues, and it is no longer marked as paused |
| Play all of an empty playlist | Nothing plays, and the user is told why |
| Press next on the last track, or previous on the first | Nothing new plays, and the current song does not change |
| Play all in shuffle mode | Every song plays exactly once |
| Press previous in shuffle mode | The song that actually played before this one, not a new random song |
| Queue two songs, then press next three times | The two queued songs play in order, then the playlist continues from where it was |
| Switch device between two songs | The next song plays on the new device, and the playlist keeps its position |

## 7. Deliverables

1. A short list of **clarifying questions and assumptions**.
2. A **walkthrough of the main flow**, from connecting a Bluetooth speaker to playing a whole playlist in shuffle mode.
3. A **class diagram** showing classes, interfaces, key methods and relationships, with correct UML arrows.
4. **Working code** in Java, or another object-oriented language.
5. A **`main()` method** that runs the example above, plus the same playlist in shuffle mode.

### Suggested timing

| Time | Activity |
|---|---|
| 0–5 min | Clarify requirements |
| 5–10 min | Walk through the main flow |
| 10–20 min | Identify classes and draw the diagram |
| 20–45 min | Write the code |
| 45–60 min | Follow-up questions |

---

# Part B: For the Interviewer

**Spoilers below.** Stop here if you have not attempted the problem yet.

## 8. Answers to Likely Clarifying Questions

Share these only when the candidate asks.

| Question | Answer |
|---|---|
| Does the app play real audio? | No. Printing the song is enough, and each song finishes at once |
| Can several devices play at the same time? | No. Connecting a new device replaces the current one |
| Do the device APIs support pausing? | No. Tracking the paused state in the app is enough |
| Can a song be in more than one playlist? | Yes. Playlists share the songs in the library |
| Does the playlist start again after the last song? | No. Playback stops there |
| What happens when the mode changes in the middle of a playlist? | The current song stays as it is, and the playlist starts again in the new order |
| Does a queued song have to be in the playlist? | No. Any song from the library can be queued. If it is also in the playlist, it still plays there in its normal turn |
| Does playing a single song affect the loaded playlist? | No. The playlist keeps its position |
| Is there more than one user? | No. One user and one player |

## 9. Follow-Up Questions

Ask one or two from each level, based on how the candidate is doing.

### Level 1: Modeling

1. What are the distinct responsibilities in this system?
   * *Look for:* data (`Song`, `Playlist`), playing a song (`AudioEngine`), managing the device, and deciding the order of songs are four separate concerns.
2. Walk me through what happens when a user connects a Bluetooth speaker, loads a playlist, selects shuffle and presses play all.
   * *Look for:* the device is created and stored, the playlist is given to the shuffle mode, and each song it returns is passed to the engine along with the active device.
3. What is the relationship between `Playlist` and `Song`?
   * *Look for:* aggregation. A song exists in the library without the playlist and can be in several playlists.

### Level 2: Design patterns

4. **Devices:** The three device APIs have different method names. How does `AudioEngine` play a song on any of them without knowing which one it is?
   * *Look for:* one interface, such as `IAudioOutputDevice` with `playAudio(Song)`, and a class per device that wraps its API, such as `BluetoothSpeakerAdapter` (Adapter).
5. **Device creation:** A user picks `BLUETOOTH`, `WIRED` or `HEADPHONES`. Where do you create the API object and wrap it in its adapter?
   * *Look for:* one place, such as a `DeviceFactory` that takes a `DeviceType` (Factory). A strong candidate notices that a `switch` here is acceptable because it is the only one, or replaces it with a map of creators.
6. **Playback modes:** How can a user change the mode at runtime without any change to the player?
   * *Look for:* a `PlayStrategy` interface with methods such as `setPlaylist`, `hasNext`, `next`, `hasPrevious` and `previous`, and a class per mode (Strategy).
7. **Client code:** Playing a playlist involves the device, the playlist, the mode and the engine. Should the client call all of them?
   * *Look for:* one entry point, such as `MusicPlayerFacade`, that coordinates them (Facade), with the actual rules staying in the other classes.
8. **Shared state:** Which of `DeviceManager`, `PlaylistManager`, `StrategyManager` and `MusicPlayerFacade` should have only one instance? How do you guarantee it?
   * *Look for:* Singleton as one answer, along with its costs: hidden dependencies, shared state between tests and thread-safe creation. Creating one instance and passing it in is an equally good answer.

### Level 3: Trade-offs and changing requirements

9. Only the custom queue mode needs `addToNext(song)`. Where does that method belong?
   * *Look for:* putting it in `PlayStrategy` forces the other modes to ignore it or throw an error, which breaks Interface Segregation or Liskov Substitution. Alternatives are a separate interface, or a queue kept outside the modes so that it works with all of them.
10. In custom queue mode, a user plays two queued songs and then presses previous twice. What should play, and how does your code know?
    * *Look for:* a history of what actually played, such as a stack. Moving an index back in the playlist skips the queued songs.
11. How do you make sure shuffle never repeats a song, and that previous works?
    * *Look for:* shuffling a copy of the list once and moving an index through it. Picking a random song each time needs extra tracking. The original playlist must keep its order.
12. A user adds a song to a playlist while it is playing. What happens?
    * *Look for:* a clear choice between working on a copy, which is predictable but misses the new song, and sharing the list, which includes it but can break indexes and the shuffle order.
13. How does your design support both a single song and a full playlist?
    * *Look for:* both end in the same engine method. The mode only decides which song comes next, so a single song does not need one.
14. We want to add AirPlay and a repeat-one mode. Which existing files did you touch?
    * *Look for:* an adapter, a strategy, and an honest account of whether the factory and enums had to change as well. With repeat-one, `hasNext()` is always true, so a play-all loop would never end.
15. The Bluetooth speaker disconnects in the middle of a song. What changes in your design?
    * *Look for:* the device reports the event (Observer), and the player pauses and keeps its position.

## 10. Common Mistakes

* The player calls `playSoundViaBluetooth()` and the other APIs directly, behind an `if-else` chain.
* The third-party API classes are changed to share an interface, instead of being wrapped.
* The facade holds the playlists, picks the next song and tracks the paused state itself.
* Shuffle reorders the playlist itself, so sequential mode is broken afterwards.
* Previous in shuffle or custom queue mode returns a song that was not played before.
* The current song is updated before checking that a device is connected.
* Singletons are used everywhere without a reason the candidate can explain.

## 11. Evaluation Rubric

Score each area from 0 to 2: **0** = missing, **1** = partly done, **2** = done well and explained.

| Area | What a score of 2 looks like | Score |
|---|---|---|
| Requirements | Asks useful questions, states assumptions and explains the main flow | /2 |
| Responsibilities | Models, playback, devices and song order are separate | /2 |
| Extensibility | New devices and playback modes need no changes to the playback code | /2 |
| Patterns | Each pattern solves a real problem, and the candidate can say which | /2 |
| Class diagram | Relationships are correct and match the code | /2 |
| Working code | Compiles and handles every case in section 6 | /2 |
| Trade-offs | Explains the downsides of their own choices | /2 |

**Result out of 14:** 12–14 strong hire, 9–11 hire, 6–8 borderline, 0–5 needs more practice.

## 12. Self-Check

- [ ] `Song` and `Playlist` only hold data, and know nothing about devices or playback modes.
- [ ] Every device API is wrapped behind one shared interface, and the API classes are unchanged.
- [ ] Devices are created in one place, and nothing else checks the device type.
- [ ] Each playback mode is its own class and can be swapped at runtime, with no type checks in the player.
- [ ] Shuffle plays every song once and leaves the playlist's own order unchanged.
- [ ] Previous returns the song that actually played before, in every mode.
- [ ] The client uses a single entry point for the whole flow.
- [ ] There is one shared source of playlists and one active device, and I can defend how I did it.
- [ ] A missing device, an empty playlist and pausing when idle are all handled with a clear message.
- [ ] The class diagram matches the code.
