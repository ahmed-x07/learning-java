package com.learnjava.workspace.oop;

import com.learnjava.core.AbstractWorkspaceExercise;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║  WORKSPACE EXERCISE — Interfaces                        ║
 * ║  Topic: OOP  |  Difficulty: Intermediate                ║
 * ╚══════════════════════════════════════════════════════════╝
 *
 * Build a Playable interface and implement it.
 * Follow the guide: guides/07_Interfaces.md
 */
public class Ex07_Interfaces extends AbstractWorkspaceExercise {

    public static void main(String[] args) {
        new Ex07_Interfaces().solve();
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 1: Define the Playable interface
    //
    //   Abstract methods:
    //     - void play()
    //     - void pause()
    //     - void stop()
    //
    //   Default method:
    //     - default void restart() → calls stop() then play()
    // ═══════════════════════════════════════════════════════════════
    interface Playable {
        // TODO: declare play(), pause(), stop()

        // TODO: implement default restart() that calls stop() then play()
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 2: Implement MusicPlayer that implements Playable
    //
    //   Field:  String songName
    //   Constructor: MusicPlayer(String songName)
    //   play()  → set lastAction to "play"  and print "Playing music: <songName>"
    //   pause() → set lastAction to "pause" and print "Music paused"
    //   stop()  → set lastAction to "stop"  and print "Music stopped"
    //
    //   Add: String getLastAction() so we can test it
    // ═══════════════════════════════════════════════════════════════
    static class MusicPlayer /* TODO: implements Playable */ {
        // TODO: fields (songName, lastAction)

        // TODO: constructor

        // TODO: implement play, pause, stop

        // TODO: getLastAction, getSongName
    }

    // ═══════════════════════════════════════════════════════════════
    // TODO 3: Implement VideoPlayer that implements Playable
    //
    //   Field:  String videoTitle
    //   Constructor: VideoPlayer(String videoTitle)
    //   play()  → set lastAction to "play"  and print "Playing video: <videoTitle>"
    //   pause() → set lastAction to "pause" and print "Video paused"
    //   stop()  → set lastAction to "stop"  and print "Video stopped"
    //
    //   Add: String getLastAction() so we can test it
    // ═══════════════════════════════════════════════════════════════
    static class VideoPlayer /* TODO: implements Playable */ {
        // TODO: fields (videoTitle, lastAction)

        // TODO: constructor

        // TODO: implement play, pause, stop

        // TODO: getLastAction, getVideoTitle
    }

    @Override
    public void solve() {

        section("MusicPlayer — Implements Playable");

        MusicPlayer music = new MusicPlayer("Bohemian Rhapsody");
        music.play();
        assertEquals("play",  music.getLastAction(), "after play(), lastAction should be 'play'");

        music.pause();
        assertEquals("pause", music.getLastAction(), "after pause(), lastAction should be 'pause'");

        music.stop();
        assertEquals("stop",  music.getLastAction(), "after stop(), lastAction should be 'stop'");

        section("VideoPlayer — Implements Playable");

        VideoPlayer video = new VideoPlayer("Inception");
        video.play();
        assertEquals("play",  video.getLastAction(), "after play(), lastAction should be 'play'");

        video.stop();
        assertEquals("stop",  video.getLastAction(), "after stop(), lastAction should be 'stop'");

        section("Default Method — restart()");

        music.restart();
        assertEquals("play", music.getLastAction(), "restart() should call stop() then play()");

        section("Polymorphism — Playable array");

        Playable[] players = {music, video};
        for (Playable p : players) {
            p.play();
        }
        assertEquals("play", music.getLastAction(), "music.play() called via Playable reference");
        assertEquals("play", video.getLastAction(), "video.play() called via Playable reference");

        print("Both players work through the Playable interface!");
    }
}
