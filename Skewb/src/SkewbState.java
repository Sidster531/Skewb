import java.util.Arrays;
import java.util.Objects;

public class SkewbState {
    int[] centers;
    int[] corners;

    public SkewbState() {
        this.centers = new int[] {1, 2, 3, 4, 5, 6}; // U F R D B L
        this.corners = new int[] {1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6}; //Speffz adjacent U F R D B L
    }

    public SkewbState(int[] centers, int[] corners) {
        this.centers = centers;
        this.corners = corners;
    }

    public int getCenter(int i) {
        return this.centers[i];
    }

    public int[] getCorners() {
        return corners;
    }

    public int[] getCenters() {
        return centers;
    }

    public int getCorner(int i) {
        return this.corners[i];
    }

    public SkewbState makeMove(int i) {       // fixed center notation
        SkewbState currentState = new SkewbState(this.getCenters(), this.getCorners());
        int[] newCenters = new int[6];
        int[] newCorners = new int[24];
        switch (i) {
            case 1:                                                                    //F
                for (int j = 0; j < 6; j++) {
                    switch (j) {
                        case 0, 4, 5: newCenters[j] = currentState.getCenter(j);
                        break;
                        case 1: newCenters[j] = currentState.getCenter(j + 2);
                        break;
                        case 2, 3: newCenters[j] = currentState.getCenter(j - 1);
                        break;
                    }
                }

                for (int k = 0; k < 24; k++) {
                    switch (k) {
                        case 0, 1, 3, 4, 9, 15, 16, 17, 18, 20, 21, 23: newCorners[k] = currentState.getCorner(k);
                        break;
                        case 2: newCorners[k] = currentState.getCorner(k + 20);
                        break;
                        case 5, 6, 7: newCorners[k] = currentState.getCorner(k + 7);
                        break;
                        case 8: newCorners[k] = currentState.getCorner(k - 1);
                        break;
                        case 10, 11: newCorners[k] = currentState.getCorner(k - 5);
                        break;
                        case 12, 13: newCorners[k] = currentState.getCorner(k - 2);
                        break;
                        case 14: newCorners[k] = currentState.getCorner(k - 6);
                        break;
                        case 19: newCorners[k] = currentState.getCorner(k - 17);
                        break;
                        case 22: newCorners[k] = currentState.getCorner(k - 3);
                        break;
                    }
                }
                currentState.setCenters(newCenters);
                currentState.setCorners(newCorners);
                break;
            case 2:                                         //R
                for (int j = 0; j < 6; j++) {
                    switch (j) {
                        case 0, 1, 5: newCenters[j] = currentState.getCenter(j);
                            break;
                        case 2, 3: newCenters[j] = currentState.getCenter(j + 1);
                            break;
                        case 4: newCenters[j] = currentState.getCenter(j - 2);
                        break;
                    }
                }

                for (int k = 0; k < 24; k++) {
                    switch (k) {
                        case 0, 2, 3, 4, 5, 7, 8, 12, 17, 20, 21, 22: newCorners[k] = currentState.getCorner(k);
                            break;
                        case 1, 13, 14: newCorners[k] = currentState.getCorner(k + 5);
                        case 9, 10, 11: newCorners[k] = currentState.getCorner(k + 4);
                            break;
                        case 15: newCorners[k] = currentState.getCorner(k + 1);
                            break;
                        case 18, 19: newCorners[k] = currentState.getCorner(k - 9);
                            break;
                        case 16: newCorners[k] = currentState.getCorner(k - 5);
                            break;
                        case 23: newCorners[k] = currentState.getCorner(k - 22);
                            break;
                        case 6: newCorners[k] = currentState.getCorner(k + 17);
                            break;
                    }
                }
                currentState = new SkewbState(newCenters, newCorners);
                break;
            case 3: currentState = currentState.rotate(2);
                    currentState = currentState.makeMove(1);
                    currentState = currentState.rotate(2);  //B
                    break;
            case 4: currentState = currentState.rotate(3);
                    currentState = currentState.makeMove(1);
                    currentState = currentState.rotate(1);  //L
            break;
            case 5: for (int j = 1; j <= 2; j++) {
                currentState = currentState.makeMove(1);            //F'
            }
            break;
            case 6: for (int j = 1; j <= 2; j++) {
                currentState = currentState.makeMove(2);            //R'
            }
            break;
            case 7: for (int j = 1; j <= 2; j++) {
                currentState = currentState.makeMove(3);            //B'
            }
            break;
            case 8: for (int j = 1; j <= 2; j++) {
                currentState = currentState.makeMove(4);            //L'
            }
            break;
        }
        return currentState;
    }

    public SkewbState orientate() {
        int lowestCenter = 2;
        if (this.getCenter(3) == 2) {
            lowestCenter = 3;
        }
        SkewbState currentState = new SkewbState(this.getCenters(), this.getCorners());
        while (currentState.getCenter(1) != lowestCenter) {
            currentState = currentState.rotate(1);
        }
        return new SkewbState(currentState.getCenters(), currentState.getCorners());
    }

    public void setCenters(int[] centers) {
        this.centers = centers;
    }

    public void setCorners(int[] corners) {
        this.corners = corners;
    }

    public SkewbState rotate(int k) { // y rotation
        SkewbState currentState = new SkewbState(this.getCenters(), this.getCorners());
        int[] rotatedCenters = new int[6];
        int[] rotatedCorners = new int[24];

        for (int j = 1; j <= k; j++) {

            for (int i = 0; i < 6; i++) {//set new centers
                switch (i) {
                    case 0, 3:
                        rotatedCenters[i] = currentState.getCenter(i);
                        break;
                    case 1, 4:
                        rotatedCenters[i] = currentState.getCenter(i + 1);
                        break;
                    case 2:
                        rotatedCenters[i] = currentState.getCenter(i + 2);
                        break;
                    case 5:
                        rotatedCenters[i] = currentState.getCenter(i - 4);
                        break;
                }

            }

            for (int i = 0; i < 24; i++) {
                switch (i) {
                    case 0:
                        rotatedCorners[i] = currentState.getCorner(i + 3);
                        break;
                    case 1, 2, 3:
                        rotatedCorners[i] = currentState.getCorner(i - 1);
                        break;
                    case 4, 5, 6, 7, 16, 17, 18, 19:
                        rotatedCorners[i] = currentState.getCorner(i + 4);
                        break;
                    case 8, 9, 10, 11:
                        rotatedCorners[i] = currentState.getCorner(i + 8);
                        break;
                    case 12, 13, 14:
                        rotatedCorners[i] = currentState.getCorner(i + 1);
                        break;
                    case 15:
                        rotatedCorners[i] = currentState.getCorner(i - 3);
                        break;
                    case 20, 21, 22, 23:
                        rotatedCorners[i] = currentState.getCorner(i - 16);
                        break;
                }
            }
        }
        return new SkewbState(rotatedCenters, rotatedCorners);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SkewbState that = (SkewbState) o;
        return Objects.deepEquals(centers, that.centers) && Objects.deepEquals(corners, that.corners);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(centers), Arrays.hashCode(corners));
    }
}
