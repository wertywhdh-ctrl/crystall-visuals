package ru.method.crystallvisual.media;

import ru.method.crystallvisual.media.MediaSessionTracker;

public final class MediaSessionRegistry {
    private static final MediaSessionTracker lX = new MediaSessionTracker();

    private MediaSessionRegistry() {
    }

    public static MediaSessionTracker dy() {
        return lX;
    }
}

