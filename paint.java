import java.awt.Color;

class paint {

    public static void reset_barre(Color color, Integer y) {

        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.filledRectangle(45, 650, 90, 1300);
        StdDraw.setPenColor(StdDraw.BLACK);
        StdDraw.filledCircle(45, 1255, 45);
        StdDraw.setPenRadius(0.005);
        StdDraw.setPenColor(StdDraw.DARK_GRAY);
        StdDraw.circle(45, 1145, 45);
        StdDraw.setPenRadius(0.01);
        StdDraw.setPenColor(StdDraw.GRAY);
        StdDraw.filledCircle(45, 1035, 45);
        StdDraw.setPenColor(StdDraw.LIGHT_GRAY);
        StdDraw.filledCircle(45, 925, 45);
        StdDraw.setPenColor(StdDraw.BLUE);
        StdDraw.filledCircle(45, 815, 45);
        StdDraw.setPenColor(StdDraw.CYAN);
        StdDraw.filledCircle(45, 705, 45);
        StdDraw.setPenColor(StdDraw.GREEN);
        StdDraw.filledCircle(45, 595, 45);
        StdDraw.setPenColor(StdDraw.YELLOW);
        StdDraw.filledCircle(45, 485, 45);
        StdDraw.setPenColor(StdDraw.ORANGE);
        StdDraw.filledCircle(45, 375, 45);
        StdDraw.setPenColor(StdDraw.RED);
        StdDraw.filledCircle(45, 265, 45);
        StdDraw.setPenColor(StdDraw.MAGENTA);
        StdDraw.filledCircle(45, 155, 45);
        StdDraw.setPenColor(StdDraw.PINK);
        StdDraw.filledCircle(45, 45, 45);
        StdDraw.setPenColor(StdDraw.WHITE);
        StdDraw.filledRectangle(45, y, 45, 45);
        StdDraw.setPenColor(StdDraw.GRAY);
        StdDraw.circle(45, y, 45);
        StdDraw.setPenColor(color);
        StdDraw.filledCircle(45, y, 43);

    }

