package io.github.genieer.onerun.client;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.ScreenUtils;
import io.github.genieer.onerun.EngineVersion;

public class OneRunGame extends ApplicationAdapter {

    @Override
    public void create() {
        EngineVersion engine = EngineVersion.current();
        Gdx.app.log("OneRun", "Initialized " + engine.name() + " v" + engine.version());
    }

    @Override
    public void render() {
        // Темно-сланцевый фон в духе классических данжен-кроулеров
        ScreenUtils.clear(0.11f, 0.12f, 0.15f, 1f);
    }
}