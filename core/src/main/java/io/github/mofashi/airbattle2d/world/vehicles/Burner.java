package io.github.mofashi.airbattle2d.world.vehicles;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import io.github.mofashi.airbattle2d.world.Clock;
import io.github.mofashi.airbattle2d.world.WorldObject;

/**
 * 可以在本地坐标定点施加给定方向推力的发射器类
 */
public class Burner implements WorldObject {
    public final Body body;
    public final Vector2 point;
    public final Vector2 force;
    // 暂时可能不需要临时变量，因为Box2d算出来的世界坐标立即又通过Box2d使用掉了，全都变成了C++里的变量
    // 只要单线程的访问这个Body对象，就不用担心算出来的世界坐标被其它计算覆盖的问题
//    private final Vector2 worldPoint;       // 临时变量，用来存施力点的世界坐标
//    private final Vector2 worldForce;       // 临时变量，用来存推进力的世界向量
    private final Clock shutDownClock;      // 熄火冷却倒计时
    private final Clock fireClock;      // 点火冷却倒计时
    private boolean isOn = false;

    /**
     * @param body 外部初始化好送进来，内部会用
     * @param point 力点的本地坐标，内部不做拷贝，约定外部别做修改
     * @param force 力的本地向量，内部不做拷贝，约定外部别做修改
     * @param shutDownCd 一次点火后需经过一段最小时间才能熄火
     * @param fireCd 一次熄火后需经过一段最小时间才能点火
     */
    public Burner(Body body, Vector2 point, Vector2 force, float shutDownCd, float fireCd) {
        this.body = body;
        this.point = point;
        this.force = force;
//        this.worldPoint = new Vector2(0.f, 0.f);
//        this.worldForce = new Vector2(0.f, 0.f);
        this.shutDownClock = new Clock(shutDownCd);
        this.fireClock = new Clock(fireCd);
    }

    /**
     * 点火，将持续产生推力
     */
    public void fire() {
        if (!isOn && canFire()) {
            isOn = true;
            shutDownClock.refresh();
        }
    }

    /**
     * 熄火，停止产生推力
     */
    public void shutDown() {
        if (isOn && canShutDown()) {
            isOn = false;
            fireClock.refresh();
        }
    }

    public boolean canFire() {
        return fireClock.isOver();
    }

    public boolean canShutDown() {
        return shutDownClock.isOver();
    }

    public boolean isOn() {
        return isOn;
    }

    public float fireCd() {
        return fireClock.getLeft();
    }

    public float shutDownCd() {
        return shutDownClock.getLeft();
    }

    @Override
    public void apply() {
        if (isOn) {
            body.applyForce(body.getWorldVector(force), body.getWorldPoint(point), true);
        }
    }

    @Override
    public void step(float dt) {
        fireClock.step(dt);
        shutDownClock.step(dt);
    }
}
