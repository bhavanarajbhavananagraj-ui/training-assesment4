package Assignement4;

    public class MazePath {
        static void findPath(int i, int j, int n, String path) {
            if (i == n - 1 && j == n - 1) {
                System.out.println(path);
                return;
            }

            if (i < n - 1) // move down
                findPath(i + 1, j, n, path + "D");

            if (j < n - 1) // move right
                findPath(i, j + 1, n, path + "R");
        }

        public static void main(String[] args) {
            int n = 3;
            findPath(0, 0, n, "");
        }
    }

