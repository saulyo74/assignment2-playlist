public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    public static void main(String[] args) {
        Artist charli = new Artist("Charli XCX", "hyperpop", 2013);
        Artist pj = new Artist("PJ Harvey", "alt rock", 1991);

        check("Artist valid fields and isActiveIn",
                charli.getName().equals("Charli XCX")
                        && charli.getGenre().equals("hyperpop")
                        && charli.getDebutYear() == 2013
                        && charli.isActiveIn(2026));

        Song track10 = new Song("Track 10", charli, 326);
        track10.play();
        check("Song play, duration and single like per play",
                track10.getPlays() == 1
                        && track10.duration().equals("5:26")
                        && track10.like()
                        && !track10.like()
                        && track10.getLikes() == 1);

        Playlist mix = new Playlist("Mix", 5);
        Song catherine = new Song("Catherine", pj, 245);
        mix.add(track10);
        mix.add(catherine);
        mix.playAll();
        check("Playlist add, totalSeconds and mostPlayed",
                mix.getCount() == 2
                        && mix.totalSeconds() == 571
                        && mix.mostPlayed() == track10);

        Artist debutEdge = new Artist("Edge", "pop", 1900);
        check("Artist debutYear lower boundary 1900",
                debutEdge.getDebutYear() == 1900 && debutEdge.isActiveIn(1900));

        Song minSong = new Song("365", charli, 1);
        check("Song seconds lower boundary 1 and zero-play likeRate",
                minSong.getSeconds() == 1
                        && minSong.duration().equals("0:01")
                        && minSong.likeRate() == 0.0);

        Playlist minCap = new Playlist("Min", 0);
        Playlist maxCap = new Playlist("Max", 500);
        check("Playlist capacity clamped to [1..100]",
                minCap.getCapacity() == 1 && maxCap.getCapacity() == 100);

        check("Playlist moveUp out-of-bounds returns false",
                !mix.moveUp(0) && !mix.moveUp(99));

        Artist badArtist = new Artist(null, " ", 2027);
        check("Artist invalid fields fall back to defaults",
                badArtist.getName().equals("Unknown artist")
                        && badArtist.getGenre().equals("other")
                        && badArtist.getDebutYear() == 0
                        && !badArtist.isActiveIn(2026));

        Song badSong = new Song(" ", null, 4000);
        check("Song invalid title/artist/seconds fall back to defaults",
                badSong.getTitle().equals("Untitled")
                        && badSong.getArtist().getName().equals("Unknown artist")
                        && badSong.getSeconds() == 0
                        && badSong.duration().equals("-:--"));

        check("Playlist rejects null, duplicate (==) and invalid remove index",
                !mix.add(null)
                        && !mix.add(track10)
                        && mix.remove(-1) == null
                        && mix.remove(10) == null);

        Song[] snapshot = mix.getSongs();
        snapshot[0] = null;
        check("Playlist getSongs() returns a copy",
                snapshot.length == mix.getCount() && mix.get(0) == track10);

        System.out.println();
        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}