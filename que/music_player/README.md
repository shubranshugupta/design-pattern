# Music Player App (Mini Spotify)

A low-level design of a simplified Spotify, written in Java. Users can build a song library and playlists, connect an output device, and play music in sequential, shuffle or custom queue mode. The design uses the Adapter, Factory Method, Strategy, Facade and Singleton patterns, so new devices and playback modes can be added without changing the playback code.

The full problem statement is in [design_a_music_player_app_spotify.md](./design_a_music_player_app_spotify.md).

## ✅ Features

- Store songs in a library and group them into playlists
- Connect a Bluetooth speaker, wired speaker or headphones, and switch between them at any time
- Play a single song, pause it and resume it
- Play a whole playlist, or move to the next or previous track
- Switch between sequential, shuffle and custom queue modes at runtime
- Print a clear message for invalid actions, such as playing with no device connected

The device APIs are stubs that print a message. Audio streaming, user accounts, recommendations, volume, seeking, databases, concurrency and a user interface are out of scope.

## 📐 Class Diagram

```mermaid
classDiagram
    class MusicPlayerFacade {
        +addSong(song)
        +createPlaylist(name)
        +addSongToPlaylist(playlistName, songTitle)
        +connectDevice(factory)
        +setPlaybackStrategy(strategy)
        +loadPlaylist(name)
        +playSong(title)
        +pause()
        +resume()
        +playAll()
        +playNext()
        +playPrevious()
    }
    class SongManager {
        <<singleton>>
        +getInstance()$ SongManager
        +add(song)
        +remove(song)
        +findSongByTitle(title) Song
    }
    class PlaylistManager {
        <<singleton>>
        +getInstance()$ PlaylistManager
        +add(playlist)
        +remove(playlist)
        +findPlaylistByName(name) Playlist
    }
    class DeviceManager {
        <<singleton>>
        +getInstance()$ DeviceManager
        +connect(factory)
        +isConnected() boolean
        +getActiveDevice() AudioOutputDevice
    }
    class AudioEngine {
        -boolean paused
        +play(device, song)
        +pause()
        +resume(device)
    }
    class Song {
        -String title
        -List~String~ artists
        -String path
    }
    class Playlist {
        -String name
        +add(song)
        +remove(song)
    }
    class PlaybackStrategy {
        <<interface>>
        +setPlaylist(playlist)
        +hasNext() boolean
        +next() Song
        +hasPrevious() boolean
        +previous() Song
    }
    class SequentialPlaybackStrategy
    class ShufflePlaybackStrategy
    class CustomQueuePlaybackStrategy {
        +addToNext(song)
    }
    class AudioOutputDevice {
        <<interface>>
        +playAudio(song)
        +getName() String
    }
    class BluetoothSpeakerAdapter
    class WiredSpeakerAdapter
    class HeadphoneAdapter
    class BluetoothSpeakerAPI {
        +playSoundViaBluetooth(data)
    }
    class WiredSpeakerAPI {
        +playSoundViaCable(data)
    }
    class HeadphonesAPI {
        +playSoundViaJack(data)
    }
    class DeviceFactory {
        <<interface>>
        +createDevice() AudioOutputDevice
    }
    class BluetoothSpeakerFactory
    class WiredSpeakerFactory
    class HeadphoneFactory

    MusicPlayerFacade --> SongManager
    MusicPlayerFacade --> PlaylistManager
    MusicPlayerFacade --> DeviceManager
    MusicPlayerFacade --> AudioEngine
    MusicPlayerFacade o-- PlaybackStrategy
    MusicPlayerFacade --> "0..1" Playlist : current
    MusicPlayerFacade ..> DeviceFactory : uses

    SongManager "1" o-- "*" Song
    PlaylistManager "1" o-- "*" Playlist
    Playlist "*" o-- "*" Song
    AudioEngine --> "0..1" Song : current
    AudioEngine ..> AudioOutputDevice : uses

    PlaybackStrategy <|.. SequentialPlaybackStrategy
    PlaybackStrategy <|.. ShufflePlaybackStrategy
    PlaybackStrategy <|.. CustomQueuePlaybackStrategy
    PlaybackStrategy ..> Playlist : uses

    DeviceManager o-- "0..1" AudioOutputDevice : active
    DeviceManager ..> DeviceFactory : uses
    AudioOutputDevice <|.. BluetoothSpeakerAdapter
    AudioOutputDevice <|.. WiredSpeakerAdapter
    AudioOutputDevice <|.. HeadphoneAdapter
    BluetoothSpeakerAdapter --> BluetoothSpeakerAPI
    WiredSpeakerAdapter --> WiredSpeakerAPI
    HeadphoneAdapter --> HeadphonesAPI

    DeviceFactory <|.. BluetoothSpeakerFactory
    DeviceFactory <|.. WiredSpeakerFactory
    DeviceFactory <|.. HeadphoneFactory
    BluetoothSpeakerFactory ..> BluetoothSpeakerAdapter : creates
    WiredSpeakerFactory ..> WiredSpeakerAdapter : creates
    HeadphoneFactory ..> HeadphoneAdapter : creates
```

