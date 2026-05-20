// src/main/java/com/yourname/flappymod/client/gui/FlappyBirdScreen.java
package net.minecraft.client.gui;

//import com.yourname.flappymod.FlappyMod;
//import net.minecraft.client.Minecraft;
//import net.minecraft.client.gui.GuiScreen;
import net.lax1dude.eaglercraft.v1_8.opengl.GlStateManager;
//import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
//import org.lwjgl.input.Mouse;
import net.lax1dude.eaglercraft.v1_8.Mouse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GuiFlappyPenguin extends GuiScreen {
    private static final int BIRD_WIDTH = 60, BIRD_HEIGHT = 45;
    private static final int PIPE_WIDTH = 80, PIPE_GAP = 220;
    private static final int PIPE_SPEED = 5;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;

    private static final ResourceLocation BIRD_TEXTURE = new ResourceLocation("eagler", "eaglerz/image.png");

    private int birdY;
    private int birdVelocity;
    private List<Pipe> pipes;
    private int score;
    private boolean gameOver;
    private boolean gameStarted;

    private final Random random = new Random();

    public class Pipe {
    private int x;
    private final int topHeight;
    private final int bottomY;
    private boolean scored = false;
    private static final int PIPE_GAP = 220;
    private static final int PIPE_SPEED = 5;

    public Pipe(int x, int topHeight, int bottomHeight) {
        this.x = x;
        this.topHeight = topHeight;
        this.bottomY = topHeight + PIPE_GAP;
    }

    public void move() {
        this.x -= PIPE_SPEED;
    }
    // Getters and setters
}
    public GuiFlappyPenguin(){}


    //@Override
    public void initGui() {
//        super.initGui();
        resetGame();
    }

    private void resetGame() {
        this.birdY = this.height / 2;
        this.birdVelocity = 0;
        this.pipes = new ArrayList<>();
        this.score = 0;
        this.gameOver = false;
        this.gameStarted = false;
        addPipe();
    }

    //@Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();

        // Draw bird
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        mc.getTextureManager().bindTexture(BIRD_TEXTURE);
        drawScaledCustomSizeModalRect((this.width / 2) - (BIRD_WIDTH / 2), birdY, 0, 0, BIRD_WIDTH, BIRD_HEIGHT, BIRD_WIDTH, BIRD_HEIGHT, BIRD_WIDTH, BIRD_HEIGHT);

        // Draw pipes
        for (Pipe pipe : pipes) {
//            drawRect(pipe.getX(), 0, pipe.getX() + PIPE_WIDTH, pipe.getTopHeight(), 0xFF197902); // Top pipe
//            drawRect(pipe.getX(), pipe.getBottomY(), pipe.getX() + PIPE_WIDTH, this.height, 0xFF197902); // Bottom pipe
        }

        // Draw score and messages
        String scoreText = String.valueOf(score);
        fontRendererObj.drawStringWithShadow(scoreText, (float)(this.width / 2 - fontRendererObj.getStringWidth(scoreText) / 2), 20.0F, 0xFFFFFFFF);
        
        if (!gameStarted) {
            String startText = "Click to Start!";
            fontRendererObj.drawStringWithShadow(startText, (float)(this.width / 2 - fontRendererObj.getStringWidth(startText) / 2), (float)(this.height / 2), 0xFFFFFFFF);
        } else if (gameOver) {
            String gameOverText = "Game Over!";
            fontRendererObj.drawStringWithShadow(gameOverText, (float)(this.width / 2 - fontRendererObj.getStringWidth(gameOverText) / 2), (float)(this.height / 2), 0xFFFF0000);
            String restartText = "Click to Restart";
            fontRendererObj.drawStringWithShadow(restartText, (float)(this.width / 2 - fontRendererObj.getStringWidth(restartText) / 2), (float)((this.height / 2) + 20), 0xFFFFFFFF);
        }
    }

    //@Override
    public void updateScreen() {
        super.updateScreen();

        if (!gameStarted || gameOver) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Pipe pipe : pipes) {
            pipe.move();
        }

//        pipes.removeIf(p -> p.getX() + PIPE_WIDTH < 0);

//        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < this.width - 400) {
            addPipe();
        //}

        //checkCollisions();
        //updateScore();
    //}

    //@Override
//    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (gameOver) {
            resetGame();
        } else {
            gameStarted = true;
            birdVelocity = JUMP_STRENGTH;
        }
    }

    // Additional methods from the original logic
    private void addPipe() {
        int height = 150 + random.nextInt(this.height - 300 - PIPE_GAP);
        pipes.add(new Pipe(this.width, height, this.height - height - PIPE_GAP));
    }

    private void checkCollisions() {
        // ... (Collision logic using birdY, pipe positions)
        // ...
        // Check floor/ceiling
        if (birdY < 0 || birdY + BIRD_HEIGHT > this.height) {
            gameOver = true;
        }
    }
    
    private void updateScore() {
        for (Pipe pipe : pipes) {
//            if (!pipe.isScored() && pipe.getX() + PIPE_WIDTH < (this.width / 2) - (BIRD_WIDTH / 2)) {
                score++;
//                pipe.setScored(true);
            }
        }
    }

//    private static class Pipe {
        // ... (Pipe inner class as before)
    //}
//}

