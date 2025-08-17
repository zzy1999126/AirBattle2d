package io.github.mofashi.airbattle2d.world.drivers;

import com.badlogic.gdx.Gdx;
import io.github.mofashi.airbattle2d.world.WorldObject;
import io.github.mofashi.airbattle2d.world.vehicles.Burner;

/**
 * 玩家控制发动机，按下点火，按住持续施力，松开熄火.
 */
public class BurnerPlayerDriver implements WorldObject {
    public final Burner burner;
    public final int key;

    public BurnerPlayerDriver(Burner burner, int key) {
        this.burner = burner;
        this.key = key;
    }

    @Override
    public void apply() {
        if (Gdx.input.isKeyPressed(key)) {
            burner.fire();
        } else {
            burner.shutDown();
        }
    }

    @Override
    public void step(float dt) {}
}
