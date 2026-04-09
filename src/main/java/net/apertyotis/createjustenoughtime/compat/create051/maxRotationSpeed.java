package net.apertyotis.createjustenoughtime.compat.create051;

import com.simibubi.create.infrastructure.config.AllConfigs;
import com.simibubi.create.infrastructure.config.CKinetics;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class maxRotationSpeed {
    private static Object config;
    private static Method getter;

    public static int get() {
        CKinetics kinetics = AllConfigs.server().kinetics;
        try {
            if (config == null || getter == null) {
                config = kinetics.getClass().getField("maxRotationSpeed").get(kinetics);
                getter = config.getClass().getDeclaredMethod("get");
            }
            return (int) getter.invoke(config);
        } catch (NoSuchFieldException | IllegalAccessException | NoSuchMethodException | InvocationTargetException ignored) {
            return 256;
        }
    }
}
