package com.badlogic.drop;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import java.util.ArrayList;

public class Clover {






    float growTime;
    Texture tbigOne;
    Texture tbigTwo;

    TextureRegion bigOne;
    TextureRegion bigTwo;


    float count;

    ArrayList<Clover> plants;

    Sprite pSprite;

    public Clover ()
    {

        count = 0;
        growTime = 0;

        pSprite = new Sprite();


        plants = new ArrayList<>();

    }


    public void plantThePlant(Sprite player)
    {



        Texture pTexture = new Texture("clover.png");
        Sprite plant = new Sprite(pTexture);
        plant.setSize(1f, 1f);
        //  player.setSize(1f, 1);

        plant.setPosition(player.getX(), player.getY());

        Clover p = new Clover();

        p.setSprite(plant);


        plants.add(p);
        count++;



    }

    public void setSprite(Sprite s)
    {
        pSprite = s;
    }

    public void drawPlants(Batch batch)
    {
        if (!plants.isEmpty())
        {
            for (int i = 0; i < plants.size(); i++)
            {
                plants.get(i).pSprite.draw(batch);
            }
        }
    }







}
