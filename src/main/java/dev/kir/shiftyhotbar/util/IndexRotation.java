package dev.kir.shiftyhotbar.util;

public final class IndexRotation {
    private IndexRotation() {}

    public static void rotate(int[] indices, int direction) {
        if (direction > 0) {
            for (int i = indices.length - 1; i > 0; --i) {
                int targetI = i - 1;
                int tmp = indices[i];
                indices[i] = indices[targetI];
                indices[targetI] = tmp;
            }
        } else if (direction < 0) {
            for (int i = 0; i < indices.length - 1; ++i) {
                int targetI = i + 1;
                int tmp = indices[i];
                indices[i] = indices[targetI];
                indices[targetI] = tmp;
            }
        }
    }

}