`MainClass` is the client that creates and connects these objects. It is left out of the diagram, along with simple getters, to keep it readable.

## 🧩 Classes

| Class | Responsibility |
|---|---|
| [`MusicPlayerFacade`](./src/MusicPlayerFacade.java) | Entry point for the client. Coordinates the other classes and prints a message when an action is invalid |
| [`Song`](./src/song/Song.java) | Holds a song's title, artists and file path. Cannot be changed once created |
| [`SongManager`](./src/song/SongManager.java) | Keeps the song library and finds songs by title |
| [`Playlist`](./src/playlist/Playlist.java) | A named, ordered list of songs. Exposes the list as read-only |
| [`PlaylistManager`](./src/playlist/PlaylistManager.java) | Keeps all playlists and finds them by name |
| [`AudioEngine`](./src/engine/AudioEngine.java) | Plays, pauses and resumes. Tracks the current song and whether it is paused |
| [`PlaybackStrategy`](./src/playback/PlaybackStrategy.java) | Interface for a playback mode. Chooses the next or previous song, but does not play it |
| [`SequentialPlaybackStrategy`](./src/playback/impl/SequentialPlaybackStrategy.java) | Follows the playlist order |
| [`ShufflePlaybackStrategy`](./src/playback/impl/ShufflePlaybackStrategy.java) | Follows a shuffled copy of the playlist, so no song repeats |
| [`CustomQueuePlaybackStrategy`](./src/playback/impl/CustomQueuePlaybackStrategy.java) | Plays queued songs first, then continues the playlist |
| [`AudioOutputDevice`](./src/device/AudioOutputDevice.java) | Interface for anything that can play a song |
| [`BluetoothSpeakerAdapter`](./src/device/impl/BluetoothSpeakerAdapter.java), [`WiredSpeakerAdapter`](./src/device/impl/WiredSpeakerAdapter.java), [`HeadphoneAdapter`](./src/device/impl/HeadphoneAdapter.java) | Each one wraps a third-party API behind `AudioOutputDevice` |
| [`BluetoothSpeakerAPI`](./src/device/api/BluetoothSpeakerAPI.java), [`WiredSpeakerAPI`](./src/device/api/WiredSpeakerAPI.java), [`HeadphonesAPI`](./src/device/api/HeadphonesAPI.java) | Stand-ins for third-party classes, each with a different method. All three only print a message |
| [`DeviceFactory`](./src/device/DeviceFactory.java) | Interface for creating a device |
| [`BluetoothSpeakerFactory`](./src/device/impl/BluetoothSpeakerFactory.java), [`WiredSpeakerFactory`](./src/device/impl/WiredSpeakerFactory.java), [`HeadphoneFactory`](./src/device/impl/HeadphoneFactory.java) | Create one device each, along with the API it wraps |
| [`DeviceManager`](./src/device/DeviceManager.java) | Keeps the active device. Throws an error if none is connected |

## 🎵 Playback Flow

When the client calls `playNext()`:

1. The facade gets the active device from `DeviceManager`.
2. The current playback strategy returns the next song.
3. `AudioEngine` plays the song on the device and records it as the current song.
4. The adapter turns the song into the text its API expects and calls the API.

The device comes first, so the playlist does not lose its position when nothing is connected. `playAll()` restarts the playlist and repeats steps 2 to 4 until no songs are left.

### How the custom queue picks a song

1. If any songs are queued, the first one plays.
2. Otherwise, if the user went back earlier, it moves forward through the songs already played.
3. Otherwise, the next song in the playlist plays.

Every song played is added to a history, so `playPrevious()` returns the song that actually played before, even if it came from the queue.

## 🎨 Design Patterns

| Pattern | Where | Why |
|---|---|---|
| [Adapter](../../structural/adapter) | `AudioOutputDevice` | The engine plays on any device, although every API has a different method |
| [Factory Method](../../creational/factory) | `DeviceFactory` | `DeviceManager` connects a device without knowing its concrete class |
| [Strategy](../../behavioural/strategy) | `PlaybackStrategy` | The playback mode can change at runtime, without checking its type |
| [Facade](../../structural/facade) | `MusicPlayerFacade` | The client uses one class instead of coordinating many |
| [Singleton](../../creational/singleton) | `SongManager`, `PlaylistManager`, `DeviceManager` | There is one shared library, one set of playlists and one active device |

