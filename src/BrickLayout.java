import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class BrickLayout {

    private ArrayList<Brick> bricks;
    private int[][] grid;

    public BrickLayout(String inputFile) {
        ArrayList<String> fileData = getFileData(inputFile);
        bricks = new ArrayList<Brick>();
        for (String line : fileData) {
            String[] points = line.split(",");
            int start = Integer.parseInt(points[0]);
            int end = Integer.parseInt(points[1]);
            Brick b = new Brick(start, end);
            bricks.add(b);
        }
        grid = new int[30][40];
        lastTime = System.currentTimeMillis();

    }

    int currentRow = 0;
    int currentBrickIndex = 0;
    long lastTime;



    private boolean canMoveDown(Brick b) {

        int newRow = currentRow + 1;

        if (newRow >= 30) return false;

        for (int c = b.getStart(); c <= b.getEnd(); c++) {
            if (c < 0 || c >= 40) {return false;}
            if (grid[newRow][c] == 1) {
                return false;
            }
        }

        return true;
    }

    private void lockBrick(Brick b) {

        for (int c = b.getStart(); c <= b.getEnd(); c++) {
            grid[currentRow][c] = 1;
        }

        System.out.println("LOCKED BRICK at row " + currentRow);
    }

    public Brick getCurrentBrick() {
        if (currentBrickIndex < bricks.size()) {
            return bricks.get(currentBrickIndex);
        }
        return null;
    }

    public void dropOneBrick() {
        if (currentBrickIndex >= bricks.size()) return;

        Brick b = bricks.get(currentBrickIndex);
        System.out.println("Brick " + currentBrickIndex +
                " at row " + currentRow +
                " | start=" + b.getStart() +
                " end=" + b.getEnd() +
                " | canMoveDown=" + canMoveDown(b));

        if (canMoveDown(b)) {
            currentRow++;
        }
        else { lockBrick(b);
        currentBrickIndex++;
        currentRow = 0; }
    }

    public int[][] getGrid() {
        return grid;
    }

    public int getCurrentRow() {
        return currentRow;
    }

    public void update() {
        long now = System.currentTimeMillis();
        if (now - lastTime >= 75) {
            dropOneBrick();
            lastTime = now;
        }
    }

    public  ArrayList<String> getFileData(String fileName) {
        File f = new File(fileName);
        Scanner s = null;
        try {
            s = new Scanner(f);
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found.");
            System.exit(1);
        }
        ArrayList<String> fileData = new ArrayList<String>();
        while (s.hasNextLine())
            fileData.add(s.nextLine());

        return fileData;
    }
}
