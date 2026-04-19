package com.badlogic.drop;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.MapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;


/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture image;

    TiledMap tiledMap;

    OrthogonalTiledMapRenderer mapRenderer;

    TiledMapTileLayer tiledMapLayer;

    FitViewport viewport;

    OrthographicCamera camera;


    Music music;

Clock clock;


Plant plant;
    Player player;
    Clover clover;

    @Override
    public void create() {

        clock = Clock.getClockInstance();

        batch = new SpriteBatch();

        plant = new Plant();
        clover = new Clover();

player = new Player(plant, clover);

        camera = new OrthographicCamera();

        tiledMap = new TmxMapLoader().load("farmWithered.tmx");


        mapRenderer = new OrthogonalTiledMapRenderer(tiledMap, 1f / 16f);

        music = Gdx.audio.newMusic(Gdx.files.internal("farmMusic.mp3"));
music.setLooping(true);
        music.play();
        music.setVolume(0.2f);






        viewport = new FitViewport(15, 10, camera);
        //  viewport = new FitViewport(worldWidth ,worldHeight, camera);


        viewport.apply();

        tiledMapLayer = (TiledMapTileLayer) tiledMap.getLayers().get(0);


        camera.position.set(7, 15, 0);
        // camera.position.set(worldWidth / 2f, worldHeight / 2f, 0);
        camera.update();

    }

    @Override
    public void render() {
        Logic();


        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        camera.update();

        Sprite p = player.getSprite();
        mapRenderer.setView(camera);

        mapRenderer.render();


        batch.setProjectionMatrix((camera.combined));

        batch.begin();
        plant.drawPlants(batch);
        clover.drawPlants(batch);

        p.draw(batch);



        batch.end();


    }

    @Override
    public void dispose() {
        batch.dispose();
        image.dispose();
    }


    private void Logic()
    {
        player.playerInput(tiledMapLayer, camera);
        float delta = Gdx.graphics.getDeltaTime();
        clock.updateTime(delta);

        if (clock.getTime() == 1)
        {
            plant.Grow();
            System.out.println("growing");
        }


        if (clover.count > 10 && clover.count < 20)
        {
            mapRenderer.dispose();
            tiledMap.dispose();
            tiledMap = new TmxMapLoader().load("farmLessWithered.tmx");
             mapRenderer = new OrthogonalTiledMapRenderer(tiledMap ,1/16f);
        }
        else if (clover.count > 20)
        {
            mapRenderer.dispose();
            tiledMap.dispose();
            tiledMap = new TmxMapLoader().load("farmHealed.tmx");
            mapRenderer = new OrthogonalTiledMapRenderer(tiledMap ,1/16f);

        }

    }




    @Override
    public void resize(int width, int height) {

        camera.viewportWidth = width;
        camera.viewportHeight = height;
        camera.update();


        if(width <= 0 || height <= 0)
        {
            return;
        }


        viewport.update(width, height);
    }



}
