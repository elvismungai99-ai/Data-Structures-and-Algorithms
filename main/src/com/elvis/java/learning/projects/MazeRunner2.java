package com.elvis.java.learning.projects;

import java.awt.Point;
import java.util.*;

public class MazeRunner2 {

    // The key used for loop detection (position + energy + collected pickups)
    record StateKey(Point pos, int energy, Set<Point> pickUps) {}

    // Represents a node in our search tree
    static class Step {
        Point pos;
        int energy;
        Set<Point> pickUps;
        List<Point> path;

        public Step(Point pos, int energy, Set<Point> pickUps, List<Point> path) {
            this.pos = pos;
            this.energy = energy;
            this.pickUps = new HashSet<>(pickUps);
            this.path = new ArrayList<>(path);
            this.path.add(pos);
        }
    }

    public void solve(char[][] grid, Point start, int initialEnergy, Map<Point, Point> teleports) {
        int rows = grid.length;
        int cols = grid[0].length;

        Queue<Step> queue = new LinkedList<>();
        Set<StateKey> seenStates = new HashSet<>();

        // Initialize
        queue.offer(new Step(start, initialEnergy, new HashSet<>(), new ArrayList<>()));

        while (!queue.isEmpty()) {
            Step current = queue.poll();

            //  Loop Detection
            StateKey key = new StateKey(current.pos, current.energy, current.pickUps);
            if (seenStates.contains(key)) {
                System.out.println("LOOP DETECTED at " + current.pos + " with energy " + current.energy);
                continue; // Stop this branch
            }
            seenStates.add(key);

            //  Check Terminal Conditions
            char cell = grid[current.pos.y][current.pos.x];
            if (cell == 'E') {
                System.out.println("ESCAPED! Path: " + current.path);
                return;
            }

            if (current.energy <= 0) {
                System.out.println("DEAD at " + current.pos + ": Out of energy.");
                continue;
            }

            //  Explore Neighbors
            int[] dr = {0, 0, 1, -1};//delta row
            int[] dc = {1, -1, 0, 0};//delta column

            for (int i = 0; i < 4; i++) {
                int nRow = current.pos.y + dr[i];//calculating new row index
                int nCol = current.pos.x + dc[i];//calculating new column index

                if (nRow >= 0 && nRow < rows && nCol >= 0 && nCol < cols && grid[nRow][nCol] != 'W') {//safety check next move is in the map and not hitting the wall
                    Point nextPos = new Point(nCol, nRow);//destination that algorithm is looking for
                    int nextEnergy = current.energy - 1;//tracks cost of movement by removing one energy from current state
                    Set<Point> nextPickups = new HashSet<>(current.pickUps);

                    // Handle Energy Pickups ('P')
                    if (grid[nRow][nCol] == 'P' && !nextPickups.contains(nextPos)) {
                        nextEnergy += 5; // Grant energy
                        nextPickups.add(nextPos);
                    }

                    // Handle Teleports ('T')
                    if (grid[nRow][nCol] == 'T') {
                        nextPos = teleports.getOrDefault(nextPos, nextPos);
                        // Teleporting is instant, but we still cost 1 energy to step on the entry T
                    }

                    queue.offer(new Step(nextPos, nextEnergy, nextPickups, current.path));
                }
            }
        }
        System.out.println("FAILED: No path to exit found.");
    }

    public static void main(String[] args) {
        char[][] maze = {
                {'S', '.', 'W', 'E'},
                {'.', 'P', 'W', '.'},
                {'T', '.', '.', 'T'}
        };

        Map<Point, Point> portals = new HashMap<>();
        portals.put(new Point(0, 2), new Point(3, 2)); // (x,y) mapping

        new MazeRunner2().solve(maze, new Point(0, 0), 5, portals);
    }
}
