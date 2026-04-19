package com.badlogic.drop;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;

public class Player {

    Inventory inventory;


    TextureRegion frame1L;
    TextureRegion frame2L;

    Animation<TextureRegion> walkLeft;

    Texture pDownTexture;
    Texture pDownTexture2;

    Texture pUpTexture;
    Texture pUpTexture2;

    TextureRegion frame1U;
    TextureRegion frame2U;

    TextureRegion frame1D;
    TextureRegion frame2D;

    float sT;

    Animation<TextureRegion> walkUp;
    Animation<TextureRegion> walkDown;
    Animation<TextureRegion> walkRight;

    Texture pRightTexture;
    Texture pRightTexture2;
    Texture pLeftTexture;
    Texture pLeftTexture2;

    TextureRegion frame1R;
    TextureRegion frame2R;

   private Sprite player;
   private Texture pTexture;

Plant plant;
Clover clover;
    public Player(Plant plant, Clover clover)
    {


this.plant = plant;
this.clover = clover;


        pTexture = new Texture("playerSpriteDown1.png");
        player = new Sprite(pTexture);
        player.setSize(1.5f, 1.3f);
        //  player.setSize(1f, 1);
        player.setPosition(2, 17);


        pUpTexture = new Texture("playerSpriteDown1.png");
        pUpTexture2 = new Texture("playerSpriteDown2.png");

        pDownTexture = new Texture("playerSpriteUp1Real.png");
        pDownTexture2 = new Texture("playerSpriteUp2Real.png");

        pRightTexture = new Texture("playerSpriteRight1Real.png");
        pRightTexture2 = new Texture("playerSpriteRight2Real.png");

        pLeftTexture = new Texture("PlayerSpriteLeft1Real.png");
        pLeftTexture2 = new Texture("PlayerSpriteLeft2Real.png");



        frame1L= new TextureRegion(pLeftTexture);

        frame2L = new TextureRegion(pLeftTexture2);

        walkLeft = new Animation<>(0.25f, frame1L, frame2L);
        walkLeft.setPlayMode(Animation.PlayMode.LOOP);




        frame1R= new TextureRegion(pRightTexture);

        frame2R = new TextureRegion(pRightTexture2);



        frame1D= new TextureRegion(pDownTexture);

        frame2D = new TextureRegion(pDownTexture2);

        walkDown = new Animation<>(0.25f, frame1D, frame2D);
        walkDown.setPlayMode(Animation.PlayMode.LOOP);


        frame1U= new TextureRegion(pUpTexture);

        frame2U = new TextureRegion(pUpTexture2);

        walkUp = new Animation<>(0.25f, frame1U, frame2U);
        walkUp.setPlayMode(Animation.PlayMode.LOOP);
sT = 0;

        walkRight = new Animation<>(0.25f, frame1R, frame2R);
        walkRight.setPlayMode(Animation.PlayMode.LOOP);


    }


    public Sprite getSprite()
    {
        return player;
    }

    public void playerInput(TiledMapTileLayer tiledMapLayer, OrthographicCamera camera)
    {


        float speed = 4f;
        float delta = Gdx.graphics.getDeltaTime();

        float playerMovement = speed * delta;
        //  float cheeseMovement = .5f * delta;


        TiledMapTileLayer.Cell playerCell = tiledMapLayer.getCell((int) player.getX() + 1, (int) player.getY());

        boolean solid = false;

//
        if (playerCell.getTile().getProperties().containsKey("solid")) {
            //  System.out.println("solid");

        }


        //System.out.println( "x: " + (int)player.getX() );
        //System.out.println( "y: " + (int)player.getY() );

        //System.out.println(playerCell.getTile().getProperties());


        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {

//


            sT += delta;
             TextureRegion currentFrame = walkRight.getKeyFrame(sT, true);
             player.setRegion(currentFrame);


            //  TiledMapTileLayer.Cell nextCell = tiledMapLayer.getCell((int) (player.getX() + 2), (int) player.getY());


            float nextRight = player.getX() + 1f + playerMovement;
            int tileX = (int) Math.floor(nextRight);
            int tileY = (int) Math.floor(player.getY());

            TiledMapTileLayer.Cell nextCell = tiledMapLayer.getCell(tileX, tileY);
//            System.out.println(tileX);
//            System.out.println(tileY);


//
            if (!nextCell.getTile().getProperties().containsKey("solid")) {


                player.translateX(playerMovement);

                camera.position.x += playerMovement;
                camera.update();
            } else if (nextCell.getTile().getProperties().containsKey("solid")) {


                //  System.out.println( "x: " + (int)player.getX() );
                // System.out.println( "y: " + (int)player.getY() );

                // System.out.println(playerCell.getTile().getProperties());


            }


        } else if (Gdx.input.isKeyPressed(Input.Keys.LEFT) && !solid) {


            float nextLeft = player.getX() - playerMovement;

            int tileX = (int) Math.floor(nextLeft);
            int tileY = (int) Math.floor(player.getY());
            TiledMapTileLayer.Cell nextCell = tiledMapLayer.getCell(tileX, tileY);

            sT += delta;
            TextureRegion currentFrame = walkLeft.getKeyFrame(sT, true);
            player.setRegion(currentFrame);


            if (!nextCell.getTile().getProperties().containsKey("solid")) {


                player.translateX(-playerMovement);
                camera.position.x -= playerMovement;
                camera.update();
            }


        } else if (Gdx.input.isKeyPressed(Input.Keys.UP) && !solid) {

        sT += delta;
          TextureRegion currentFrame = walkUp.getKeyFrame(sT, true);
           player.setRegion(currentFrame);



            float nextLeft = player.getY() + (player.getHeight()) + playerMovement;

            int tileX = (int) Math.floor(player.getX() + 1);
            int tileY = (int) Math.floor(nextLeft);
            TiledMapTileLayer.Cell nextCell = tiledMapLayer.getCell(tileX, tileY);


            if (!nextCell.getTile().getProperties().containsKey("solid")) {
                player.translateY(playerMovement);
                camera.position.y += playerMovement;
                camera.update();

            }

            // player.setTexture(pUpTexture);
        } else if (Gdx.input.isKeyPressed(Input.Keys.DOWN) && !solid) {




            float nextLeft = player.getY() - playerMovement;

            int tileX = (int) Math.floor(player.getX() + 1);
            int tileY = (int) Math.floor(nextLeft);
            TiledMapTileLayer.Cell nextCell = tiledMapLayer.getCell(tileX, tileY);


            sT += delta;
//            System.out.println("delta" + delta);
//
//            System.out.println("stateTime" + sT);
//            System.out.println("frame" + walkDown.getKeyFrameIndex(sT));

            TextureRegion currentFrame = walkDown.getKeyFrame(sT, true);
            player.setRegion(currentFrame);


            if (!nextCell.getTile().getProperties().containsKey("solid")) {
                player.translateY(-playerMovement);
                camera.position.y -= playerMovement;
                camera.update();


            }


            // player.setTexture(pTexture);


        }
        else if (Gdx.input.isKeyPressed(Input.Keys.P))
        {

            System.out.println("planting");
            plant.plantThePlant(player);




        }
        else if (Gdx.input.isKeyPressed(Input.Keys.C))
        {
            System.out.println("cloving");
            clover.plantThePlant(player);

        }



    }






}
