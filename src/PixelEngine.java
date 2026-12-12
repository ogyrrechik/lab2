// PIXEL ENGINE
// Shows colored pixels in the console and checks your code in PixelArt.java.
// You do not need to read or change this file.

public class PixelEngine {

    static StringBuilder canvas = new StringBuilder();
    static boolean quiet = false;
    static boolean checked = false;
    static int passed = 0;
    static int failed = 0;

    // Draws one pixel. PixelArt.px(c) calls this.
    static void pixel(char c) {
        canvas.append(c);
        if (!quiet) {
            System.out.print(colored(c));
        }
    }

    // Ends the line. PixelArt.newLine() calls this.
    static void endLine() {
        canvas.append('\n');
        if (!quiet) {
            System.out.println();
        }
    }

    // Prints the name of a level. If your code crashes, the checks still run.
    static void title(String text) {
        if (!quiet) {
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
                public void uncaughtException(Thread t, Throwable e) {
                    quiet = false;
                    System.out.println();
                    System.out.println();
                    System.out.println("Your code crashed: " + e);
                    for (StackTraceElement s : e.getStackTrace()) {
                        if (s.getClassName().equals("PixelArt")) {
                            System.out.println("Look at PixelArt.java, line " + s.getLineNumber()
                                    + ", in " + s.getMethodName() + "()");
                            break;
                        }
                    }
                    if (!checked) {
                        runChecks();
                    }
                }
            });
        }
        System.out.println();
        System.out.println(paint(text));
    }

    static String paint(String text) {
        if (!PixelArt.COLOR) {
            return text;
        }
        return "\u001B[1;38;5;220m" + text + "\u001B[0m";
    }

    // The color of each letter, as a terminal color number.
    static String colored(char c) {
        int color;
        switch (c) {
            case 'R': color = 196; break;
            case 'O': color = 208; break;
            case 'Y': color = 220; break;
            case 'G': color = 34; break;
            case 'D': color = 22; break;
            case 'B': color = 27; break;
            case 'C': color = 51; break;
            case 'N': color = 94; break;
            case 'S': color = 245; break;
            case 'K': color = 233; break;
            case 'W': color = 255; break;
            case 'P': color = 211; break;
            case '.': color = 236; break;
            default:  color = 201; break;
        }
        if (!PixelArt.COLOR) {
            return (c == '.') ? " ." : " " + c;
        }
        return "\u001B[48;5;" + color + "m  \u001B[0m";
    }

    // Checks

    static void check(String name, boolean ok, String hint) {
        if (ok) {
            passed++;
            System.out.println("  [OK]   " + name);
        } else {
            failed++;
            System.out.println("  [FAIL] " + name + "  ->  " + hint);
        }
    }

    static void start() {
        canvas = new StringBuilder();
        quiet = true;
    }

    static String stop() {
        quiet = false;
        return canvas.toString();
    }

    static String picture(String[] art) {
        start();
        PixelArt.drawPicture(art);
        return stop();
    }

    static String mirror(String[] art) {
        start();
        PixelArt.drawMirror(art);
        return stop();
    }

    static String recolor(String[] art, char oldColor, char newColor) {
        start();
        PixelArt.drawRecolor(art, oldColor, newColor);
        return stop();
    }

    static String big(String[] art) {
        start();
        PixelArt.drawBig(art);
        return stop();
    }

    static void crashed(String level, Exception e) {
        quiet = false;
        failed++;
        System.out.println("  [FAIL] " + level + " crashed: " + e);
    }

    static void runChecks() {
        checked = true;
        System.out.println();
        System.out.println(paint("CHECKS"));
        String[] small = {"RGB", "KWY"};
        try {
            check("Level 1: draws every pixel of every line",
                    picture(small).equals("RGB\nKWY\n"),
                    "two loops, row and col; newLine() after each line");
            check("Level 1: the sword, all 12 lines",
                    picture(PixelArt.SWORD).equals(String.join("\n", PixelArt.SWORD) + "\n"),
                    "use art.length and art[row].length()");
        } catch (Exception e) {
            crashed("Level 1", e);
        }
        try {
            check("Level 2: mirror", mirror(small).equals("BGR\nYWK\n"),
                    "col from art[row].length() - 1 down to 0, col--");
        } catch (Exception e) {
            crashed("Level 2", e);
        }
        try {
            check("Level 3: recolor S to C",
                    recolor(new String[] {"SSN", "W.S"}, 'S', 'C').equals("CCN\nW.C\n"),
                    "if (c == oldColor) px(newColor); else px(c);");
            check("Level 3: works with any colors, not only S and C",
                    recolor(new String[] {"RGR", "GRG"}, 'R', 'Y').equals("YGY\nGYG\n"),
                    "use the parameters oldColor and newColor, not 'S' and 'C'");
        } catch (Exception e) {
            crashed("Level 3", e);
        }
        try {
            check("Level 4: two times bigger",
                    big(new String[] {"RG", "B."}).equals("RRGG\nRRGG\nBB..\nBB..\n"),
                    "px(c) two times, and the pixel loop with newLine() two times");
        } catch (Exception e) {
            crashed("Level 4", e);
        }
        boolean drawn = false;
        for (String line : PixelArt.MY_ART) {
            if (line.replace(".", "").length() > 0) {
                drawn = true;
            }
        }
        check("Level 5: your own picture is not empty", drawn, "change the letters in MY_ART");
        System.out.println();
        System.out.println(passed + " passed, " + failed + " failed");
    }
}
