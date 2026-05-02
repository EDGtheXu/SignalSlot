package com.github.edg_thexu.signal_slot.slots;

public class SlotKeyTriConsumer<O, T1, T2, T3> extends SlotKey {
    public SlotKeyTriConsumer(String name, QuaConsumer<O, T1, T2, T3> consumer) {
        super(name, consumer);
    }

    @FunctionalInterface
    public interface QuaConsumer<O, T1, T2, T3> {
        void accept(O o, T1 t1, T2 t2, T3 t3);
    }
}
