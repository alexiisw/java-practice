package workbook6.reference.advancedOOP;

import java.util.ArrayList;
import java.util.List;

public class Interfaces {
    public static void main(String[] args) {
        // This main method tests your code. Remove the // in front of
        // a block once the classes for that task exist.

        // Task 1
        Playable song = new Song("Bohemian Rhapsody", "Queen", 354);
        song.play();

        // Task 2
        Playable video = new Video("Java Tutorial", "1080p", 720);
        Playable podcast = new Podcast("Tech Talk", "John Doe", 42, 2400);
        video.play();
        podcast.play();

        // Task 3
        MediaPlayer player = new MediaPlayer();
        player.addToPlaylist(song);
        player.addToPlaylist(video);
        player.addToPlaylist(podcast);
        player.showPlaylist();
    }
}
// Task 1: the Playable interface and the Song class

//create Playable interface
interface Playable { // saying any class that implements Playable must have these methods
    void play();
    String getTitle();
    int getDuration();
    String display();
}
// Implement in Song class
class Song implements Playable {
    private String title;
    private String artist;
    private int duration;

    public Song(String title, String artist, int duration){
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }
    @Override
    public String getTitle() {
        return title;
    }
    @Override
    public int getDuration() {
        return duration;
    }
    @Override
    public void play() {
        System.out.println("Now playing: " + title + " by " + artist);
    }
    @Override
    public String display() {
        return title + " - " + artist;
    }
}

// Task 2: Video and Podcast

// Implement in Video class
class Video implements Playable {
    private String title;
    private String resolution;
    private int duration;

    public Video(String title, String resolution, int duration){
        this.title = title;
        this.resolution = resolution;
        this.duration = duration;
    }
    @Override
    public String getTitle() {
        return title;
    }
    @Override
    public int getDuration() {
        return duration;
    }
    @Override
    public void play() {
        System.out.println("Playing video: " + title + " (" + resolution + ") ");
    }
    @Override
    public String display() {
        return title;
    }
}

// Implement in Podcast class
class Podcast implements Playable {
    private String title;
    private String host;
    private int episodeNumber;
    private int duration;

    public Podcast(String title, String host, int episodeNumber, int duration){
        this.title = title;
        this.host = host;
        this.episodeNumber = episodeNumber;
        this.duration = duration;
    }
    @Override
    public String getTitle() {
        return title;
    }
    @Override
    public int getDuration() {
        return duration;
    }
    @Override
    public void play() {
        System.out.println("Playing podcast: " + title + " #" + episodeNumber + " hosted by " + host);
    }
    @Override
    public String display() {
        return title + " #" + episodeNumber;
    }
}
// Task 3: MediaPlayer

// Implement in MediaPlayer class
class MediaPlayer {

    private List<Playable> playlist; //playlist stores objects that implement Playable

    public MediaPlayer() { // runs when a new MediaPlayer is created
        playlist = new ArrayList<>(); // creates an empty list
    }

    public void addToPlaylist(Playable media) {
        playlist.add(media); // adds it to the list
    }

    public void showPlaylist() { //Displays everything currently in the playlist.
        System.out.println("Playlist:");

        int totalSeconds = 0; // keeps track of total playlist duration
        int number = 1; // used to number the items when displayed

        for (Playable media : playlist) { //for every Playable stored in playlist, temporarily call it media

            int minutes = media.getDuration() / 60; // will get the whole number
            int seconds = media.getDuration() % 60; // will get the remainder seconds

            System.out.printf("%d. %s (%d:%02d)%n",
                    number,
                    media.display(),
                    minutes,
                    seconds);

            totalSeconds += media.getDuration(); // total duration of entire list
            number++; // increases number after each item; used to number items when displayed
        }

        int totalMinutes = totalSeconds / 60; // will get the whole number
        int remainingSeconds = totalSeconds % 60;  // will get the remainder seconds

        System.out.printf("Total: %d:%02d%n",
                totalMinutes,
                remainingSeconds);
    }
}
