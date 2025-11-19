package org.example;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

public class App {

    // CSS directions
    public static final int[][] DIRS = new int[][] {
            { -1, 0 },
            { 0, 1 },
            { 1, 0 },
            { 0, -1 }
    };

    public static void main(String[] args) throws InterruptedException {
        char[][] puzzle = new char[][] {
                { '#', 'E', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#',
                        '#', '#', '#', '#', '#', '#', '#', '#', '#', '#' },
                { '#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', ' ', ' ', ' ',
                        ' ', ' ', ' ', ' ', '#', ' ', ' ', ' ', ' ', '#' },
                { '#', ' ', '#', '#', '#', '#', '#', ' ', '#', ' ', '#', '#', '#', '#', '#', ' ', '#', ' ', '#', '#',
                        '#', '#', '#', ' ', '#', ' ', '#', '#', ' ', '#' },
                { '#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ',
                        ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#' },
                { '#', '#', '#', '#', '#', '#', '#', '#', '#', ' ', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#',
                        '#', '#', '#', '#', '#', ' ', '#', '#', '#', '#' },
                { '#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ',
                        ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#' },
                { '#', ' ', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#',
                        '#', '#', '#', '#', '#', '#', '#', '#', ' ', '#' },
                { '#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ',
                        ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#' },
                { '#', '#', '#', '#', '#', '#', '#', '#', '#', ' ', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#',
                        '#', '#', '#', '#', '#', ' ', '#', '#', '#', '#' },
                { '#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ',
                        ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#' },
                { '#', ' ', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#',
                        '#', '#', '#', '#', '#', '#', '#', '#', ' ', '#' },
                { '#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ',
                        ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#' },
                { '#', '#', '#', '#', '#', '#', '#', '#', '#', ' ', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#',
                        '#', '#', '#', '#', '#', ' ', '#', '#', '#', '#' },
                { '#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ',
                        ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#' },
                { '#', ' ', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#',
                        '#', '#', '#', '#', '#', '#', '#', '#', ' ', '#' },
                { '#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ',
                        ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#' },
                { '#', '#', '#', '#', '#', '#', '#', '#', '#', ' ', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#',
                        '#', '#', '#', '#', '#', ' ', '#', '#', '#', '#' },
                { '#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ',
                        ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#' },
                { '#', ' ', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#',
                        '#', '#', '#', '#', '#', '#', '#', '#', ' ', '#' },
                { '#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ',
                        ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#' },
                { '#', '#', '#', '#', '#', '#', '#', '#', '#', ' ', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#',
                        '#', '#', '#', '#', '#', ' ', '#', '#', '#', '#' },
                { '#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ',
                        ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#' },
                { '#', 'S', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#',
                        '#', '#', '#', '#', '#', '#', '#', '#', '#', '#' }
        };

        fintTheExitPath(puzzle, '#', new Point(22, 1), new Point(0, 1));
    }

    public static List<Point> fintTheExitPath(char[][] puzzle, char wall, Point start, Point end)
            throws InterruptedException {
        boolean[][] seen = new boolean[puzzle.length][puzzle[0].length];
        ArrayDeque<Point> path = new ArrayDeque<>();

        clearScreen();
        System.out.println("Finding path from S to E...\n");
        visualize(puzzle, seen, path, start, end, null);

        if (walk(puzzle, wall, start, end, seen, path)) {
            clearScreen();
            System.out.println("Path found!\n");
            visualize(puzzle, seen, path, start, end, null);
            return new ArrayList<>(path);
        }

        clearScreen();
        System.out.println("No path found!\n");
        return new ArrayList<>();
    }

    public static boolean walk(char[][] puzzle,
            char wall,
            Point curr,
            Point end,
            boolean[][] seen,
            ArrayDeque<Point> path) throws InterruptedException {

        if (curr.x() < 0 || curr.x() >= puzzle.length ||
                curr.y() < 0 || curr.y() >= puzzle[0].length) {
            return false;
        }

        if (puzzle[curr.x()][curr.y()] == wall) {
            return false;
        }

        if (seen[curr.x()][curr.y()]) {
            return false;
        }

        if (curr.x() == end.x() && curr.y() == end.y()) {
            path.push(end);
            clearScreen();
            System.out.println("Path found!\n");
            visualize(puzzle, seen, path, null, end, null);
            return true;
        }

        seen[curr.x()][curr.y()] = true;
        path.push(curr);

        clearScreen();
        System.out.println("Exploring...\n");
        visualize(puzzle, seen, path, curr, end, null);
        Thread.sleep(100);

        for (int i = 0; i < DIRS.length; i++) {
            int[] currentDir = DIRS[i];

            int x = currentDir[0];

            int y = currentDir[1];

            if (walk(puzzle, wall, new Point(curr.x() + x, curr.y() + y), end, seen, path)) {
                return true;
            }
        }

        path.pop();
        return false;

    }

    private static void visualize(char[][] puzzle, boolean[][] seen, ArrayDeque<Point> path,
            Point current, Point end, Point start) {
        for (int i = 0; i < puzzle.length; i++) {
            for (int j = 0; j < puzzle[0].length; j++) {
                Point p = new Point(i, j);
                if (current != null && p.x() == current.x() && p.y() == current.y()) {
                    System.out.print("● ");
                } else if (end != null && p.x() == end.x() && p.y() == end.y()) {
                    System.out.print("E ");
                } else if (puzzle[i][j] == 'S') {
                    System.out.print("S ");
                } else if (path.contains(p)) {
                    System.out.print("· ");
                } else if (seen[i][j]) {
                    System.out.print("x ");
                } else if (puzzle[i][j] == '#') {
                    System.out.print("# ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    private static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}