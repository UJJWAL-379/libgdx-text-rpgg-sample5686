package com.example.rpg.screens;
     import com.badlogic.gdx.Gdx;
     import com.badlogic.gdx.Input;
     import com.badlogic.gdx.ScreenAdapter;
     import com.badlogic.gdx.graphics.GL20;
     import com.badlogic.gdx.graphics.g2d.BitmapFont;
     import com.badlogic.gdx.graphics.g2d.SpriteBatch;
     import com.example.rpg.RPGGame;
     public class OptionsScreen extends ScreenAdapter {
         private SpriteBatch batch;
         private BitmapFont font;
         private RPGGame game;
         public OptionsScreen(RPGGame game) {
             this.game = game;
         }
       @Override
         public void show() {
             batch = new SpriteBatch();
             font = new BitmapFont();
         }
         @Override
         public void render(float delta) {
             Gdx.gl.glClearColor(0, 0, 0, 1);
             Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
             batch.begin();
             font.draw(batch, "Options Menu (Coming Soon!)", 100, Gdx.graphics.getHeight() - 100);
             font.draw(batch, "Tap Back or ESC to return.", 100, Gdx.graphics.getHeight() - 150);
             batch.end();
             if (Gdx.input.isKeyJustPressed(Input.Keys.BACK) || Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
                 game.setScreen(new StartMenuScreen(game));
             }
         }
         @Override
         public void dispose() {
             batch.dispose();
             font.dispose();
         }
     }