    public static void main(String [] args) {

        Integer r = 0;
        Integer g = 0;
        Integer b = 0;

        StdDraw.setXscale(0, 1300);
        StdDraw.setYscale(0, 1300);

        StdDraw.show();

        StdDraw.setPenRadius(0.003);
        StdDraw.setPenColor(StdDraw.BLACK);
        StdDraw.line(1205, 1180, 1265, 1180);
        StdDraw.line(1195, 1250, 1205, 1180);
        StdDraw.line(1265, 1180, 1275, 1250);
        StdDraw.rectangle(1235, 1260, 45, 10);
        StdDraw.line(1220, 1190, 1210, 1240);
        StdDraw.line(1235, 1190, 1235, 1240);
        StdDraw.line(1250, 1190, 1260, 1240);
        StdDraw.rectangle(1235, 1275, 20, 5);

        StdDraw.setPenRadius(0.01);

        StdDraw.rectangle(725, 650, 575, 650);

        StdDraw.setPenColor(StdDraw.BLACK);
        StdDraw.filledCircle(45, 1255, 45);

        StdDraw.setPenRadius(0.005);

        StdDraw.setPenColor(StdDraw.DARK_GRAY);
        StdDraw.circle(45, 1145, 45);

        StdDraw.setPenRadius(0.01);

        StdDraw.setPenColor(StdDraw.GRAY);
        StdDraw.filledCircle(45, 1035, 45);

        StdDraw.setPenColor(StdDraw.LIGHT_GRAY);
        StdDraw.filledCircle(45, 925, 45);

        StdDraw.setPenColor(StdDraw.BLUE);
        StdDraw.filledCircle(45, 815, 45);

        StdDraw.setPenColor(StdDraw.CYAN);
        StdDraw.filledCircle(45, 705, 45);

        StdDraw.setPenColor(StdDraw.GREEN);
        StdDraw.filledCircle(45, 595, 45);

        StdDraw.setPenColor(StdDraw.YELLOW);
        StdDraw.filledCircle(45, 485, 45);

        StdDraw.setPenColor(StdDraw.ORANGE);
        StdDraw.filledCircle(45, 375, 45);

        StdDraw.setPenColor(StdDraw.RED);
        StdDraw.filledCircle(45, 265, 45);

        StdDraw.setPenColor(StdDraw.MAGENTA);
        StdDraw.filledCircle(45, 155, 45);

        StdDraw.setPenColor(StdDraw.PINK);
        StdDraw.filledCircle(45, 45, 45);

        StdDraw.setPenColor(StdDraw.WHITE);

        while(true) {
            if (StdDraw.mousePressed()) {
                if (StdDraw.mouseX() < 150) {
                    if (StdDraw.mouseY() < 1300 && StdDraw.mouseY() > 1210) {

                        reset_barre(StdDraw.BLACK, 1255);

                    }
                    else if (StdDraw.mouseY() < 1190 && StdDraw.mouseY() > 1100) {

                        StdDraw.setPenColor(StdDraw.WHITE);
                        StdDraw.filledRectangle(45, 650, 90, 1300);
                        StdDraw.setPenColor(StdDraw.BLACK);
                        StdDraw.filledCircle(45, 1255, 45);

                        StdDraw.setPenRadius(0.005);

                        StdDraw.setPenColor(StdDraw.DARK_GRAY);
                        StdDraw.circle(45, 1145, 45);

                        StdDraw.setPenRadius(0.01);

                        StdDraw.setPenColor(StdDraw.GRAY);
                        StdDraw.filledCircle(45, 1035, 45);

                        StdDraw.setPenColor(StdDraw.LIGHT_GRAY);
                        StdDraw.filledCircle(45, 925, 45);

                        StdDraw.setPenColor(StdDraw.BLUE);
                        StdDraw.filledCircle(45, 815, 45);

                        StdDraw.setPenColor(StdDraw.CYAN);
                        StdDraw.filledCircle(45, 705, 45);

                        StdDraw.setPenColor(StdDraw.GREEN);
                        StdDraw.filledCircle(45, 595, 45);

                        StdDraw.setPenColor(StdDraw.YELLOW);
                        StdDraw.filledCircle(45, 485, 45);

                        StdDraw.setPenColor(StdDraw.ORANGE);
                        StdDraw.filledCircle(45, 375, 45);

                        StdDraw.setPenColor(StdDraw.RED);
                        StdDraw.filledCircle(45, 265, 45);

                        StdDraw.setPenColor(StdDraw.MAGENTA);
                        StdDraw.filledCircle(45, 155, 45);

                        StdDraw.setPenColor(StdDraw.PINK);
                        StdDraw.filledCircle(45, 45, 45);

                        StdDraw.setPenColor(StdDraw.WHITE);
                        StdDraw.filledRectangle(45, 1145, 45, 45);
                        StdDraw.setPenColor(StdDraw.GRAY);
                        StdDraw.circle(45, 1145, 45);
                        StdDraw.setPenColor(StdDraw.DARK_GRAY);
                        StdDraw.circle(45, 1145, 43);
                        StdDraw.setPenColor(StdDraw.WHITE);

                    }

                    else if (StdDraw.mouseY() < 1080 && StdDraw.mouseY() > 990) {

                        reset_barre(StdDraw.GRAY, 1035);
                        StdDraw.setPenRadius(0.005);
                        StdDraw.setPenColor(StdDraw.DARK_GRAY);
                        StdDraw.setPenRadius(0.01);
                        StdDraw.circle(45, 1035, 45);
                        StdDraw.setPenColor(StdDraw.GRAY);

                    }

                    else if (StdDraw.mouseY() < 970 && StdDraw.mouseY() > 880) {

                        reset_barre(StdDraw.LIGHT_GRAY, 925);

                    }

                    else if (StdDraw.mouseY() < 860 && StdDraw.mouseY() > 770) {

                        reset_barre(StdDraw.BLUE, 815);

                    }

                    else if (StdDraw.mouseY() < 750 && StdDraw.mouseY() > 660) {

                        reset_barre(StdDraw.CYAN, 705);

                    }

                    else if (StdDraw.mouseY() < 640 && StdDraw.mouseY() > 550) {

                        reset_barre(StdDraw.GREEN, 595);

                    }

                    else if (StdDraw.mouseY() < 530 && StdDraw.mouseY() > 440) {

                        reset_barre(StdDraw.YELLOW, 485);

                    }

                    else if (StdDraw.mouseY() < 420 && StdDraw.mouseY() > 330) {

                        reset_barre(StdDraw.ORANGE, 375);

                    }

                    else if (StdDraw.mouseY() < 310 && StdDraw.mouseY() > 220) {

                        reset_barre(StdDraw.RED, 265);

                    }

                    else if (StdDraw.mouseY() < 200 && StdDraw.mouseY() > 110) {

                        reset_barre(StdDraw.MAGENTA, 155);

                    }

                    else if (StdDraw.mouseY() < 90 && StdDraw.mouseY() > 0) {

                        reset_barre(StdDraw.PINK, 45);

                    }
                }

                else if (StdDraw.mouseX() > 150 && StdDraw.mouseX() < 1300 && StdDraw.mouseY() > 0 && StdDraw.mouseY() < 1300) {

                    if (StdDraw.mouseX() > 1205 && StdDraw.mouseX() < 1280 && StdDraw.mouseY() < 1280 && StdDraw.mouseY() > 1180) {
                    Color couleur = StdDraw.getPenColor();
                    StdDraw.setPenColor(StdDraw.WHITE);
                    StdDraw.filledRectangle(725, 650, 575, 650);
                    StdDraw.setPenColor(StdDraw.BLACK);
                    StdDraw.setPenRadius(0.01);
                    StdDraw.rectangle(725, 650, 575, 650);
                    StdDraw.setPenRadius(0.003);
                    StdDraw.line(1205, 1180, 1265, 1180);
                    StdDraw.line(1195, 1250, 1205, 1180);
                    StdDraw.line(1265, 1180, 1275, 1250);
                    StdDraw.rectangle(1235, 1260, 45, 10);
                    StdDraw.line(1220, 1190, 1210, 1240);
                    StdDraw.line(1235, 1190, 1235, 1240);
                    StdDraw.line(1250, 1190, 1260, 1240);
                    StdDraw.rectangle(1235, 1275, 20, 5);
                    StdDraw.setPenColor(couleur);
                    StdDraw.setPenRadius(0.01);
                    }

                    else {
                        StdDraw.line(StdDraw.mouseX(), StdDraw.mouseY(), StdDraw.mouseX(), StdDraw.mouseY());
                    }

                    
                }
            }
        }
        
    }
}