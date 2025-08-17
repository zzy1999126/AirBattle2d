package io.github.mofashi.airbattle2d.world;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.Array;
import io.github.mofashi.airbattle2d.world.factory.WorldFactory;

/**
 * 先搭一个临时框架测试一下
 */
public class AirWorld {
    public final Array<WorldObject> objects;
    public final World box2dWorld;
    private final WorldFactory factory;

    public AirWorld() {
        this.objects = new Array<>();
        this.box2dWorld = new World(new Vector2(0, 0), true);
        this.factory = new WorldFactory(box2dWorld);
    }

    public void create() {
        objects.addAll(factory.testCreate());
    }

    public void step(float dt) {
        for (WorldObject object: objects) {
            object.apply();
        }

        for (WorldObject object: objects) {
            object.step(dt);
        }

        box2dWorld.step(dt, 6, 2);
    }

    public void dispose() {
        box2dWorld.dispose();
    }
}
