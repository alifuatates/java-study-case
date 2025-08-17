package com.zara.core.enums;

public enum WaitDuration {
    SHORT(2),
    MEDIUM(5),
    LONG(10),
    XLONG(20);

    private final long seconds;
    WaitDuration(long seconds) { this.seconds = seconds; }
    public long getSeconds() { return seconds; }
}
