public class Main {
    public static void main(String[] args) {
        Artist charli = new Artist("Charli XCX", "hyperpop", 2013);
        Artist pjHarvey = new Artist("PJ Harvey", "alt rock", 1991);

        Song track10 = new Song("Track 10", charli, 326);
        Song threeSixtyFive = new Song("365", charli, 203);
        Song catherine = new Song("Catherine", pjHarvey, 245);
        Song martinSong = new Song("Martin", pjHarvey, 195);

        Artist invalidArtist = new Artist(" ", "", 1800);
        Song invalidSong = new Song("", null, -15);

        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);
        System.out.println();

        Playlist mainRotation = new Playlist("Hyperpop & Rock", 10);
        Playlist eveningMix = new Playlist("Late Night", 5);

        mainRotation.add(track10);
        mainRotation.add(threeSixtyFive);
        mainRotation.add(catherine);
        mainRotation.add(martinSong);

        eveningMix.add(track10);
        eveningMix.add(catherine);

        for (int i = 0; i < 3; i++) {
            mainRotation.playAll();
        }
        eveningMix.playAll();

        track10.like();
        threeSixtyFive.like();
        catherine.like();

        System.out.println("=== Main Playlist Report ===");
        mainRotation.printReport();
        System.out.println();

        System.out.println("=== Secondary Playlist Report ===");
        eveningMix.printReport();
        System.out.println();

        Song fromMain = mainRotation.get(0);
        Song fromEvening = eveningMix.get(0);
        System.out.println("Shared song plays in mainRotation: " + fromMain.getPlays());
        System.out.println("Shared song plays in eveningMix: " + fromEvening.getPlays());
        System.out.println("Same plays in both playlists: " + (fromMain.getPlays() == fromEvening.getPlays()));
        System.out.println();

        boolean moved = mainRotation.moveUp(2);
        Song removed = mainRotation.remove(3);
        Song topSong = mainRotation.mostPlayed();

        System.out.println("moveUp(2) result: " + moved);
        System.out.println("Removed song: " + (removed != null ? removed.getTitle() : "null"));
        System.out.println("Most played in mainRotation: " + (topSong != null ? topSong.getTitle() : "null"));
        System.out.println();

        Song[] copy = mainRotation.getSongs();
        Song originalFirst = mainRotation.get(0);
        copy[0] = null;

        System.out.println("After mutating copy[0] = null:");
        System.out.println("copy[0]: " + copy[0]);
        System.out.println("mainRotation.get(0): " + mainRotation.get(0));
        System.out.println("Still intact: " + (mainRotation.get(0) == originalFirst));
    }
}