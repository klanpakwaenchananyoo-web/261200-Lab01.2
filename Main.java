public class Main {
    public static void main(String[] args) {
        Turtle t = new Turtle();
        t.speed(0.01);

        t.penColor("yellow");
        t.width(3);
        int moonRadius = 85;
        int moonCenterY = 55;
        int moonSteps = 72;
        double moonStepLength = 2 * Math.PI * moonRadius / moonSteps;
        double moonAngle = 360.0 / moonSteps;
        t.up();
        t.setPosition(0, moonCenterY + moonRadius);
        t.down();
        for (int step = 0; step < moonSteps; step++) {
            t.forward(moonStepLength);
            t.right(moonAngle);
        }
        t.up();

        t.penColor("cyan");
        t.width(2);
        int[] sparkleX = {-160, -85, 85, 155};
        int[] sparkleY = {90, 130, 135, 100};
        for (int i = 0; i < sparkleX.length; i++) {
            t.up();
            t.setPosition(sparkleX[i], sparkleY[i]);
            t.down();
            for (int point = 0; point < 5; point++) {
                t.forward(7);
                t.right(144);
            }
            t.up();
        }

        t.penColor("blue");
        for (int sideSign = -1; sideSign <= 1; sideSign += 2) {
            int chediCenterX = 140 * sideSign;
            double tierBaseY = -30;
            for (int tier = 0; tier < 3; tier++) {
                double tierSide = 30 - 6 * tier;        // ชั้นบนเล็กลงเรื่อย ๆ
                t.up();
                t.setPosition((int) (chediCenterX - tierSide / 2), (int) tierBaseY);
                t.down();
                t.right(300);                           // หันขึ้นทางขวา 60 องศา
                for (int side = 0; side < 3; side++) {
                    t.forward(tierSide);
                    t.right(120);
                }
                t.right(60);
                tierBaseY += tierSide * Math.sqrt(3) / 2;
            }

            t.up();
            t.setPosition(chediCenterX, (int) tierBaseY);
            t.down();
            t.right(270);
            t.forward(12);
            t.right(90);
            t.up();
        }

        t.penColor("orange");
        t.width(2);
        int lanternSize = 18;
        int[] lanternX = {-145, -110, 105, 145};
        int[] lanternY = {115, 70, 120, 65};
        for (int i = 0; i < lanternX.length; i++) {

            t.up();
            t.setPosition(lanternX[i], lanternY[i]);
            t.down();
            for (int side = 0; side < 4; side++) {
                t.forward(lanternSize);
                t.right(90);
            }

            t.right(300);
            for (int side = 0; side < 3; side++) {
                t.forward(lanternSize);
                t.right(120);
            }
            t.right(60);
            t.up();
        }

        int waveRows = 3;
        int wavesPerRow = 10;
        double waveWidth = 34.4;
        for (int row = 0; row < waveRows; row++) {
            if (row % 2 == 0) {
                t.penColor("blue");
            } else {
                t.penColor("cyan");
            }
            for (int wave = 0; wave < wavesPerRow; wave++) {
                t.up();
                t.setPosition((int) (-172 + 17 * row + wave * waveWidth), -100 - 18 * row);
                t.down();
                t.right(270);
                for (int step = 0; step < 18; step++) {
                    t.forward(3);
                    t.right(10);
                }
                t.right(270);
                t.up();
            }
        }

        int[] lotusX = {-115, 115, 0};
        int[] lotusY = {-70, -70, -45};
        double[] lotusScale = {0.5, 0.5, 1.0};

        for (int lotus = 0; lotus < lotusX.length; lotus++) {
            int centerX = lotusX[lotus];
            int centerY = lotusY[lotus];
            double scale = lotusScale[lotus];

            t.penColor("blue");
            t.up();
            t.setPosition((int) (centerX - 45 * scale), centerY);
            t.down();
            for (int side = 0; side < 2; side++) {
                t.forward(90 * scale);
                t.right(90);
                t.forward(12 * scale);
                t.right(90);
            }
            t.up();

            for (int layer = 0; layer < 2; layer++) {
                if (layer == 0) {
                    t.penColor("magenta");
                } else {
                    t.penColor("pink");
                }
                double petalSide = (30 - 10 * layer) * scale;
                int petalCount = 9 - 4 * layer;
                int firstDirection = 190 + 40 * layer;
                for (int petal = 0; petal < petalCount; petal++) {
                    int turnToPetal = firstDirection + 20 * petal - 30;
                    t.up();
                    t.setPosition(centerX, centerY);
                    t.down();
                    t.right(turnToPetal);
                    for (int side = 0; side < 2; side++) {
                        t.forward(petalSide);
                        t.right(60);
                        t.forward(petalSide);
                        t.right(120);
                    }
                    t.right(360 - turnToPetal);
                    t.up();
                }
            }
            double candleWidth = 8 * scale;
            double candleHeight = 35 * scale;
            int candleLeftX = (int) (centerX - candleWidth / 2);
            int candleTopY = (int) (centerY + candleHeight);
            t.penColor("blue");
            t.up();
            t.setPosition(candleLeftX, candleTopY);
            t.down();
            for (int side = 0; side < 2; side++) {
                t.forward(candleWidth);
                t.right(90);
                t.forward(candleHeight);
                t.right(90);
            }
            t.up();

            t.penColor("orange");
            t.setPosition(candleLeftX, candleTopY);
            t.down();
            t.right(300);
            for (int side = 0; side < 3; side++) {
                t.forward(candleWidth);
                t.right(120);
            }
            t.right(60);
            t.up();
        }
    }
}
