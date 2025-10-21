import java.util.Random;

public class App {

    static final int ELEPHANT_WIDTH = 20;
    static final int ELEPHANT_HEIGHT = 9;
    static final Random rand = new Random();
    static int spaces = 0;

    public static void main(String[] args) throws Exception {

        char[][] Elephant = getElephant();

        while (true) {

            for (int y = 0; y < ELEPHANT_HEIGHT; y++) {
                System.out.println();
               
                if (spaces > 120) {
                    spaces = 0;

                }

                for (int x = 0; x < spaces; x++) {
                    System.out.print(" ");

                }

                for (int x = 0; x < ELEPHANT_WIDTH; x++) {
                    System.out.print(Elephant[y][x]);

                }

            }
              spaces++;
              Thread.sleep(100);
        }
    }

    static char[][] getElephant() {
        char[][] img = new char[ELEPHANT_HEIGHT][ELEPHANT_WIDTH];
        // fill with empty space
        for (int y = 0; y < ELEPHANT_HEIGHT; y++) {
            for (int x = 0; x < ELEPHANT_WIDTH; x++) {
                img[y][x] = ' ';
            }
        }
        // then fill individual characters
        img[0][14] = '_';
        img[1][5] = '(';
        img[1][6] = ')';
        img[1][13] = '|';
        img[1][14] = '~';
        img[1][15] = '|';
        img[2][4] = '/';
        img[2][5] = '|';
        img[2][6] = '|';
        img[2][7] = '\\';
        img[2][13] = '|';
        img[2][14] = '~';
        img[2][15] = '|';
        img[2][10] = '_';
        img[2][11] = '_';
        img[3][5] = '/';
        img[3][6] = '\\';
        img[3][9] = '/';
        img[3][12] = '\\';
        img[3][13] = '~';
        img[3][14] = '~';
        img[3][15] = '~';
        img[3][16] = '\\';
        img[2][17] = '_';
        img[2][18] = '_';
        img[3][19] = '\\';
        img[4][3] = ',';
        img[4][4] = '-';
        img[4][5] = '-';
        img[4][6] = '-';
        img[4][7] = '-';
        img[4][8] = '(';
        img[4][13] = '-';
        img[4][15] = '-';
        img[4][19] = ')';
        img[5][2] = '/';
        img[5][18] = '/';
        img[6][1] = '/';
        img[6][3] = '|';
        img[6][12] = '(';
        img[6][13] = '\\';
        img[6][16] = '|';
        img[6][17] = '(';
        img[7][0] = '^';
        img[7][3] = '\\';
        img[7][0] = '^';
        img[7][7] = '/';
        img[7][8] = '_';
        img[7][9] = '_';
        img[7][10] = '\\';
        img[7][13] = '/';
        img[7][14] = '\\';
        img[7][16] = '|';
        img[8][4] = '|';
        img[8][5] = '_';
        img[8][6] = '_';
        img[8][7] = '|';
        img[8][10] = '|';
        img[8][11] = '_';
        img[8][12] = '_';
        img[8][13] = '|';
        img[8][14] = '-';
        img[8][15] = '"';

        return img;
    }
}
