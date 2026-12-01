package Test_2.Task_1;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class SongProcess {
    private static final int NAME_LENGTH = 25;
    private static final int HEADER_SIZE = 4;
    private static final int RECORD_SIZE = 1 + 1 + NAME_LENGTH * 2 + 4;

    public static void addSong(String path, Song song) throws IOException {
        if (song == null) return;

        try (RandomAccessFile raf = new RandomAccessFile(path, "rw")) {
            int totalSong = 0;

            if (raf.length() > 0) totalSong = raf.readInt(); //Read header
            if (findByName(raf, totalSong, song.getName()) >= 0) return; //Song name must be unique

            raf.seek(0);
            raf.writeInt(totalSong);

            raf.seek(8 + (long) totalSong);
            song.writeRAFSong(raf, NAME_LENGTH);
        }
    }

    public static boolean delete(String path, String name) {
        if (name == null) return false;

        File file = new File(path);
        if (!file.exists()) return false;

        try (RandomAccessFile raf = new RandomAccessFile(path, "rw")) {
            if (raf.length() < HEADER_SIZE) return false;

            int index = findByName(raf, raf.readInt(), name);
            if (index < 0) return false;

            raf.seek(getPosition(index));
            raf.writeBoolean(true); //Only mark, no remove data
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public List<Song> list(String path) throws IOException {
        List<Song> songs = new ArrayList<>();

        File file = new File(path);
        if (!file.exists() || file.length() < HEADER_SIZE) return songs;

        try (RandomAccessFile raf = new RandomAccessFile(path, "r")) {
            int totalSong = raf.readInt();

            for (int i = 0; i < totalSong; i++) {
                boolean deleted = raf.readBoolean(); //Check songs that marked as 'deleted'

                Song song = new Song();
                song.readRAFSong(raf, NAME_LENGTH);

                if (!deleted) songs.add(song); //Add song into the list unless it was marked as 'deleted'
            }
        }

        return songs;
    }

    public Song get(String path, int index) throws IOException {
        if (index < 0) return null;

        File file = new File(path);
        if (!file.exists()) return null;

        try (RandomAccessFile raf = new RandomAccessFile(path, "r")) {
            int totalSong = raf.readInt();

            if (index < totalSong) {
                raf.seek(getPosition(index));
                if (raf.readBoolean()) return null;
                Song song = new Song();
                song.readRAFSong(raf, NAME_LENGTH);
                return song;
            }
        }

        return null;
    }

    public static boolean update(String path, int index, Song newSong) {
        if (index < 0) return false;

        File file = new File(path);
        if (!file.exists()) return false;

        try (RandomAccessFile raf = new RandomAccessFile(path, "rw")) {
            if (raf.length() < HEADER_SIZE) return false;

            int totalSong = raf.readInt();
            if (index >= totalSong) return false;

            raf.seek(getPosition(index));
            if (raf.readBoolean()) return false;

            int found = findByName(raf, totalSong, newSong.getName());
            if (found >= 0 && found != index) return false;

            raf.seek(getPosition(index) + 1);
            newSong.writeRAFSong(raf, NAME_LENGTH);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    private static long getPosition(int index) {
        return HEADER_SIZE + (long) index * RECORD_SIZE;
    }

    private static int findByName(RandomAccessFile raf, int totalSong, String name) throws IOException {
        for (int i = 0; i < totalSong; i++) {
            raf.seek(getPosition(i));
            if (raf.readBoolean()) continue;

            Song song = new Song();
            song.readRAFSong(raf, NAME_LENGTH);
            if (song.getName().equalsIgnoreCase(name)) return i;
        }
        return -1;
    }

    static void main(String[] args) throws IOException {
        String path = "D:\\Network Programming\\Revision\\PlayList.data";

        Song song1 = new Song("POP", "Smooth Criminal", 10);
        Song song2 = new Song("RAP", "Sound of da police", 8);
        Song song3 = new Song("RAP", "Bandit", 6);
        Song song4 = new Song("JERSEY CLUB", "Serve", 5);

        SongProcess process = new SongProcess();

        //Add songs into PlayList.data
        /*addSong(path, song1);
        addSong(path, song2);
        addSong(path, song3);
        addSong(path, song4);*/

        //Delete 'Bandit'
        /*boolean deleted = process.delete(path, song3.getName());
        System.out.println(deleted);*/

        //Load songs from PlayList.data
        /*List<Song> songs = process.list(path);
        for (Song song : songs) {
            System.out.println(song);
        }*/

        //Get 'Sound of da police'
        /*Song song = process.get(path, 1);
        System.out.println(song);*/

        //Update song #4
        Song newSong = new Song("METAL", "One", 4);
        boolean updated = update(path, 3, newSong);
        System.out.println(updated);
    }
}
