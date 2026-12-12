// PIXEL ART
// Week 1 practice: arrays, loops, if.
//
// The project has two files:
//   PixelArt.java     you write your code here
//   PixelEngine.java  shows the colors and checks your code, you do not need to open it
//
// Your steps:
//   1. Run this file: right-click it, Run 'PixelArt.main()'. You see empty levels and the checks.
//   2. Write LEVEL 1 and run again. The sword appears.
//   3. Do LEVEL 2, 3, 4 the same way. Every level is LEVEL 1 with one small change.
//   4. LEVEL 5: draw your own picture in MY_ART.
//   Goal: 7 passed, 0 failed.
//
// A picture is an array of Strings. In every level:
//   art[row]               is one line of the picture
//   art[row].charAt(col)   is one pixel in that line
//   art.length             is the number of lines
//   art[row].length()      is the number of pixels in the line
//
// Two methods are ready for you:
//   px(c)       draws one pixel of color c
//   newLine()   ends the line
//
// Colors: every letter is one color.
//   R red     O orange   Y yellow   G green   D dark green   B blue
//   C cyan    N brown    S gray     K black   W white        P pink    . empty

public class PixelArt {

    // Set this to false if you see strange symbols instead of colors.
    static final boolean COLOR = true;

    // main calls your methods one by one, from level 1 to level 5. You do not need to change it.
    public static void main(String[] args) {
        PixelEngine.title("LEVEL 1   drawPicture(SWORD)");
        drawPicture(SWORD);

        PixelEngine.title("LEVEL 2   drawMirror(SWORD)");
        drawMirror(SWORD);

        PixelEngine.title("LEVEL 3   drawRecolor(SWORD, 'S', 'C')   the iron sword becomes a diamond sword");
        drawRecolor(SWORD, 'S', 'C');

        PixelEngine.title("LEVEL 4   drawBig(HEART)");
        drawBig(HEART);

        PixelEngine.title("LEVEL 5   drawPicture(MY_ART)");
        drawPicture(MY_ART);

        PixelEngine.runChecks();
    }


    // LEVEL 1: drawPicture
    // Draws the picture exactly as it is in the array.
    // How:
    //   a loop over the lines:   row from 0 to art.length - 1
    //     a loop over the pixels:  col from 0 to art[row].length() - 1
    //       px(art[row].charAt(col));
    //     after the pixel loop:    newLine();
    static void drawPicture(String[] art) {
        for (int row = 0; row < art.length; row++) {
            for (int col = 0; col < art[row].length(); col++) {
                px(art[row].charAt(col));
            }
            newLine();
        }
    }


    // LEVEL 2: drawMirror
    // Draws the picture flipped left to right, like in a mirror.
    // How: copy LEVEL 1 and change only the pixel loop. It goes backwards:
    //   col from art[row].length() - 1 down to 0, and col-- instead of col++
    static void drawMirror(String[] art) {
        for (int row = 0; row < art.length; row++) {
            for (int col = art[row].length() - 1; col >= 0; col--) {
                px(art[row].charAt(col));
            }
            newLine();
        }
    }


    // LEVEL 3: drawRecolor
    // Draws the picture, but every pixel of color oldColor is drawn as newColor.
    // drawRecolor(SWORD, 'S', 'C') turns the gray blade cyan: a diamond sword.
    // How: copy LEVEL 1. Inside the pixel loop:
    //   char c = art[row].charAt(col);
    //   if c == oldColor, draw newColor, otherwise draw c
    static void drawRecolor(String[] art, char oldColor, char newColor) {
        for (int row = 0; row < art.length; row++) {
            for (int col = 0; col < art[row].length(); col++) {
                char c = art[row].charAt(col);
                if (c == oldColor) {
                    px(newColor);
                } else {
                    px(c);
                }
            }
            newLine();
        }
    }


    // LEVEL 4: drawBig
    // Draws the picture two times bigger: every pixel 2 wide, every line 2 high.
    // How: copy LEVEL 1 and make two changes:
    //   1. draw every pixel two times:  px(c); px(c);
    //   2. draw every line two times: put the pixel loop and newLine()
    //      inside one more loop that repeats 2 times
    static void drawBig(String[] art) {
        for (int row = 0; row < art.length; row++) {
            for (int times = 0; times < 2; times++) {
                for (int col = 0; col < art[row].length(); col++) {
                    char c = art[row].charAt(col);
                    px(c);
                    px(c);
                }
                newLine();
            }
        }
    }


    // LEVEL 5: your own picture
    static final String[] MY_ART = {
            "....RRRR....",
            "...RWRRWR...",
            "..RRRRRRRR..",
            "..RWRRRRWR..",
            "..RRRRRRRR..",
            ".....WW.....",
            ".....WW.....",
            "....WWWW....",
    };


    // The pictures for the levels.
    static final String[] SWORD = {
        "..........SS",
        ".........SWS",
        "........SWS.",
        ".......SWS..",
        "......SWS...",
        "..Y..SWS....",
        "...YSWS.....",
        "....YS......",
        "...N.Y......",
        "..N...Y.....",
        ".N..........",
        "Y...........",
    };

    static final String[] HEART = {
        ".RR...RR.",
        "RWRR.RRRR",
        "RRRRRRRRR",
        "RRRRRRRRR",
        ".RRRRRRR.",
        "..RRRRR..",
        "...RRR...",
        "....R....",
    };


    // Ready for you, do not change.
    static void px(char c) {
        PixelEngine.pixel(c);
    }

    static void newLine() {
        PixelEngine.endLine();
    }
}
