package com.harbersie.test;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Random;

/**
 * 貪吃蛇小遊戲，使用 Java Swing 製作。
 * 操作方式：方向鍵或 WASD 移動，空白鍵暫停／繼續，R 或 Enter 重新開始。
 */
public class  SnakeGame extends JFrame {

    public SnakeGame() {
        setTitle("貪吃蛇 Snake");
        setContentPane(new GamePanel());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SnakeGame().setVisible(true));
    }

    /**
     * 遊戲面板：負責鍵盤輸入、遊戲邏輯和畫面的繪製。
     */
    private static class GamePanel extends JPanel {

        private static final int TILE = 24;         // 每一格的大小（像素）
        private static final int COLS = 25;         // 橫向格子數
        private static final int ROWS = 20;         // 縱向格子數
        private static final int HUD = 44;          // 上方計分條高度
        private static final int BASE_DELAY = 130;  // 初始移動間隔（毫秒）
        private static final int MIN_DELAY = 60;    // 最快移動間隔

        private final Random random = new Random();
        private final ArrayList<Point> snake = new ArrayList<>();
        private final Timer timer;

        private Point food;
        private int dirX = 1, dirY = 0;             // 現在實際移動的方向
        private int nextX = 1, nextY = 0;           // 玩家按下、下一步要轉的方向
        private int score;
        private int best;
        private boolean gameOver;
        private boolean paused;

        GamePanel() {
            setPreferredSize(new Dimension(COLS * TILE, ROWS * TILE + HUD));
            setBackground(new Color(0x10, 0x18, 0x22));
            installKeys();

            timer = new Timer(BASE_DELAY, this::tick);
            reset();
            timer.start();
        }

        // ------------------------------------------------------------------
        // 鍵盤操作
        // ------------------------------------------------------------------

        private void installKeys() {
            turn(KeyEvent.VK_LEFT, -1, 0);
            turn(KeyEvent.VK_RIGHT, 1, 0);
            turn(KeyEvent.VK_UP, 0, -1);
            turn(KeyEvent.VK_DOWN, 0, 1);
            turn(KeyEvent.VK_A, -1, 0);
            turn(KeyEvent.VK_D, 1, 0);
            turn(KeyEvent.VK_W, 0, -1);
            turn(KeyEvent.VK_S, 0, 1);

            action(KeyEvent.VK_SPACE, "togglePause", this::togglePause);
            action(KeyEvent.VK_R, "restart", this::reset);
            action(KeyEvent.VK_ENTER, "restart", this::reset);
        }

        /** 把某個按鍵綁定成「轉向」 */
        private void turn(int keyCode, int dx, int dy) {
            String name = "turn_" + keyCode;
            getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(keyCode, 0), name);
            getActionMap().put(name, new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (gameOver) {
                        return;
                    }
                    // 蛇不能 180 度直接回頭，碰到就忽略
                    if (dx == -nextX && dy == -nextY) {
                        return;
                    }
                    nextX = dx;
                    nextY = dy;
                    paused = false;     // 按方向鍵也可以讓遊戲繼續
                }
            });
        }

        /** 把某個按鍵綁定成一個動作（暫停、重新開始） */
        private void action(int keyCode, String name, Runnable task) {
            getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(keyCode, 0), name);
            getActionMap().put(name, new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    task.run();
                }
            });
        }

        // ------------------------------------------------------------------
        // 遊戲邏輯
        // ------------------------------------------------------------------

        /** 重新開始一局 */
        private void reset() {
            snake.clear();
            int cx = COLS / 2;
            int cy = ROWS / 2;
            // 蛇頭放在中間，身體向左延伸
            for (int i = 0; i < 4; i++) {
                snake.add(new Point(cx - i, cy));
            }

            dirX = 1;
            dirY = 0;
            nextX = 1;
            nextY = 0;
            score = 0;
            gameOver = false;
            paused = false;
            timer.setDelay(BASE_DELAY);
            spawnFood();
            repaint();
        }

        /** 計時器每跳一次，蛇就往前走一格 */
        private void tick(ActionEvent e) {
            if (gameOver || paused) {
                return;
            }

            // 套用玩家按下的方向（保險起見再擋一次反向）
            if (!(nextX == -dirX && nextY == -dirY)) {
                dirX = nextX;
                dirY = nextY;
            }

            Point head = new Point(snake.get(0).x + dirX, snake.get(0).y + dirY);
            boolean eating = food != null && head.equals(food);

            // 撞牆
            if (head.x < 0 || head.x >= COLS || head.y < 0 || head.y >= ROWS) {
                endGame();
                return;
            }

            // 撞到自己的身體；不吃食物時尾巴會往前讓位，所以最後一節不算
            int limit = eating ? snake.size() : snake.size() - 1;
            for (int i = 0; i < limit; i++) {
                if (snake.get(i).equals(head)) {
                    endGame();
                    return;
                }
            }

            snake.add(0, head);
            if (eating) {
                score++;
                best = Math.max(best, score);
                // 每吃到一個食物就加快一點點
                timer.setDelay(Math.max(MIN_DELAY, BASE_DELAY - score * 4));
                spawnFood();
            } else {
                snake.remove(snake.size() - 1);
            }
            repaint();
        }

        private void togglePause() {
            if (gameOver) {
                return;
            }
            paused = !paused;
            repaint();
        }

        private void endGame() {
            gameOver = true;
            repaint();
        }

        /** 在所有空格中隨機挑一格放食物 */
        private void spawnFood() {
            ArrayList<Point> free = new ArrayList<>();
            for (int y = 0; y < ROWS; y++) {
                for (int x = 0; x < COLS; x++) {
                    Point p = new Point(x, y);
                    if (!snake.contains(p)) {
                        free.add(p);
                    }
                }
            }
            food = free.isEmpty() ? null : free.get(random.nextInt(free.size()));
        }

        // ------------------------------------------------------------------
        // 畫面繪製
        // ------------------------------------------------------------------

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            drawBoard(g2);
            drawFood(g2);
            drawSnake(g2);
            drawHud(g2);
            drawOverlay(g2);

            g2.dispose();
        }

        private void drawBoard(Graphics2D g2) {
            int w = COLS * TILE;
            int h = ROWS * TILE;

            g2.setColor(new Color(0x0d, 0x14, 0x1c));
            g2.fillRect(0, HUD, w, h);

            // 淡淡的格線，方便判斷距離
            g2.setColor(new Color(0x16, 0x1f, 0x2a));
            for (int x = 1; x < COLS; x++) {
                g2.drawLine(x * TILE, HUD, x * TILE, HUD + h);
            }
            for (int y = 1; y < ROWS; y++) {
                g2.drawLine(0, HUD + y * TILE, w, HUD + y * TILE);
            }
        }

        private void drawSnake(Graphics2D g2) {
            Color headColor = new Color(0x4a, 0xde, 0x80);
            Color tailColor = new Color(0x0f, 0x5f, 0x33);

            // 從尾巴畫到頭，蛇頭才會在最上層
            for (int i = snake.size() - 1; i >= 0; i--) {
                Point p = snake.get(i);
                float t = snake.size() <= 1 ? 0f : (float) i / (snake.size() - 1);
                g2.setColor(blend(headColor, tailColor, t));
                g2.fillRoundRect(p.x * TILE + 2, HUD + p.y * TILE + 2,
                        TILE - 4, TILE - 4, 10, 10);
            }

            // 蛇頭加上兩隻眼睛，讓方向一目了然
            Point head = snake.get(0);
            int cx = head.x * TILE + TILE / 2;
            int cy = HUD + head.y * TILE + TILE / 2;
            int fx = cx + dirX * 4;
            int fy = cy + dirY * 4;
            int px = -dirY;   // 與前進方向垂直的方向
            int py = dirX;

            g2.setColor(Color.WHITE);
            for (int s = -1; s <= 1; s += 2) {
                g2.fillOval(fx + px * s * 5 - 2, fy + py * s * 5 - 2, 4, 4);
            }
        }

        private void drawFood(Graphics2D g2) {
            if (food == null) {
                return;
            }
            int cx = food.x * TILE + TILE / 2;
            int cy = HUD + food.y * TILE + TILE / 2;

            // 外圈光暈 + 紅色果實 + 白色亮點
            g2.setColor(new Color(0xef, 0x44, 0x44, 60));
            g2.fillOval(cx - 10, cy - 10, 20, 20);
            g2.setColor(new Color(0xef, 0x44, 0x44));
            g2.fillOval(cx - 8, cy - 8, 16, 16);
            g2.setColor(new Color(0xff, 0xc9, 0xc9));
            g2.fillOval(cx - 6, cy - 6, 5, 5);
        }

        private void drawHud(Graphics2D g2) {
            g2.setColor(new Color(0x16, 0x1f, 0x2a));
            g2.fillRect(0, 0, getWidth(), HUD);

            g2.setFont(uiFont(Font.BOLD, 16));
            g2.setColor(new Color(0xe5, 0xe7, 0xeb));
            FontMetrics fm = g2.getFontMetrics();
            int baseline = (HUD - fm.getHeight()) / 2 + fm.getAscent();

            g2.drawString("分數 " + score, 16, baseline);

            String bestText = "最高 " + best;
            int bestX = 16 + fm.stringWidth("分數 " + score) + 24;
            g2.setColor(new Color(0x9c, 0xa3, 0xaf));
            g2.drawString(bestText, bestX, baseline);

            g2.setFont(uiFont(Font.PLAIN, 12));
            g2.setColor(new Color(0x6b, 0x72, 0x80));
            String hint = "方向鍵 / WASD 移動　空白鍵暫停　R 重新開始";
            fm = g2.getFontMetrics();
            g2.drawString(hint, getWidth() - 16 - fm.stringWidth(hint),
                    (HUD - fm.getHeight()) / 2 + fm.getAscent());
        }

        /** 暫停或遊戲結束時蓋上一層半透明的提示 */
        private void drawOverlay(Graphics2D g2) {
            if (!gameOver && !paused) {
                return;
            }

            int w = COLS * TILE;
            int h = ROWS * TILE;
            g2.setColor(new Color(0, 0, 0, 150));
            g2.fillRect(0, HUD, w, h);

            String title = gameOver ? "遊戲結束" : "已暫停";
            String sub = gameOver ? "按 R 或 Enter 重新開始" : "按空白鍵繼續";

            g2.setFont(uiFont(Font.BOLD, 40));
            g2.setColor(gameOver ? new Color(0xf8, 0x71, 0x71) : new Color(0xe5, 0xe7, 0xeb));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(title, (w - fm.stringWidth(title)) / 2,
                    HUD + h / 2 - 10);

            g2.setFont(uiFont(Font.PLAIN, 16));
            g2.setColor(new Color(0xd4, 0xd4, 0xd8));
            fm = g2.getFontMetrics();
            g2.drawString(sub, (w - fm.stringWidth(sub)) / 2,
                    HUD + h / 2 + 6 + fm.getAscent());

            if (gameOver) {
                String scoreText = "本局分數 " + score;
                g2.setColor(new Color(0xff, 0xd7, 0x66));
                g2.drawString(scoreText, (w - fm.stringWidth(scoreText)) / 2,
                        HUD + h / 2 + 40 + fm.getAscent());
            }
        }

        // ------------------------------------------------------------------
        // 小工具
        // ------------------------------------------------------------------

        private static Font uiFont(int style, int size) {
            return new Font("Microsoft YaHei", style, size);
        }

        /** 依比例 t（0～1）混合兩個顏色 */
        private static Color blend(Color from, Color to, float t) {
            t = Math.max(0f, Math.min(1f, t));
            return new Color(
                    Math.round(from.getRed() + (to.getRed() - from.getRed()) * t),
                    Math.round(from.getGreen() + (to.getGreen() - from.getGreen()) * t),
                    Math.round(from.getBlue() + (to.getBlue() - from.getBlue()) * t));
        }
    }
}
