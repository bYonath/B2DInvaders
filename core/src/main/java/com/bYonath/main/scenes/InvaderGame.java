package com.bYonath.main.scenes;

import com.bYonath.main.entities.Player;
import com.bYonath.main.utils.Box2DUtils;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.ScreenUtils;

public class InvaderGame implements Screen {

    private World world;
    private Box2DDebugRenderer debugRenderer;

    //private Body player;

    private OrthographicCamera camera;

    private Player player;

    public InvaderGame()
    {
        world = new World(new Vector2(0,0), false);
        debugRenderer = new Box2DDebugRenderer();

        camera = new OrthographicCamera();
        camera.setToOrtho(false,
            Gdx.graphics.getWidth()/Box2DUtils.SCALE,
            Gdx.graphics.getHeight()/Box2DUtils.SCALE);
        //camera.update();

        //player = Box2DUtils.CreateBox(world, false, true, 32,32, 10, 10);
        player = new Player(world);
//        camera.position.x = player.getPosition().x * Box2DUtils.PPM;
//        camera.position.y = player.getPosition().y * Box2DUtils.PPM;
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.15f,0.15f,0.15f,0.15f);

        world.step(1/60f, 2, 6);

        player.update();

        debugRenderer.render(world, camera.combined.scl(Box2DUtils.PPM));
        camera.update();
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {

    }
}
