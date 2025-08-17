package io.github.mofashi.airbattle2d.world.factory;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.utils.Array;
import io.github.mofashi.airbattle2d.world.WorldObject;
import io.github.mofashi.airbattle2d.world.drivers.BurnerPlayerDriver;
import io.github.mofashi.airbattle2d.world.vehicles.Burner;

/**
 * 接受外部数据格式创建世界对象的工厂. 暂时还未实现，用测试方法临时创建一些对象凑合
 */
public class WorldFactory {
    public World box2dWorld;

    public WorldFactory(World box2dWorld) {
        this.box2dWorld = box2dWorld;
    }

    /**
     * 临时测试方法
     */
    public Array<WorldObject> testCreate() {
        // 初始化Box2d body
        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        bodyDef.position.set(0, 0);
        Body body = box2dWorld.createBody(bodyDef);

        // 本地坐标
        Vector2[] vertices = new Vector2[] {
            new Vector2(-0.5f, 1.f),
            new Vector2(0.5f, 1.f),
            new Vector2(0.5f, -1.f),
            new Vector2(-0.5f, -1.f)
        };
        PolygonShape shape = new PolygonShape();
        shape.set(vertices);

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.density = 1f;
        fixtureDef.friction = 0.1f;
        fixtureDef.restitution = 0.2f;

        body.createFixture(fixtureDef);
        shape.dispose();

        // 创建burner
        Vector2 localPoint = new Vector2(0.f, -1.f);
        Vector2 localForce = new Vector2(0.f, 1.f).scl(20f);
        Burner burner = new Burner(body, localPoint, localForce, 0.2f, 0.2f);

        // 创建player driver
        BurnerPlayerDriver driver = new BurnerPlayerDriver(burner, Input.Keys.UP);

        return new Array<>(new WorldObject[]{driver, burner});
    }
}
