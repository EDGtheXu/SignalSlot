package com.github.edg_thexu.signal_slot.slots;

import java.util.function.BiConsumer;

public class SlotKeyConsumer<O, T> extends SlotKey {
    public SlotKeyConsumer(String name, BiConsumer<O, T> consumer) {
        super(name, consumer);
    }
}
