
package com.example.rpg.screens;
     import com.badlogic.gdx.Gdx;
     import com.badlogic.gdx.Input;
     import com.badlogic.gdx.ScreenAdapter;
     import com.badlogic.gdx.graphics.GL20;
     import com.badlogic.gdx.graphics.g2d.BitmapFont;
     import com.badlogic.gdx.graphics.g2d.SpriteBatch;
     import com.badlogic.gdx.scenes.scene2d.InputEvent;
     import com.badlogic.gdx.scenes.scene2d.Stage;
     import com.badlogic.gdx.scenes.scene2d.ui.Label;
     import com.badlogic.gdx.scenes.scene2d.ui.Skin;
     import com.badlogic.gdx.scenes.scene2d.ui.Table;
     import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
     import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
     import com.badlogic.gdx.utils.viewport.ScreenViewport;
     import com.badlogic.gdx.Application.ApplicationType;
     import com.example.rpg.RPGGame;
public class StartMenuScreen extends ScreenAdapter {
         private Stage stage;
         private Skin skin;
         private RPGGame game;
         private TextButton newGameButton, loadGameButton, optionsButton, quitButton;
         public StartMenuScreen(RPGGame game) {
             this.game = game;
         }
  @Override
         public void show() {
             stage = new Stage(new ScreenViewport());
             skin = new Skin(Gdx.files.internal("uiskin.json")); // Add to assets if using UI skin
             Table table = new Table();
             table.setFillParent(true);
             stage.addActor(table);
             Label title = new Label("Text-Based RPG", skin);
             title.setFontScale(2f);
             table.add(title).colspan(1).expandX().padBottom(50f);
             table.row();
             newGameButton = new TextButton("1. New Game", skin);
             newGameButton.addListener(new ClickListener() {
                 @Override
                 public void clicked(InputEvent event, float x, float y) {
                     if (Gdx.app.getType() == ApplicationType.Android) Gdx.input.vibrate(50);
                     game.setScreen(new GameScreen(game));
                 }
             });
           table.add(newGameButton).fillX().padBottom(10f);
                                if (Gdx.app.getType() == ApplicationType.Android) Gdx.input.vibrate(50);
                     game.setScreen(new OptionsScreen(game));
                 }
             });
             table.add(optionsButton).fillX().padBottom(10f);
             table.row();
             quitButton = new TextButton("4. Quit", skin);
             quitButton.addListener(new ClickListener() {
                 @Override
                 public void clicked(InputEvent event, float x, float y) {
                     Gdx.app.exit();
                 }
             });
             table.add(quitButton).fillX();
             table.row();
             Gdx.input.setInputProcessor(stage);
             // Keyboard handling for text-based feel
             handleKeyboardInput();
}
private void handleKeyboardInput() {
             // Simplified - add to a separate input processor if needed
             if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_1)) newGameButton.getListeners().get(0).handle(new InputEvent());
             if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_2)) loadGameButton.getListeners().get(0).handle(new InputEvent());
             if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_3)) optionsButton.getListeners().get(0).handle(new InputEvent());
             if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_4)) quitButton.getListeners().get(0).handle(new InputEvent());
             if (Gdx.input.isKeyJustPressed(Input.Keys.BACK) || Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
                 Gdx.app.exit();
             }
         }
         @Override
         public void render(float delta) {
             Gdx.gl.glClearColor(0, 0, 0, 1);
             Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
             stage.act(delta);
             stage.draw();
}
@Override
         public void resize(int width, int height) {
             stage.getViewport().update(width, height, true);
         }
         @Override
         public void dispose() {
             stage.dispose();
             if (skin != null) skin.dispose();
         }
}
