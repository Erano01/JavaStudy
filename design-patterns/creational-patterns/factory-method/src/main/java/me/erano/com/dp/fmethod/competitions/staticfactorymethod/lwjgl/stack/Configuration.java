package me.erano.com.dp.fmethod.competitions.staticfactorymethod.lwjgl.stack;

// org.lwjgl.system.Configuration
// Sadeleştirme: gerçekte onlarca ayar vardır, değerleri -Dorg.lwjgl.util.DebugStack=true gibi de verilebilir.
public final class Configuration {

    public static final Configuration DEBUG_STACK = new Configuration();

    private Boolean state;

    private Configuration() {
    }

    public void set(Boolean value) {
        state = value;
    }

    public boolean get(boolean defaultValue) {
        return state != null ? state : defaultValue;
    }
}
