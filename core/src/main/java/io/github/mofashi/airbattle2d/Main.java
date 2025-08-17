package io.github.mofashi.airbattle2d;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import io.github.mofashi.airbattle2d.camera.CameraFactory;
import io.github.mofashi.airbattle2d.camera.PlayerControlCamera1;
import io.github.mofashi.airbattle2d.world.AirWorld;

public class Main implements ApplicationListener {
    final AirWorld world;
    Box2DDebugRenderer debugRenderer;
    PlayerControlCamera1 camera;

    public Main() {
        this.world = new AirWorld();
    }

    @Override
    public void create() {
        world.create();

        debugRenderer = new Box2DDebugRenderer();

        camera = CameraFactory.testCreate();
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void render() {
        float dt = Gdx.graphics.getDeltaTime();
        // 控制摄像机
        world.step(dt);
        camera.step(dt);

        // 渲染
        Gdx.gl.glClearColor(1,1,1,1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        debugRenderer.render(world.box2dWorld, camera.combined());
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void dispose() {
        world.dispose();
        debugRenderer.dispose();
    }
}
