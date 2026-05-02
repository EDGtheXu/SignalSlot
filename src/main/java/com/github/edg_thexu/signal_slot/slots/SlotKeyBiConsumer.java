package com.github.edg_thexu.signal_slot.slots;

public class SlotKeyBiConsumer<O, T1, T2> extends SlotKey {
    public SlotKeyBiConsumer(String name, TriConsumer<O, T1, T2> consumer) {
        super(name, consumer);
    }

    @FunctionalInterface
    public interface TriConsumer<O, T1, T2> {
        void accept(O o, T1 t1, T2 t2);
    }
}
