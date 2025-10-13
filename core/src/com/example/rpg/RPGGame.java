
   package com.example.rpg;
     import com.badlogic.gdx.Game;
     import com.example.rpg.screens.StartMenuScreen;
     public class RPGGame extends Game {
         @Override
         public void create() {
             setScreen(new StartMenuScreen(this));
         }
     }
