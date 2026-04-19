package com.badlogic.drop;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import java.util.ArrayList;

public class Plant {


float growTime;
    Texture tbigOne;
    Texture tbigTwo;

    TextureRegion bigOne;
    TextureRegion bigTwo;


    ArrayList<Plant> plants;

    Sprite pSprite;

    public Plant()
    {
        growTime = 0;
        tbigOne = new Texture("bigOne.png");
        tbigTwo = new Texture("bigTwo.png");
        pSprite = new Sprite();

        bigOne = new TextureRegion(tbigOne);
        bigTwo = new TextureRegion(tbigTwo);

     plants = new ArrayList<>();

    }


    public void plantThePlant(Sprite player)
    {



       Texture pTexture = new Texture("plant.png");
       Sprite plant = new Sprite(pTexture);
        plant.setSize(1f, 1f);
        //  player.setSize(1f, 1);

        plant.setPosition(player.getX(), player.getY());

       Plant p = new Plant();

       p.setSprite(plant);


        plants.add(p);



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



    public void Grow()

    {

        if (!plants.isEmpty())
        {
            for (int i = 0; i < plants.size(); i++)
            {
                if (plants.get(i).growTime == 0)
                {
                    plants.get(i).pSprite.setRegion(bigOne);
                    growTime++;
                }
                else if (plants.get(i).growTime == 2)
                {
                    plants.get(i).pSprite.setRegion(bigTwo);
                    growTime++;
                }

            }
        }
    }






}
