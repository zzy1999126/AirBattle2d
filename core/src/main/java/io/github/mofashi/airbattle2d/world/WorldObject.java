package io.github.mofashi.airbattle2d.world;

public interface WorldObject {
    /**
     * 每帧会被{@link AirWorld}调用，用于在该帧执行动作
     */
    void apply();

    /**
     * 每帧会被{@link AirWorld}调用，用于向下一帧进行时间演变
     * @param dt 离上一帧相差的时间
     */
    void step(float dt);
}
