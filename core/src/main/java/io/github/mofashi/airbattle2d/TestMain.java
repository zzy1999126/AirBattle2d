package io.github.mofashi.airbattle2d;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;

/**
 * {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms.
 */
public class TestMain extends Game {
    World world;
    Box2DDebugRenderer debugRenderer;
    OrthographicCamera camera;

    Body triangleBody;
    float force = 20f, torque = 6f; // 控制力和扭矩
    float cameraSpeed = 100f;
    float cameraZoomSpeed = 1.0f;

    final float TIME_STEP = 1/60f;
    float accumulator = 0;

    @Override
    public void create() {
        world = new World(new Vector2(0, 0), true);
        debugRenderer = new Box2DDebugRenderer();

        camera = new OrthographicCamera(40, 30); // 逻辑单位，不是像素
        camera.position.set(0, 0, 0);

        createTriangleBody();
    }

    /** 创建三角形Box2D刚体 */
    void createTriangleBody() {
        // 物理世界单位建议以米为单位
        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        bodyDef.position.set(0, 0);
        triangleBody = world.createBody(bodyDef);

        // 三角形本地坐标
        Vector2[] vertices = new Vector2[] {
            new Vector2(0, 2),
            new Vector2(-1.5f, -1.5f),
            new Vector2(1.5f, -1.5f)
        };
        PolygonShape shape = new PolygonShape();
        shape.set(vertices);

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.density = 1f;
        fixtureDef.friction = 0.1f;
        fixtureDef.restitution = 0.2f;

        triangleBody.createFixture(fixtureDef);
        shape.dispose();
    }


    @Override
    public void render() {
        // 控制摄像机
        handleCameraInput(Gdx.graphics.getDeltaTime());

        // 控制三角形
        handleTriangleInput();

        // 步进物理世界
        stepWorld(Gdx.graphics.getDeltaTime());

        // 渲染
        Gdx.gl.glClearColor(1,1,1,1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        debugRenderer.render(world, camera.combined);
    }

    void handleTriangleInput() {
        // 旋转
        if(Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            triangleBody.applyTorque(torque, true); // 正方向
        }
        if(Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            triangleBody.applyTorque(-torque, true); // 负方向
        }

        // 前进/后退（本地坐标正"y"为前）
        float angle = triangleBody.getAngle();
        Vector2 dir = new Vector2((float) - Math.sin(angle), (float)Math.cos(angle));
        if(Gdx.input.isKeyPressed(Input.Keys.UP)) {
            triangleBody.applyForceToCenter(dir.scl(force), true);
        }
        if(Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            triangleBody.applyForceToCenter(dir.scl(-force), true);
        }
    }

    void handleCameraInput(float delta) {
        float move = cameraSpeed * delta;
        if(Gdx.input.isKeyPressed(Input.Keys.W)) camera.position.y += move;
        if(Gdx.input.isKeyPressed(Input.Keys.S)) camera.position.y -= move;
        if(Gdx.input.isKeyPressed(Input.Keys.A)) camera.position.x -= move;
        if(Gdx.input.isKeyPressed(Input.Keys.D)) camera.position.x += move;

        // 缩放
        if(Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT)) camera.zoom += cameraZoomSpeed * delta;
        if(Gdx.input.isKeyPressed(Input.Keys.CAPS_LOCK)) camera.zoom -= cameraZoomSpeed * delta;
        camera.zoom = MathUtils.clamp(camera.zoom, 0.2f, 5f);
    }

    /** 物理世界固定步进 */
    void stepWorld(float delta) {
        accumulator += delta;
        while (accumulator >= TIME_STEP) {
            world.step(TIME_STEP, 6, 2);
            accumulator -= TIME_STEP;
        }
    }

    @Override
    public void dispose() {
        world.dispose();
        debugRenderer.dispose();
    }
}