## 🧱 SOLID Principles

- **Single Responsibility**: songs, playlists, devices, song order and playback are handled by separate classes.
- **Open/Closed**: a new device or playback mode only needs new classes. `AudioEngine`, `DeviceManager` and `MusicPlayerFacade` do not change.
- **Liskov Substitution**: any `AudioOutputDevice` or `PlaybackStrategy` can replace another without type checks.
- **Interface Segregation**: `addToNext()` is only in `CustomQueuePlaybackStrategy`, so the other modes do not have to implement a method they cannot support.
- **Dependency Inversion**: `AudioEngine` depends on `AudioOutputDevice`, and the facade on `PlaybackStrategy` and `DeviceFactory`. The concrete objects are passed in.

## 🔌 Extending the Design

To add a device, wrap its API in an adapter:

```java
package device.impl;

import device.AudioOutputDevice;
import device.api.AirPlayAPI;
import song.Song;

public class AirPlayAdapter implements AudioOutputDevice {
    private final AirPlayAPI api;

    public AirPlayAdapter(AirPlayAPI api) {
        this.api = api;
    }

    @Override
    public void playAudio(Song song) {
        api.streamViaAirPlay(song.getTitle() + " by " + song.getArtistsAsString());
    }

    @Override
    public String getName() {
        return "AirPlay";
    }
}
```

Then add a factory that creates it:

```java
package device.impl;

import device.AudioOutputDevice;
import device.DeviceFactory;
import device.api.AirPlayAPI;

public class AirPlayFactory implements DeviceFactory {
    @Override
    public AudioOutputDevice createDevice() {
        return new AirPlayAdapter(new AirPlayAPI());
    }
}
```

And connect it:

```java
app.connectDevice(new AirPlayFactory());
```

To add a playback mode, implement `PlaybackStrategy` and pass it to `app.setPlaybackStrategy()`. A mode that never ends, such as repeat-one, also needs a limit in `playAll()`, which runs until `hasNext()` returns `false`.

## ▶️ Running the Example

You need a Java Development Kit (JDK) 8 or later. From this directory:

```shell
cd src
javac -d ../bin MainClass.java
java -cp ../bin MainClass
```

With JDK 8, create the `bin` directory first if it does not exist.

The program sets up eight songs and three playlists, one of them empty. It runs the example from the problem statement, then more scenarios such as switching devices while paused and reaching the end of a playlist. This is part of the output:

```text
--- Example: single song, pause and resume ---
Connected: Bluetooth speaker
[Bluetooth] Playing: Zinda by Siddharth Mahadevan
Paused: Zinda
Resuming: Zinda
[Bluetooth] Playing: Zinda by Siddharth Mahadevan

--- Example: whole playlist in sequential mode ---
Loaded playlist: Road Trip
[Bluetooth] Playing: Kesariya by Arijit Singh
[Bluetooth] Playing: Ilahi by Mohit Chauhan
[Bluetooth] Playing: Kun Faya Kun by A. R. Rahman

--- Example: custom queue on headphones ---
Connected: Headphone
[Headphone] Playing: Zinda by Siddharth Mahadevan
[Headphone] Playing: Kesariya by Arijit Singh
[Headphone] Playing: Zinda by Siddharth Mahadevan
```

The shuffle scenario prints a different order on each run.

## ⚖️ Trade-offs

- **The managers are singletons.** This gives one shared library and one active device, but the data also stays around between tests. Passing the managers into `MusicPlayerFacade` keeps the dependency visible.
- **Each device needs its own factory.** Today a factory only calls constructors, so this is extra code in return for a `DeviceManager` that never checks device types.
- **Playback modes work on a copy of the playlist.** Editing a playlist cannot break playback, but a new song is only included after the playlist is loaded or played from the start again.
- **Changing the mode restarts the playlist.** This is simple, but a real app would continue from the current song.
- **The queue belongs to one mode.** Queued songs do not play in shuffle mode, and the client must keep a reference to `CustomQueuePlaybackStrategy` to add them. A queue outside the modes would work with all of them.
- **Sequential and shuffle share most of their code.** An abstract base class would remove the repetition, but would tie the two modes together.
- **The facade prints errors instead of throwing them.** The app keeps running, but the client cannot react to a failure in code.
- **Names are not checked for duplicates.** If two songs or playlists share a name, a search only finds the first.
