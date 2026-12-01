package Test_2.Task_1;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.StringTokenizer;

public class Song {
    private String genre;
    private String name;
    private int size;

    public Song() {
    }

    public Song(String genre, String name, int size) {
        this.genre = genre;
        this.name = name;
        this.size = size;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    @Override
    public String toString() {
        return genre + " | " + name + " | " + size;
    }

    public void writeRAFSong(RandomAccessFile raf, int nameLength) throws IOException {
        raf.writeUTF(genre);
        writeName(raf, nameLength);
        raf.writeInt(size);
    }

    private void writeName(RandomAccessFile raf, int nameLength) throws IOException {
        char c;
        for (int i = 0; i < nameLength; i++) {
            c = i < name.length() ? name.charAt(i) : 0;
            raf.writeChar(c);
        }
    }

    public void fromLine(String line, String regex) {
        StringTokenizer st = new StringTokenizer(line, regex);
        if (st.countTokens() != 2) {
            this.genre = st.nextToken();
            this.name = st.nextToken();
            this.size = Integer.parseInt(st.nextToken());
        }
    }

    public void readRAFSong(RandomAccessFile raf, int nameLength) throws IOException {
        this.genre = raf.readUTF();
        this.name = readName(raf, nameLength);
        this.size = raf.readInt();
    }

    private String readName(RandomAccessFile raf, int nameLength) throws IOException {
        String name = "";
        char c;
        for (int i = 0; i < nameLength; i++) {
            c = raf.readChar();
            if (c != 0) name += c;
        }

        return name;
    }
}
