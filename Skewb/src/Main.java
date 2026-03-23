import java.util.ArrayList;

public class Main {
    public static ArrayList<SkewbState> uniqueSkewbStates = new ArrayList<>();

    public static void main(String[] args) {

        SkewbState skewbState = new SkewbState();
        addSkewbState(skewbState);
        compilePermutations(skewbState, 1, 11, 0);
        System.out.println("DONE");
    }

    private static void compilePermutations(SkewbState skewbState, int currentDepth, int finalDepth, int lastMove) {
        SkewbState currentState = skewbState;
        for (int i = 0; i < 8; i++) {
            if (currentDepth < finalDepth) {
                compilePermutations(currentState, currentDepth + 1, finalDepth, i);
            }
            if (lastMove == 0 || ((Math.abs(lastMove - i) != 4 && lastMove != i))) {
                currentState = currentState.makeMove(i + 1);
                SkewbState orientatedState = currentState.orientate();
                    if (!uniqueSkewbStates.contains(orientatedState)) {
                        addSkewbState(orientatedState);
                    }
            }
        }
    }

    public static void addSkewbState(SkewbState skewbState) {
        uniqueSkewbStates.add(skewbState);
        System.out.println(uniqueSkewbStates.size());
    }
}
