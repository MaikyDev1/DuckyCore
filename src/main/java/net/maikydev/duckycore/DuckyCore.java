package net.maikydev.duckycore;

import lombok.Getter;
import lombok.Setter;
import net.maikydev.duckycore.data.json.objects.JsonObject;

public enum DuckyCore {
    LIB;

    @Getter @Setter
    private boolean allowDebug = false;

}
